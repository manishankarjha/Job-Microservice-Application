package com.mani.jobms.job.impl;

import com.mani.jobms.job.Job;
import com.mani.jobms.job.JobRepository;
import com.mani.jobms.job.JobService;
import com.mani.jobms.job.clients.CompanyClient;
import com.mani.jobms.job.clients.ReviewClient;
import com.mani.jobms.job.dto.JobDTO;
import com.mani.jobms.job.external.Company;
import com.mani.jobms.job.external.Review;
import com.mani.jobms.job.mapper.JobMapper;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {


    private JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;


    private CompanyClient companyClient;
    private ReviewClient reviewClient;

    int attempt = 0;

    public JobServiceImpl(JobRepository jobRepository, CompanyClient companyClient, ReviewClient reviewClient) {

        this.jobRepository = jobRepository;
        this.companyClient = companyClient;
        this.reviewClient = reviewClient;
    }

//    @Override
//    public List<JobWithCompanyDTO> getAllJobs() {
//
//        List<Job> jobs = jobRepository.findAll();                             //getting all the jobs from jobRepository
//        List<JobWithCompanyDTO> jobWithCompanyDTOList = new ArrayList<>();    //Making List of JobWithCompanyDTO objects to store DTO object corresponding to each Job
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        for(Job job: jobs){
//            JobWithCompanyDTO jobWithCompanyDTO = new JobWithCompanyDTO();    //Creating object of JobWithCompanyDTO
//            jobWithCompanyDTO.setJob(job);                                    //setting job in that DTO object
//
//            Company company = restTemplate.getForObject(                      //gets the company object from the company Microservice
//                    "http://localhost:8081/companies/"+job.getCompanyId(),    //having the companyId equal to that in Job object
//                    Company.class);
//
//            jobWithCompanyDTO.setCompany(company);                           //setting company in that DTO object
//
//            jobWithCompanyDTOList.add(jobWithCompanyDTO);                    //adding the DTO object(having both job & company) into the List for each particular job
//        }
//
//        return jobWithCompanyDTOList;
//    }

    @Override
//    @CircuitBreaker(name = "companyBreaker", fallbackMethod = "companyBreakerFallback")                   //Circuit Breaker is to be enabled on this method- getAllJobs()
//    @Retry(name = "retryService", fallbackMethod = "companyBreakerFallback")
    @RateLimiter(name = "rateLimiterService", fallbackMethod = "companyBreakerFallback")          //If we remove fallbackMethod from this RateLimiter, it would show the red flag status for http requests in "View Results Tree"
    public List<JobDTO> getAllJobs() {

        System.out.println("Attempt: " + ++attempt);                 //attempt will be incremented (& then printed on console) as many times as this getALlJobs() method call is executed successfully.
        List<Job> jobs = jobRepository.findAll();
//      List<JobDTO> jobDTOList = new ArrayList<>();

        return jobs.stream().map(this::convertToDTO).collect(Collectors.toList());

        //map will map the function passed in argument(here convertToDTO) to each of the job in the stream
        //After applying the map function to each job object; collect operation is used to collect the elements of the stream into a new List collection
    }

    public List<String> companyBreakerFallback(Exception e){
        List<String> list = new ArrayList<>();
        list.add("Dummy");
        return list;
    }


//convertToDTO method will convert each Job object into the corresponding JobWithCompanyDTO object

//    public JobWithCompanyDTO convertToDTO(Job job){
//        JobWithCompanyDTO jobWithCompanyDTO = new JobWithCompanyDTO();
//        jobWithCompanyDTO.setJob(job);
//        RestTemplate restTemplate = new RestTemplate();
//        Company company = restTemplate.getForObject(
//                "http://localhost:8081/companies/"+job.getCompanyId(),
//                Company.class);
//
//        jobWithCompanyDTO.setCompany(company);
//        return jobWithCompanyDTO;
//    }


//    public JobDTO convertToDTO(Job job){
//
//        Company company = restTemplate.getForObject(
//                "http://companyms:8081/companies/"+job.getCompanyId(),      //To use Service names instead of localhost/LAPTOP-MV7S5RVI.mshome.net, we have to create a load balanced version of RestTemplate (in AppConfig class)
//                Company.class);
//
//        ResponseEntity<List<Review>> reviewResponse = restTemplate.exchange(
//                "http://reviewms:8083/reviews?companyId=" + job.getCompanyId(),
//                HttpMethod.GET,
//                null,
//                new ParameterizedTypeReference<List<Review>>() {               //This captures the generic type information of the expected response
//                });
//
//        List<Review> reviews = reviewResponse.getBody();
//
//        JobDTO jobDTO = JobMapper.mapToJobWithCompanyDTO(job,company,reviews);
//
//        return jobDTO;
//    }


    public JobDTO convertToDTO(Job job){

        Company company = companyClient.getCompany(job.getCompanyId());
        List<Review> reviews = reviewClient.getReviews(job.getCompanyId());

        JobDTO jobDTO = JobMapper.mapToJobWithCompanyDTO(job,company,reviews);

        return jobDTO;
    }

    @Override
    public JobDTO getJobById(Long id) {
        Job job = jobRepository.findById(id).orElse(null);
        if (job != null)
            return convertToDTO(job);
        return null;
    }

    @Override
    public void createJob(Job job) {
        jobRepository.save(job);
    }

    @Override
    public boolean updateJob(Long id, Job updatedJob) {
        Job job = jobRepository.findById(id).orElse(null);
        if (job != null){
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setMaxSalary(updatedJob.getMaxSalary());
            job.setLocation(updatedJob.getLocation());
            jobRepository.save(job);                           //After updation,
            return true;                                       //it returns true
        }
        else {
            return false;
        }
    }

    @Override
    public boolean deleteJobById(Long id) {
        Job job =jobRepository.findById(id).orElse(null);
        if(job != null){
            jobRepository.delete(job);
            return true;
        }
        else{
            return false;
        }
    }
}

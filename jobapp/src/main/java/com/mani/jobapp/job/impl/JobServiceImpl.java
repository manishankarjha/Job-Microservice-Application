package com.mani.jobapp.job.impl;

import com.mani.jobapp.job.Job;
import com.mani.jobapp.job.JobRepository;
import com.mani.jobapp.job.JobService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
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

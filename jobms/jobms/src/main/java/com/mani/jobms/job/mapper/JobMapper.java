package com.mani.jobms.job.mapper;

import com.mani.jobms.job.Job;
import com.mani.jobms.job.dto.JobDTO;
import com.mani.jobms.job.external.Company;
import com.mani.jobms.job.external.Review;

import java.util.List;

//To map the required company objects and the job objects to JobWithCompanyDTO, we need this mapper class
public class JobMapper {
    public static JobDTO mapToJobWithCompanyDTO(Job job, Company company, List<Review> reviews){

        JobDTO jobDTO = new JobDTO();

        jobDTO.setId(job.getId());
        jobDTO.setTitle(job.getTitle());
        jobDTO.setDescription(job.getDescription());
        jobDTO.setMinSalary(job.getMinSalary());
        jobDTO.setMaxSalary(job.getMaxSalary());
        jobDTO.setLocation(job.getLocation());

        jobDTO.setCompany(company);
        jobDTO.setReviews(reviews);

        return jobDTO;
    }
}

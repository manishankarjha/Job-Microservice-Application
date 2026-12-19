package com.mani.jobms.job;

import com.mani.jobms.job.dto.JobDTO;

import java.util.List;

public interface JobService {

    List<JobDTO> getAllJobs();

    JobDTO getJobById(Long id);

    void createJob(Job job);

    boolean updateJob(Long id, Job updatedJob);

    boolean deleteJobById(Long id);

}

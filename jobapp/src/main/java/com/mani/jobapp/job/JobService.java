package com.mani.jobapp.job;

import java.util.List;

public interface JobService {

    List<Job> getAllJobs();

    Job getJobById(Long id);

    void createJob(Job job);

    boolean updateJob(Long id, Job updatedJob);

    boolean deleteJobById(Long id);

}

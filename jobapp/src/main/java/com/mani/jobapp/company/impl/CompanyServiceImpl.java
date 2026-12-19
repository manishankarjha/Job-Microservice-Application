package com.mani.jobapp.company.impl;

import com.mani.jobapp.company.Company;
import com.mani.jobapp.company.CompanyRepository;
import com.mani.jobapp.company.CompanyService;
import com.mani.jobapp.job.JobRepository;
import com.mani.jobapp.review.ReviewRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;
    private ReviewRepository reviewRepository;
    private JobRepository jobRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository, ReviewRepository reviewRepository, JobRepository jobRepository) {
        this.companyRepository = companyRepository;
        this.reviewRepository = reviewRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public void createCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public boolean updateCompany(Long id, Company updatedCompany) {
        Company company = companyRepository.findById(id).orElse(null);
        if (company != null){
            company.setName(updatedCompany.getName());
            company.setDescription(updatedCompany.getDescription());
            company.setJobs(updatedCompany.getJobs());
            company.setReviews(updatedCompany.getReviews());
            companyRepository.save(company);                   //After updation,
            return true;                                       //it returns true
        }
        return false;
    }

    @Override
    @Transactional                                       //Apply @Transactional to service methods that require database operations.
    public boolean deleteCompany(Long id) {
        if (companyRepository.existsById(id)){

            // As the company have foreign references for Job and Review, so if we delete the company without deleting its jobs and reviews,
            // it will raise error "Referential integrity constraint violation"
            //Delete all reviews associated with this company
            reviewRepository.deleteByCompanyId(id);
            // Delete all jobs associated with this company
            jobRepository.deleteByCompanyId(id);

            // Now delete the company
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

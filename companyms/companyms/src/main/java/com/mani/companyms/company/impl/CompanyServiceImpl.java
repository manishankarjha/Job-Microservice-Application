package com.mani.companyms.company.impl;

import com.mani.companyms.company.Company;
import com.mani.companyms.company.CompanyRepository;
import com.mani.companyms.company.CompanyService;

import com.mani.companyms.company.clients.ReviewClient;
import com.mani.companyms.company.dto.ReviewMessage;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;
    private ReviewClient reviewClient;

    public CompanyServiceImpl(CompanyRepository companyRepository, ReviewClient reviewClient) {     //added ReviewClient in the constructor so that it's provided at the runtime
        this.companyRepository = companyRepository;
        this.reviewClient = reviewClient;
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
            company.setRating(updatedCompany.getRating());
            companyRepository.save(company);                   //After updation,
            return true;                                       //it returns true
        }
        return false;
    }

    @Override
    @Transactional                                       //Apply @Transactional to service methods that require database operations.
    public boolean deleteCompany(Long id) {
        if (companyRepository.existsById(id)){
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public void updateCompanyRating(ReviewMessage reviewMessage) {            //this method is called once the message is consumed
        System.out.println(reviewMessage.getDescription());                   //the moment CompanyService starts, it'll check the messages in the queue and will read whatever is pending

        //To update the companyRating(avg Rating of a company based on all the reviews against it):
        //Once the message is received by the implementation over here, we will make a call to the review service and to review service, we will pass in the companyId in the API & we will fetch the updatedCompanyRating for that particular company,
        // as all reviews are there inside the review service, so we can't calculate the average rating for a company

        //Review Service publishes a message only when a new review is added
        //Whenever there is a new review, company service will get the message & it will call a new endpoint of Review Service which will return the average rating of that particular company against which the review was published
        //And Company Service will know the companyId (against which review is added) through the message consumed from the queue
        //After that it will update that average rating(against that company) in its database

        //To call the "/averageRating" endpoint of ReviewService from CompanyService, we need to configure OpenFeign in companyService

        Company company = companyRepository.findById(reviewMessage.getCompanyId())
                .orElseThrow(() -> new NotFoundException("This companyId: " + reviewMessage.getCompanyId() + " not found"));

        Double averageRating = reviewClient.getAverageRatingForCompany(reviewMessage.getCompanyId());

        company.setRating(averageRating);
        companyRepository.save(company);

    }
}

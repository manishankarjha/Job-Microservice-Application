package com.mani.companyms.company;
import com.mani.companyms.company.dto.ReviewMessage;

import java.util.List;

public interface CompanyService {

    List<Company> getAllCompanies();

    Company getCompanyById(Long id);

    void createCompany(Company company);

    boolean updateCompany(Long id, Company updatedCompany);

    boolean deleteCompany(Long id);

    void updateCompanyRating(ReviewMessage reviewMessage);
}

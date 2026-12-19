package com.mani.jobapp.company;
import java.util.List;

public interface CompanyService {

    List<Company> getAllCompanies();

    Company getCompanyById(Long id);

    void createCompany(Company company);

    boolean updateCompany(Long id, Company updatedCompany);

    boolean deleteCompany(Long id);

}

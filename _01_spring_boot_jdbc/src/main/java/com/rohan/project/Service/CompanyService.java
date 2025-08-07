package com.rohan.project.Service;

import com.rohan.project.Dao.CompanyDao;
import com.rohan.project.Model.Company;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CompanyService {

    CompanyDao companyDao;

    public List<Company> getCompanies() {
        return companyDao.getCompanies();
    }
}

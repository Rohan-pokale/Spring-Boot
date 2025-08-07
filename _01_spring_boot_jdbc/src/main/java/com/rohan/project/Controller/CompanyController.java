package com.rohan.project.Controller;

import com.rohan.project.Model.Company;
import com.rohan.project.Service.CompanyService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@AllArgsConstructor
public class CompanyController {

    CompanyService service;
    public List<Company> getCompanies() {
        return service.getCompanies();
    }
}

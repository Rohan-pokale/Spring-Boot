package com.rohan.project.Dao;

import com.rohan.project.Model.Company;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@AllArgsConstructor
@Repository
public class CompanyDao {

    private final JdbcTemplate jdbcTemplate;

    public List<Company> getCompanies() {
        RowMapper<Company> rowMapper = (rs, rowNum) -> {
            Company company = new Company();
            company.setName(rs.getString("name"));
            company.setAddress(rs.getString("address"));
            company.setPhoneNumber(rs.getString("phoneNumber"));
            company.setEmail(rs.getString("email"));
            return company;
        };
        return jdbcTemplate.query("SELECT * FROM company", rowMapper);
    }
}


package com.company;

import com.company.model.Employee;
import com.company.service.OrganizationAnalyzer;
import com.company.util.CSVReader;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        String filePath = "src/main/resources/employees.csv";

        List<Employee> employees = CSVReader.read(filePath);

        OrganizationAnalyzer analyzer = new OrganizationAnalyzer();
        analyzer.build(employees);

        analyzer.analyzeSalaries();
        analyzer.analyzeDepth();
    }
}

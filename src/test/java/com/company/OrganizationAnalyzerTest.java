
package com.company;

import com.company.model.Employee;
import com.company.service.OrganizationAnalyzer;
import org.junit.jupiter.api.Test;

import java.util.*;

public class OrganizationAnalyzerTest {

    @Test
    void testSalaryValidation() {
        Employee m = new Employee(1, "M", "X", 1000, null);
        Employee e1 = new Employee(2, "A", "Y", 500, 1);
        Employee e2 = new Employee(3, "B", "Z", 500, 1);

        OrganizationAnalyzer analyzer = new OrganizationAnalyzer();
        analyzer.build(Arrays.asList(m, e1, e2));

        analyzer.analyzeSalaries();
    }
}

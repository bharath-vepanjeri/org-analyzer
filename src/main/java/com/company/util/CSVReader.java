package com.company.util;

import com.company.model.Employee;

import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<Employee> read(String filePath) throws IOException {
        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {

                // Skip empty lines
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",");

                // Basic validation
                if (p.length < 4) {
                    throw new IllegalArgumentException("Invalid CSV row: " + line);
                }

                int id = Integer.parseInt(p[0].trim());
                String first = p[1].trim();
                String last = p[2].trim();
                double salary = Double.parseDouble(p[3].trim());

                // Safe managerId parsing
                Integer managerId = null;
                if (p.length > 4 && p[4] != null && !p[4].trim().isEmpty()) {
                    managerId = Integer.parseInt(p[4].trim());
                }

                list.add(new Employee(id, first, last, salary, managerId));
            }
        }

        return list;
    }
}

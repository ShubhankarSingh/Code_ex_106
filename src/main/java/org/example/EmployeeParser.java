package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeParser {

    public static List<Employee> parse(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // Split CSV by comma
                String[] parts = line.split(",");

                if (parts.length < 4) continue; // skip invalid lines

                int id = Integer.parseInt(parts[0].trim());
                String firstName = parts[1].trim();
                String lastName = parts[2].trim();
                double salary = Double.parseDouble(parts[3].trim());
                Integer managerId = null;

                if (parts.length > 4 && !parts[4].trim().isEmpty()) {
                    managerId = Integer.parseInt(parts[4].trim());
                }

                employees.add(new Employee(id, firstName, lastName, salary, managerId));
            }
        }

        return employees;
    }
}

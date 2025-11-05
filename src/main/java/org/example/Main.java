package org.example;

import java.io.IOException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String filePath = "src/Employee-data.csv";

        try {
            List<Employee> employees = EmployeeParser.parse(filePath);
            AnalyzeReport analyzeReport = new AnalyzeReport(employees);

            analyzeReport.analyzeManagerSalaries();
            System.out.println();
            analyzeReport.analyzeReportingLines();

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}

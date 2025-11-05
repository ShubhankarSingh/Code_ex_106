package org.example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyzeReport {

    private final Map<Integer, Employee> employeeMap;
    private final Map<Integer, List<Employee>> subordinatesMap;

    public AnalyzeReport(List<Employee> employees) {
        // Map of all employees by ID
        this.employeeMap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e));

        // Group subordinates by manager ID
        this.subordinatesMap = employees.stream()
                .filter(e -> e.getManagerId() != null)
                .collect(Collectors.groupingBy(Employee::getManagerId));

        System.out.println("\n*** Employee Map ***");
        for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n *** Manager to Subordinates Map ***");
        for (Map.Entry<Integer, List<Employee>> entry : subordinatesMap.entrySet()) {
            System.out.println("Manager ID: " + entry.getKey());
            for (Employee e : entry.getValue()) {
                System.out.println("   " + e);
            }
        }
        System.out.println("**************************\n");
    }

     //Reports managers who earn less or more than allowed range (20–40% above direct subordinates' avg salary)
     public void analyzeManagerSalaries() {
        System.out.println("---- Salary  ----");

        for (var entry : subordinatesMap.entrySet()) {
            int managerId = entry.getKey();
            Employee manager = employeeMap.get(managerId);
            List<Employee> subordinates = entry.getValue();

            double avgSubSalary = subordinates.stream()
                    .mapToDouble(Employee::getSalary)
                    .average()
                    .orElse(0.0);

            double minAllowed = avgSubSalary * 1.2;
            double maxAllowed = avgSubSalary * 1.4;

            if (manager.getSalary() < minAllowed) {
                double diff = minAllowed - manager.getSalary();
                System.out.printf("%s %s earns %.2f less than required (avg subordinates = %.2f)%n",
                        manager.getFirstName(), manager.getLastName(), diff, avgSubSalary);
            } else if (manager.getSalary() > maxAllowed) {
                double diff = manager.getSalary() - maxAllowed;
                System.out.printf("%s %s earns %.2f more than allowed (avg subordinates = %.2f)%n",
                        manager.getFirstName(), manager.getLastName(), diff, avgSubSalary);
            }
        }

    }

    //Reports employees whose reporting line is longer than 2 levels.
    public void analyzeReportingLines() {
        System.out.println("---- Reporting Line ----");
        for (Employee e : employeeMap.values()) {
            int chainLength = countManagerLevels(e);
            if (chainLength > 2) {
                System.out.printf("%s %s has a reporting line which is too long (total: %d)%n", e.getFirstName(), e.getLastName(), chainLength);
            }
        }
    }

    //Count number of managers above this employee.
    private int countManagerLevels(Employee e) {
        int depth = 0;
        Integer managerId = e.getManagerId();

        while (managerId != null) {
            depth++;
            Employee manager = employeeMap.get(managerId);
            if (manager == null) break;
            managerId = manager.getManagerId();
        }
        return depth;
    }
}

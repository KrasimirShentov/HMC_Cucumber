package uni.pu.fmi.repo;

import uni.pu.fmi.model.Company;
import uni.pu.fmi.model.Department;

import java.util.ArrayList;
import java.util.List;

public class DepartmentRepo {

    public static List<Department> findAll() {
        Company company = CompanyRepo.findByName("HMC Bulgaria");

        List<Department> departments = new ArrayList<>();

        departments.add(new Department(
                "HR",
                "Human Resources Department",
                "Administration",
                "hr@hmc.bg",
                "0888123456",
                company
        ));

        departments.add(new Department(
                "IT",
                "Information Technology Department",
                "Technical",
                "it@hmc.bg",
                "0888654321",
                company
        ));

        departments.add(new Department(
                "Finance",
                "Finance Department",
                "Administration",
                "finance@hmc.bg",
                "0888777888",
                company
        ));

        return departments;
    }

    public static Department findByName(String name) {
        return findAll()
                .stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
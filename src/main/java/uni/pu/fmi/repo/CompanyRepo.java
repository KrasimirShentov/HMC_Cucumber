package uni.pu.fmi.repo;

import uni.pu.fmi.model.Company;

import java.util.ArrayList;
import java.util.List;

public class CompanyRepo {

    public static List<Company> findAll() {
        List<Company> companies = new ArrayList<>();

        companies.add(new Company(
                "HMC Bulgaria",
                "1 bul",
                "0889999999",
                "hmc@gmail.com",
                "Human Capital Management company",
                new ArrayList<>(),
                new ArrayList<>()
        ));

        companies.add(new Company(
                "Tech Solutions",
                "2 Software Street",
                "0888888888",
                "tech@gmail.com",
                "Software development company",
                new ArrayList<>(),
                new ArrayList<>()
        ));

        return companies;
    }

    public static Company findByName(String name) {
        return findAll()
                .stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
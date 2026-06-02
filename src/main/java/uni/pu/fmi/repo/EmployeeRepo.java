package uni.pu.fmi.repo;

import uni.pu.fmi.model.Department;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.model.GenderType;
import uni.pu.fmi.model.Training;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepo {

    public static List<Employee> findAll() {
        Department hr = DepartmentRepo.findByName("HR");
        Department it = DepartmentRepo.findByName("IT");
        Department finance = DepartmentRepo.findByName("Finance");

        Training javaTraining = TrainingRepo.findByPositionName("Java Developer");
        Training hrTraining = TrainingRepo.findByPositionName("HR Specialist");
        Training financeTraining = TrainingRepo.findByPositionName("Accountant");

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(
                "Ivan",
                "Petrov",
                25,
                "ivan.petrov@hmc.bg",
                "Java Developer",
                GenderType.MALE,
                it,
                javaTraining
        ));

        employees.add(new Employee(
                "Maria",
                "Ivanova",
                30,
                "maria.ivanova@hmc.bg",
                "HR Specialist",
                GenderType.FEMALE,
                hr,
                hrTraining
        ));

        employees.add(new Employee(
                "Georgi",
                "Dimitrov",
                28,
                "georgi.dimitrov@hmc.bg",
                "Accountant",
                GenderType.MALE,
                finance,
                financeTraining
        ));

        employees.add(new Employee(
                "Petar",
                "Georgiev",
                35,
                "petar.georgiev@hmc.bg",
                "Java Developer",
                GenderType.MALE,
                it,
                null
        ));

        return employees;
    }
}
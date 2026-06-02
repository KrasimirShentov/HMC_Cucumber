package uni.pu.fmi.service;

import org.apache.commons.lang3.StringUtils;
import uni.pu.fmi.model.Department;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.model.GenderType;

public class EmployeeService {

    public Employee create(String name,
                           String surname,
                           int age,
                           String email,
                           String position,
                           GenderType gender,
                           Department department) throws ValidationException {

        if (StringUtils.isAnyBlank(name, surname, email, position)) {
            throw new ValidationException("няма данни");
        }

        if (age < 18) {
            throw new ValidationException("служителят трябва да е пълнолетен");
        }

        if (age > 65) {
            throw new ValidationException("невалидна възраст");
        }

        if (!email.contains("@")) {
            throw new ValidationException("невалиден имейл");
        }

        if (gender == null) {
            throw new ValidationException("липсва пол");
        }

        if (department == null) {
            throw new ValidationException("липсва отдел");
        }

        return new Employee(name, surname, age, email, position, gender, department, null);
    }
}
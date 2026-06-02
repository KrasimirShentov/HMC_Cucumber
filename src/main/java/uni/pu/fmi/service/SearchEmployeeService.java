package uni.pu.fmi.service;

import org.apache.commons.lang3.StringUtils;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.repo.EmployeeRepo;

import java.util.List;
import java.util.function.Predicate;

public class SearchEmployeeService {

    public List<Employee> find(String name, String departmentName, String position) throws ValidationException {
        name = StringUtils.trimToEmpty(name);
        departmentName = StringUtils.trimToEmpty(departmentName);
        position = StringUtils.trimToEmpty(position);

        if (name.length() > 32) {
            throw new ValidationException("името е максимум 32 символа");
        }

        if (departmentName.length() > 32) {
            throw new ValidationException("отделът е максимум 32 символа");
        }

        if (position.length() > 32) {
            throw new ValidationException("позицията е максимум 32 символа");
        }

        return EmployeeRepo.findAll()
                .stream()
                .filter(getPredicate(name, departmentName, position))
                .toList();
    }

    private Predicate<Employee> getPredicate(String name, String departmentName, String position) {
        return employee -> {
            boolean matchesName = StringUtils.isBlank(name)
                    || employee.getName().equalsIgnoreCase(name);

            boolean matchesDepartment = StringUtils.isBlank(departmentName)
                    || employee.getDepartment().getName().equalsIgnoreCase(departmentName);

            boolean matchesPosition = StringUtils.isBlank(position)
                    || employee.getPosition().equalsIgnoreCase(position);

            return matchesName && matchesDepartment && matchesPosition;
        };
    }
}
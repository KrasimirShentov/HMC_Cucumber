package uni.pu.fmi.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    private String name;
    private String address;
    private String phone;
    private String email;
    private String description;
    private List<Department> departments;
    private List<Employee> employees;
}
package uni.pu.fmi.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private String name;
    private String surname;
    private int age;
    private String email;
    private String position;
    private GenderType gender;
    private Department department;
    private Training training;
}
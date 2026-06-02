package uni.pu.fmi.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    private String name;
    private String description;
    private String type;
    private String email;
    private String phoneNumber;
    private Company company;
}
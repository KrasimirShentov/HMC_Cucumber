package uni.pu.fmi;

import lombok.Getter;
import lombok.Setter;
import uni.pu.fmi.model.Employee;

@Getter
@Setter
public class Context {
    private String error = "";
    private Employee employee;
    private String result = "";
}
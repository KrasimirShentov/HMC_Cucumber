package uni.pu.fmi.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Training {
    private String type;
    private String positionName;
    private String description;
    private int trainingHours;
}
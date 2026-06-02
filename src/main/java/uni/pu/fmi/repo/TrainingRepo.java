package uni.pu.fmi.repo;

import uni.pu.fmi.model.Training;

import java.util.ArrayList;
import java.util.List;

public class TrainingRepo {

    public static List<Training> findAll() {
        List<Training> trainings = new ArrayList<>();

        trainings.add(new Training(
                "Technical",
                "Java Developer",
                "Java and Spring Boot training",
                40
        ));

        trainings.add(new Training(
                "Soft Skills",
                "HR Specialist",
                "Communication and recruitment training",
                20
        ));

        trainings.add(new Training(
                "Finance",
                "Accountant",
                "Accounting and reporting training",
                30
        ));

        return trainings;
    }

    public static Training findByPositionName(String positionName) {
        return findAll()
                .stream()
                .filter(t -> t.getPositionName().equalsIgnoreCase(positionName))
                .findFirst()
                .orElse(null);
    }
}
package uni.pu.fmi.service;

import uni.pu.fmi.model.Employee;
import uni.pu.fmi.model.Training;

public class TrainingService {

    public String assignTraining(Employee employee, Training training) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("липсва служител");
        }

        if (training == null) {
            throw new ValidationException("липсва обучение");
        }

        if (training.getTrainingHours() <= 0) {
            throw new ValidationException("невалиден брой часове");
        }

        if (!employee.getPosition().equalsIgnoreCase(training.getPositionName())) {
            throw new ValidationException("обучението не е подходящо за позицията");
        }

        employee.setTraining(training);

        return "OK";
    }
}
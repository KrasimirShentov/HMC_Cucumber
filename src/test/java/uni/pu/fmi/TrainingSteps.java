package uni.pu.fmi;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uni.pu.fmi.model.Department;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.model.GenderType;
import uni.pu.fmi.model.Training;
import uni.pu.fmi.repo.DepartmentRepo;
import uni.pu.fmi.repo.EmployeeRepo;
import uni.pu.fmi.repo.TrainingRepo;
import uni.pu.fmi.service.TrainingService;
import uni.pu.fmi.service.ValidationException;

import static org.junit.Assert.*;

public class TrainingSteps {

    private final Context context = new Context();

    private Employee employee;
    private Training training;

    @Given("Потребителят отваря екрана за назначаване на обучение")
    public void openAssignTrainingScreen() {
        context.setError("");
        context.setResult("");
        context.setEmployee(null);
        employee = null;
        training = null;
    }

    @When("избере служител с име {string}")
    public void chooseEmployeeByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            employee = null;
            return;
        }

        employee = EmployeeRepo.findAll()
                .stream()
                .filter(e -> e.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @When("избере обучение за позиция {string}")
    public void chooseTrainingByPosition(String positionName) {
        if (positionName == null || positionName.trim().isEmpty()) {
            training = null;
            return;
        }

        training = TrainingRepo.findByPositionName(positionName);
    }

    @When("създаде обучение с тип {string}, позиция {string}, описание {string}, и часове {int}")
    public void createCustomTraining(String type, String positionName, String description, int hours) {
        training = new Training(type, positionName, description, hours);
    }

    @When("създаде служител за позиция {string}")
    public void createCustomEmployee(String position) {
        Department department = DepartmentRepo.findByName("IT");

        employee = new Employee(
                "Test",
                "Employee",
                25,
                "test.employee@hmc.bg",
                position,
                GenderType.MALE,
                department,
                null
        );
    }

    @When("натисне бутона за назначаване на обучение")
    public void clickAssignTrainingButton() {
        TrainingService trainingService = new TrainingService();

        try {
            String result = trainingService.assignTraining(employee, training);
            context.setEmployee(employee);
            context.setResult(result);
        } catch (ValidationException e) {
            context.setError(e.getMessage());
        }
    }

    @Then("обучението е назначено успешно")
    public void trainingIsAssignedSuccessfully() {
        assertNotNull(context.getEmployee());
        assertNotNull(context.getEmployee().getTraining());
        assertEquals("OK", context.getResult());
    }

    @Then("обучението не е назначено")
    public void trainingIsNotAssigned() {
        assertNotEquals("OK", context.getResult());
    }

    @Then("грешка при обучение: {string}")
    public void checkTrainingError(String expectedError) {
        assertEquals(expectedError, context.getError());
    }
}
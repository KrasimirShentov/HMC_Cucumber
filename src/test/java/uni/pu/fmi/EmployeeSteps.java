package uni.pu.fmi;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uni.pu.fmi.model.Department;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.model.GenderType;
import uni.pu.fmi.repo.DepartmentRepo;
import uni.pu.fmi.service.EmployeeService;
import uni.pu.fmi.service.ValidationException;

import static org.junit.Assert.*;

public class EmployeeSteps {

    private final Context context = new Context();

    private String name;
    private String surname;
    private int age;
    private String email;
    private String position;
    private GenderType gender;
    private Department department;

    @Given("Потребителят отваря екрана за създаване на служител")
    public void openCreateEmployeeScreen() {
        context.setError("");
        context.setEmployee(null);
        context.setResult("");
    }

    @When("въведе име {string}")
    public void enterName(String name) {
        this.name = name;
    }

    @When("въведе фамилия {string}")
    public void enterSurname(String surname) {
        this.surname = surname;
    }

    @When("въведе възраст {int}")
    public void enterAge(int age) {
        this.age = age;
    }

    @When("въведе имейл {string}")
    public void enterEmail(String email) {
        this.email = email;
    }

    @When("въведе позиция {string}")
    public void enterPosition(String position) {
        this.position = position;
    }

    @When("избере пол {string}")
    public void chooseGender(String genderText) {
        if (genderText == null || genderText.trim().isEmpty()) {
            this.gender = null;
            return;
        }

        this.gender = GenderType.valueOf(genderText);
    }

    @When("избере отдел {string}")
    public void chooseDepartment(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            this.department = null;
            return;
        }

        this.department = DepartmentRepo.findByName(departmentName);
    }

    @When("натисне бутона за създаване на служител")
    public void clickCreateEmployeeButton() {
        EmployeeService employeeService = new EmployeeService();

        try {
            Employee employee = employeeService.create(
                    name,
                    surname,
                    age,
                    email,
                    position,
                    gender,
                    department
            );

            context.setEmployee(employee);
            context.setResult("OK");
        } catch (ValidationException e) {
            context.setError(e.getMessage());
        }
    }

    @Then("служителят е създаден успешно")
    public void employeeIsCreatedSuccessfully() {
        assertNotNull(context.getEmployee());
        assertEquals("OK", context.getResult());
    }

    @Then("служителят не е създаден")
    public void employeeIsNotCreated() {
        assertNull(context.getEmployee());
    }

    @Then("грешка при служител: {string}")
    public void checkEmployeeError(String expectedError) {
        assertEquals(expectedError, context.getError());
    }
}
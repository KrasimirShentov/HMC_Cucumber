package uni.pu.fmi;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uni.pu.fmi.model.Employee;
import uni.pu.fmi.service.SearchEmployeeService;
import uni.pu.fmi.service.ValidationException;
import uni.pu.fmi.Context;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class SearchEmployeeSteps {

    private final Context context = new Context();

    private String name;
    private String department;
    private String position;

    private List<Employee> employees = new ArrayList<>();

    @Given("Потребителят отваря екрана за търсене на служители")
    public void openSearchEmployeeScreen() {
        context.setError("");
        employees = new ArrayList<>();
    }

    @When("въведе име за търсене {string}")
    public void enterSearchName(String name) {
        this.name = name;
    }

    @When("въведе отдел за търсене {string}")
    public void enterSearchDepartment(String department) {
        this.department = department;
    }

    @When("въведе позиция за търсене {string}")
    public void enterSearchPosition(String position) {
        this.position = position;
    }

    @When("натисне бутона за търсене на служители")
    public void clickSearchEmployeesButton() {
        SearchEmployeeService searchService = new SearchEmployeeService();

        try {
            employees = searchService.find(name, department, position);
        } catch (ValidationException e) {
            context.setError(e.getMessage());
        }
    }

    @Then("показват се {int} служители")
    public void checkEmployeesCount(int expectedCount) {
        assertNotNull(employees);
        assertEquals(expectedCount, employees.size());
    }

    @Then("грешка при търсене: {string}")
    public void checkSearchError(String expectedError) {
        assertEquals(expectedError, context.getError());
    }
}
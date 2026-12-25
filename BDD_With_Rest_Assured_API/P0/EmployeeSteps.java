package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.LinkedHashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.nullValue;

public class EmployeeSteps {

    private String baseUri;
    private Map<String, Object> payload;
    private Response response;

    @Given("the Employee API is configured")
    public void configureEmployeeApi() {
        baseUri = System.getProperty("api.baseUri", "http://localhost:8080");
    }

    @Given("an employee payload with name {string}, department {string}, and salary {string}")
    public void prepareEmployeePayload(String name, String department, String salary) {
        payload = new LinkedHashMap<>();

        // A blank cell means the corresponding key is omitted from the JSON.
        if (!name.isEmpty()) {
            payload.put("name", name);
        }
        if (!department.isEmpty()) {
            payload.put("department", department);
        }
        if (!salary.isEmpty()) {
            payload.put("salary", Integer.parseInt(salary));
        }
    }

    @When("I send a POST request to create the employee")
    public void createEmployee() {
        response = given()
                .baseUri(baseUri)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/employees");
    }

    @Then("the response status should be {int}")
    public void validateStatus(int status) {
        response.then().log().ifValidationFails().statusCode(status);
    }

    @Then("the response should match the {string} outcome with message {string}")
    public void validateResponse(String result, String expectedMessage) {
        switch (result) {
            case "created":
                validateCreatedEmployee();
                break;
            case "rejected":
                validateRejectedEmployee(expectedMessage);
                break;
            default:
                throw new IllegalArgumentException("Unknown expected outcome: " + result);
        }
    }

    private void validateCreatedEmployee() {
        response.then().log().ifValidationFails()
                .contentType(ContentType.JSON)
                .body("id", greaterThan(0))
                .body("name", equalTo(payload.get("name")))
                .body("department", equalTo(payload.get("department")))
                .body("salary", equalTo(payload.get("salary")));
    }

    private void validateRejectedEmployee(String expectedMessage) {
        response.then().log().ifValidationFails()
                .contentType(ContentType.JSON)
                .body("message", equalTo(expectedMessage))
                .body("id", nullValue());
    }
}

Feature: Validation of the employee creation endpoint

  Background:
    Given the Employee API is configured

  Scenario Outline: Create employee with <testCase>
    Given an employee payload with name "<name>", department "<department>", and salary "<salary>"
    When I send a POST request to create the employee
    Then the response status should be <status>
    And the response should match the "<result>" outcome with message "<message>"

    Examples:
      | testCase           | name  | department | salary | status | result   | message                 |
      | valid data         | Anil  | QA         | 65000  | 201    | created  |                         |
      | missing name       |       | HR         | 55000  | 400    | rejected | name is required        |
      | missing department | Priya |            | 70000  | 400    | rejected | department is required  |
      | missing salary     | Kiran | QA         |        | 400    | rejected | salary is required      |
      | negative salary    | Neha  | IT         | -500   | 400    | rejected | salary must be positive |
      | invalid department | Ravi  | UNKNOWN    | 60000  | 400    | rejected | department is invalid   |

============================================================================================================================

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


package stepdefs;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.cucumber.java.en.*;
import utils.ConfigReader;
import utils.JsonUtils;

import static org.junit.Assert.*;

public class GetUserSteps {

    private Response response;

    @Given("I set the base API endpoint")
    public void i_set_the_base_api_endpoint() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
    }

    @When("I send a GET request to the user endpoint")
    public void i_send_a_get_request_to_the_user_endpoint() {
        String endpoint = JsonUtils.getValue("user.id");
        response = RestAssured
                .given()
                .when()
                .get(endpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        assertEquals(statusCode.intValue(), response.getStatusCode());
    }

    @Then("the response should contain the expected user name")
    public void the_response_should_contain_the_expected_user_name() {
        String expectedName = JsonUtils.getValue("user.expectedName");
        String responseBody = response.getBody().asString();
        assertTrue("Response does not contain expected name", responseBody.contains(expectedName));
    }
}

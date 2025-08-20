package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

import static org.testng.Assert.assertEquals;
import java.util.Map;
import org.testng.Assert;
import static org.hamcrest.Matchers.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pojo.PojoClass;

public class BookingServiceSteps {

	ConfigReader reader = new ConfigReader();
	PojoClass pc = new PojoClass();
	Response res;
	String accessToken;
	RequestSpecification request;
	private static final Logger log = LogManager.getLogger(BookingServiceSteps.class);

	@Given("Get the valid access token")
	public void get_the_valid_access_token() {

		baseURI = reader.getBaseUrl();
		pc.setUsername("user1");
		pc.setPassword("pass123");
		log.info("Base URI set to {}", baseURI);

		// Get auth code
		log.info("Requesting auth code for username: user1");
		String auth_code = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("username", pc.getUsername())
				.formParam("password", pc.getPassword())
				
				.when()
				.post("/OAuthRestApi/webapi/auth/login").jsonPath().getString("auth_code");

		log.info("Received auth code: {}", auth_code);

		// Get access token
		log.info("Requesting access token using auth code");
		res = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("auth_code", auth_code)
				
				.when()
				.post("/OAuthRestApi/webapi/auth/token");

		Assert.assertEquals(res.getStatusCode(), 200, "Access token request failed");
		accessToken = res.jsonPath().getString("access_token");
		log.info("Access token received: {}", accessToken);
	}

	@When("I send a POST request to {string} with the following details {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void i_send_a_post_request_to_with_the_following_details(String endpoint, String bookingId,
			String bookingDate, String departCity, String arrivalCity, String passengerCount, String trainName,
			String passengerName, String trainClass, String ticketType) {

		log.info("Sending POST request to endpoint: {}", endpoint);
		log.info(
				"Booking details: bookingId={}, bookingDate={}, departCity={}, arrivalCity={}, passengerCount={}, trainName={}, passengerName={}, trainClass={}, ticketType={}",
				bookingId, bookingDate, departCity, arrivalCity, passengerCount, trainName, passengerName, trainClass,
				ticketType);

		res = given()
				.contentType("application/x-www-form-urlencoded")
				.accept("application/json")
				.header("Authorization", "Bearer " + accessToken).formParam("bookingId", bookingId)
				.formParam("bookingDate", bookingDate).formParam("departCity", departCity)
				.formParam("arrivalCity", arrivalCity).formParam("passengerCount", passengerCount)
				.formParam("trainName", trainName).formParam("passengerName", passengerName)
				.formParam("trainClass", trainClass).formParam("ticketType", ticketType)
				
				.when().post(endpoint);

		log.info("POST request completed with status code: {}", res.getStatusCode());
	}

	@Then("the status code should be {int}")
	public void the_status_code_should_be(Integer expectedStatusCode) {
		log.info("Validating status code. Expected: {}, Actual: {}", expectedStatusCode, res.getStatusCode());
		Assert.assertEquals(res.getStatusCode(), expectedStatusCode.intValue());
	}

	@Then("the response list should contain the passenger {string}")
	public void the_response_list_should_contain_the_passenger(String passengerName) {
		log.info("Checking if passenger '{}' exists in the response list", passengerName);
		res.then().assertThat().body("passengerName", hasItem(passengerName));
		log.info("Passenger '{}' found successfully", passengerName);
		log.debug("Full Response Body: {}", res.getBody().asString());
	}

	@When("I send a GET request to {string}")
	public void i_send_a_get_request_to(String endpoint) {
		log.info("Sending GET request to endpoint: {}", endpoint);
		res = given().accept("application/json").header("Authorization", "Bearer " + accessToken).when().get(endpoint);
		log.info("GET request completed with status code: {}", res.getStatusCode());
	}

	@Then("the response list should not be empty")
	public void the_response_list_should_not_be_empty() {
		log.info("Validating that the response list is not empty");
		res.then().body("$", not(empty()));
	}

	@Then("the response body should have passenger name {string}")
	public void the_response_body_should_have_passenger_name(String passengerName) {
		String actualPassengerName = res.jsonPath().getString("passengerName");
		log.info("Expected Passenger Name: {}, Actual Passenger Name: {}", passengerName, actualPassengerName);
		assertEquals(actualPassengerName, passengerName);
	}

	@Then("all bookings in the response should be for the {string} class")
	public void all_bookings_in_the_response_should_be_for_the_class(String expectedTravelClass) {
		String travelClass = res.jsonPath().getString("trainClass");
		log.info("Expected Train Class: {}, Actual Train Class: {}", expectedTravelClass, travelClass);
		assertEquals(travelClass, expectedTravelClass);
	}

	@When("I send a DELETE request to {string}")
	public void i_send_a_delete_request_to(String endpoint) {
		log.info("Sending DELETE request to endpoint: {}", endpoint);
		res = given()
				.accept("application/json")
				.header("Authorization", "Bearer " + accessToken)
				
				.when()
				.delete(endpoint);
		log.info("DELETE request completed with status code: {}", res.getStatusCode());
	}

	@When("I send a POST request to {string} with incomplete details:")
	public void i_send_a_post_request_to_with_incomplete_details(String endpoint,
			io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> bookingData = dataTable.asMaps().get(0);
		log.info("Sending POST request to endpoint: {} with incomplete details: {}", endpoint, bookingData);
		res = given()
				.contentType("application/x-www-form-urlencoded")
				.accept("application/json")
				.header("Authorization", "Bearer " + accessToken)
				.formParams(bookingData)
				
				.when().post(endpoint);
		log.info("POST request with incomplete details completed with status code: {}", res.getStatusCode());
	}
}

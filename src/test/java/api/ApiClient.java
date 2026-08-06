package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ConfigReader;

public final class ApiClient {

    private static final Logger LOGGER = LogManager.getLogger(ApiClient.class);

    static {
        RestAssured.baseURI = ConfigReader.getApiBaseUrl();
    }

    private ApiClient() {
    }

    private static RequestSpecification request() {
        return RestAssured.given().log().ifValidationFails();
    }

    public static Response get(String endpoint) {
        LOGGER.info("GET მოთხოვნა: {}{}", ConfigReader.getApiBaseUrl(), endpoint);
        Response response = request().get(endpoint);
        LOGGER.info("პასუხის სტატუს კოდი: {}", response.statusCode());
        return response;
    }

    public static Response post(String endpoint, Object body) {
        LOGGER.info("POST მოთხოვნა: {}{}", ConfigReader.getApiBaseUrl(), endpoint);
        Response response = request().contentType("application/json").body(body).post(endpoint);
        LOGGER.info("პასუხის სტატუს კოდი: {}", response.statusCode());
        return response;
    }
}
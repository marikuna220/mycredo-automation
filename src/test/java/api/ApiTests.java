package api;

import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("API ტესტები (RestAssured)")
public class ApiTests {

    @Test(description = "GET /users/1 აბრუნებს 200 სტატუსს და სწორ user id-ს")
    @Step("GET /users/1 გამოძახება და პასუხის დამოწმება")
    public void getSingleUserReturnsExpectedStatusAndId() {
        Response response = ApiClient.get("/users/1");

        Assert.assertEquals(response.statusCode(), 200,
                "მოსალოდნელი იყო 200 OK, მაგრამ მივიღეთ: " + response.statusCode());

        int userId = response.jsonPath().getInt("id");
        Assert.assertEquals(userId, 1, "პასუხში მოსალოდნელი user id არ ემთხვევა");
    }
}
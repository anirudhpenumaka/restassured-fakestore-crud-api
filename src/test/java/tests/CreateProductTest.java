package tests;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CreateProductTest extends BaseTest {

    @Test
    public void createProduct() {

        JSONObject body = new JSONObject();
        body.put("title", "Automation Product");
        body.put("price", 100);
        body.put("description", "Created via API Testing");
        body.put("image", "https://i.pravatar.cc");
        body.put("category", "electronics");

        Response response =
                given()
                   .contentType(ContentType.JSON)
                   .body(body.toString())
                .when()
                   .post("/products")
                .then()
                   .statusCode(anyOf(is(200), is(201)))   // ACCEPT BOTH
                   .body("title", notNullValue())
                   .extract().response();

        try {
            createdProductId = response.jsonPath().getInt("id");
            System.out.println("Created Product ID = " + createdProductId);
        } catch (Exception e) {
            System.out.println("POST call returned empty body (FakeStore behavior).");
        }
    }
}

package tests;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdateProductTest extends BaseTest {

	@Test(dependsOnMethods = "tests.GetProductTest.getProduct")
	public void updateProduct() {

	    JSONObject body = new JSONObject();
	    body.put("title", "Updated Product Name");

	    given()
	        .contentType(ContentType.JSON)
	        .body(body.toString())
	    .when()
	        .put("/products/" + realProductId)
	    .then()
	        .statusCode(200)
	        .body("title", equalTo("Updated Product Name"));
	}
}
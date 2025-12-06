package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetProductTest extends BaseTest {

	@Test
	public void getProduct() {

	    given()
	    .when()
	        .get("/products/" + realProductId)
	    .then()
	        .statusCode(200)
	        .body("id", equalTo(realProductId));
	}
}
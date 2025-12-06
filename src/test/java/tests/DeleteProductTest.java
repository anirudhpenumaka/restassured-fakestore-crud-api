package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DeleteProductTest extends BaseTest {

	@Test(dependsOnMethods = "tests.UpdateProductTest.updateProduct")
	public void deleteProduct() {

	    given()
	    .when()
	        .delete("/products/" + realProductId)
	    .then()
	        .statusCode(200)
	        .body("id", equalTo(realProductId));
	}
}
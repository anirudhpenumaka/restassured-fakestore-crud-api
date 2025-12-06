package tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public static String baseUrl = "https://fakestoreapi.com";
    public static int realProductId = 1;   // USE REAL PRODUCT
    public static int createdProductId;     // only for POST tests

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = baseUrl;
    }
}
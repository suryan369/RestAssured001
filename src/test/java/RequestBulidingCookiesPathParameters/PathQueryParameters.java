package RequestBulidingCookiesPathParameters;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

public class PathQueryParameters {
 
	//https://api.restful-api.dev/objects?id=3&id=5
	@Test
	void testQueryPara()
	{
		given()
		   .pathParam("obj","objects")
		   .queryParam("id",3)
		   .queryParam("id", 5)
		   
		.when()
		   .get("https://api.restful-api.dev/{obj}")
		   
		.then()
		   .statusCode(200)
		   .log().body();
		   
	}
	
	
	
	
	
}

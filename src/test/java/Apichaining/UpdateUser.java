package Apichaining;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
public class UpdateUser {
    @Test
	void updateuser(ITestContext context)
	{   
		Faker faker =new Faker();
		JSONObject data =new JSONObject();
		data.put("name",faker.name().fullName());
		data.put("gender","FeMale");
		data.put("email",faker.internet().emailAddress());
		data.put("status","active");
		
		String bearerToken ="8c3684d3d1a6a7db81d643553cbc11d4434d151199653ce8b04a1f5400d3dc13";
		int id=(Integer)context.getAttribute("user_id");
		given()
		   .header("Authorization","Bearer " +bearerToken)
		   .contentType("application/json")
		   .pathParam("id",id)
		   .body(data.toString())
		   
		.when()
		   .put("https://gorest.co.in/public/v2/users/{id}")
		 .then()
		   .statusCode(200)
		   .log().all();
		  
	}
	
}

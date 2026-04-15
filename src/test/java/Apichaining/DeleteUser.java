package Apichaining;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;
public class DeleteUser {
     @Test 
	void deleteuser(ITestContext context)
	{
		String bearerToken ="8c3684d3d1a6a7db81d643553cbc11d4434d151199653ce8b04a1f5400d3dc13";
		int id=(Integer)context.getAttribute("user_id");
		given()
		   .header("Authorization","Bearer " +bearerToken)
		   .pathParam("id",id)
		   
		   
		.when()
		   .delete("https://gorest.co.in/public/v2/users/{id}")
		 .then()
		   .statusCode(204)
		   .log().all();
		  
	}
}

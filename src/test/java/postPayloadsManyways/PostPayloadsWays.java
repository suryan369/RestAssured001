package postPayloadsManyways;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

public class PostPayloadsWays {
	  //POST 
	  // @Test(priority=1)
	  /*	void createUser()
	  	{
		   HashMap data= new HashMap();
		   data.put("name", "Apple MacBook Pro 17");
		   String  dataArr []= {"year :2020","price :1850.99","CPU model :Intel Core i10","Hard disk size :2 TB"};
		   data.put("data",dataArr);
	  		given()
	  		
	  		  .contentType("application/json")
	  		  .body(data)
	  		
	  		.when()
	  		  .post("https://api.restful-api.dev/objects")
	  		.then()
	  		  .statusCode(200)
	  		  .log().all();
	  	
	  } */


//POJO Request method  Payload using 

//POST 
@Test(priority=1)
	void createUser()
	{
	   GetSetForpojo datarr =new GetSetForpojo();
	   datarr.setName("Apple MacBook Pro 171");
	   String  data []= {"year :2020","price :1850.99","CPU model :Intel Core i10","Hard disk size :2 TB"};
	   datarr.setData(data);
		given()
		
		  .contentType("application/json")
		  .body(datarr)
		
		.when()
		  .post("https://api.restful-api.dev/objects")
		.then()
		  .statusCode(200)
		  .log().all();
	
}
}
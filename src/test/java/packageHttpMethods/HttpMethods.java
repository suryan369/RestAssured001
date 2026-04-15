package packageHttpMethods;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;
// import static io.restassured.module.mockmvc.RestAssuredMockMvc.*;



public class HttpMethods {
	int id;  //Declaring variable to get a post method body name and id 
	
	
	//GET
   @Test(priority=1)
	void getUsers()
	{
		given()
		
		.when()
		  .get("https://api.restful-api.dev/objects/1")
		
	    .then()
	      .statusCode(200)
	      .body("id",equalTo("1"))
	      .log().all();
	}
   
    //POST 
   @Test(priority=2)
  	void createUser()
  	{
	   HashMap data= new HashMap();
	   data.put("name", "Apple MacBook Pro 16");
	   data.put("data","NotePad7");
	   
	   
  		id=given()
  		
  		  .contentType("application/json")
  		  .body(data)
  		
  		.when()
  		  .post("https://api.restful-api.dev/objects").jsonPath().getInt("id");
  	}
	
   //PUT
   @Test(priority=3)
   void updateUser()
   {
	   HashMap data= new HashMap();
	   data.put("name","Honour");
	   data.put("data","NotePad7777777");
	   
	   
  		given()
  		
  		  .contentType("application/json")
  		  .body(data)
  		
  		.when()
  		  .put("https://api.restful-api.dev/objects"+id)
  		  
        .then()
          .statusCode(200)
	      .log().all();
  	}
	
   //DELETE
   @Test(priority=4)
   void deleteUser()
   {
	   given()
	   
	   .when()
	     .delete("https://api.restful-api.dev/objects"+id)
	   
	   .then()
	     .statusCode(204)
	     .log().all();
	   
   }
	
}

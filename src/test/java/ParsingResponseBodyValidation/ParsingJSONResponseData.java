package ParsingResponseBodyValidation;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;

public class ParsingJSONResponseData {
	
	
   // @Test(priority=1)
	void testJsonResponse()
	{
    	//Approach 1  small field 1 or 2 u can use this approach   normal way
    	/*   given()
    	      .contentType(	
    	    		  "application/json")
    	   .when()
    	      .get("https://api.restful-api.dev/objects")
    	      
    	    .then()
    	      .statusCode(200)
    	      .body("[2].name",equalTo("Apple iPhone 12 Pro Max")); */
    	
    	//Approach 2  get the response in the variable and validated
    	
    	  Response res= given()
    	   .contentType(ContentType.JSON)
    	   .when()
    	   .get("https://api.restful-api.dev/objects");
    	  
    	 Assert.assertEquals( res.getStatusCode(),200);              //Validation 1
    	 String bookname= res.jsonPath().get("[2].name").toString();
    	 Assert.assertEquals(bookname,"Apple iPhone 12 Pro Max" );
	}


    @Test(priority=1)            
	void testJsonResponse2()
	{
    	    Response res= given()
    	                   .contentType(ContentType.JSON)
    	   .when()
    	      .get("https://api.restful-api.dev/objects");
    	  
    	    // JSONObject class predefined to travers the entire json field 
    	    
    	    JSONObject jo =new JSONObject(res.toString());  //converting response to json object type
    	    boolean status =false;
    	    for(int i=0; i<jo.getJSONArray("objects").length();i++)
    	    {
    	        String booktitle=jo.getJSONArray("objects").getJSONObject(i).get("name").toString();
    	        
    	        if (booktitle.equals("Apple"));
    	        {
    	        	status=true;
    	        }
    	    }
    	    Assert.assertEquals(status,true);
    	    
	}
	
	

	
}

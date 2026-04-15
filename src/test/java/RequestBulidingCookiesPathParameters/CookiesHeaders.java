package RequestBulidingCookiesPathParameters;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.google.i18n.phonenumbers.AsYouTypeFormatter;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

public class CookiesHeaders {
   @Test
	void testCookies()
	{
		Response res=given()
		
		.when()
		  .get("https://www.google.com");
		
		//get single cookie
		
	//String cookie_value	=res.getCookie("AEC");
	
	   //get all cookies
	Map<String,String> cookies_values =res.getCookies();
	
	for(String k : cookies_values.keySet())
	{
		String cookie_value	=res.getCookie(k);
		System.out.println(cookie_value);
	}
	
		
		
		
	}
	
	
	
}

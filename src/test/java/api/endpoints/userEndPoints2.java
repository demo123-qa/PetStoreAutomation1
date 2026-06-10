package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payloads.Users;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//UserEndPoints.java
//Created for perform Create, Read, Update, Delete requests to the user API.

public class userEndPoints2 {

	// method created for getting URL's from properties file
	static ResourceBundle getURL()
	{
														//routes.properties file, here no need to write extension .properties
	    ResourceBundle routes= ResourceBundle.getBundle("routes"); // Load properties file
	    return routes;
	}
	
	// Create User
	 public static Response createUser(Users payload)
	{
	    String post_url=getURL().getString("post_url");
	    
	    Response response=given()
	        .contentType(ContentType.JSON)
	        .accept(ContentType.JSON)
	        .body(payload)
	    .when()
	        .post(post_url);
	        
	    return response;
	}
	
	
	 // Read User
	 public static Response readUser(String userName)
	 {
		 String get_url=getURL().getString("get_url");
		 
	     Response response = given()
	             .pathParam("username", userName)
	
	     .when()
	             .get(get_url);
	
	     return response;
	 }
	
	 // Update User
	 public static Response updateUser(String userName, Users payload)
	 {
		 
		 String update_url=getURL().getString("update_url");
	     Response response = given()
	             .contentType(ContentType.JSON)
	             .accept(ContentType.JSON)
	             .pathParam("username", userName)
	             .body(payload)
	
	     .when()
	             .put(update_url);
	
	     return response;
	 }
	
	
	 // Delete User
	 public static Response deleteUser(String userName)
	 {
		 
		 String delete_url=getURL().getString("delete_url");
	     Response response = given()
	             .pathParam("username", userName)
	
	     .when()
	             .delete(delete_url);
	
	     return response;
	 }

}

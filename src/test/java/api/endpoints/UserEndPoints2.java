package api.endpoints;

import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 {

	//method created for getting urls from properties file
	static ResourceBundle getURL()
	{
		ResourceBundle rout = ResourceBundle.getBundle("routes");	// import 'ResourceBundle'(java.util), Load properties file
		return rout;
	}

	
	public static Response CreateUser(User payload)		// import 'user'(api.payload)
	{
		
		String post_user = getURL().getString("post_url");
		
		Response response = given()					//import 'Response'(io.restassured.response)
				.contentType(ContentType.JSON)		//import 'ContentType'(io.restassured.http)
				.accept(ContentType.JSON)
				.body(payload)
				.queryParam("api_key","special-key")
				
		.when()
			.post(post_user);
		
		return response;
		
	}
	
	public static Response ReadeUser(String userName)
	{
		String get_user = getURL().getString("get_url");
		
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username",userName)
				.queryParam("api_key","special-key")
		.when()
			.get(get_user);
		
		return response;
		
	}
	
	public static Response UpdateUser(String userName, User payload)
	{
		String update_url = getURL().getString("update_url");
		
		Response response = given()
				.contentType(ContentType.JSON)		//import 'ContentType'(io.restassured.http)
				.accept(ContentType.JSON)
				.pathParam("username",userName)
				.body(payload)
				.queryParam("api_key","special-key")
				
		.when()
			.put(update_url);
		
		return response;
	}
	
	public static Response DeleteUser(String userName)
	{
		
		String delete_url = getURL().getString("delete_url");
		
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username",userName)
				.queryParam("api_key","special-key")
				
		.when()
			.delete(delete_url);
		
		return response;
	}
	
}



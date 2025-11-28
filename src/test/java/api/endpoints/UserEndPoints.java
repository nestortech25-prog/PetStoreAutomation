package api.endpoints;

import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {

	
	public static Response CreateUser(User payload)		// import 'user'(api.payload)
	{
		
		Response response = given()					//import 'Response'(io.restassured.response)
				.contentType(ContentType.JSON)		//import 'ContentType'(io.restassured.http)
				.accept(ContentType.JSON)
				.body(payload)
				
		.when()
			.post(Routes.post_user);
		
		return response;
		
	}
	
	public static Response ReadeUser(String userName)
	{
		
		Response response = given()
				.pathParam("username",userName)
		.when()
			.get(Routes.get_user);
		
		return response;
		
	}
	
	public static Response UpdateUser(String userName, User payload)
	{
		
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("username",userName)
				
		.when()
			.put(Routes.update_user);
		
		return response;
	}
	
	public static Response DeleteUser(String userName)
	{
		
		Response response = given()
				.pathParam("username",userName)
				
		.when()
			.delete(Routes.delete_user);
		
		return response;
	}
	
}



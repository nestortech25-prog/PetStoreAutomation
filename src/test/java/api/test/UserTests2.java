package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
Right click on api.test --> TestNG --> convert to TestNG. Add this as shown in the 'testng.xml'.
You can disble DDTest.java because of time it takes by using '<!--	-->'
*/

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {
	
	Faker faker;			// import 'Faker'(com.github.javafaker)
	User userpayload;		// import 'user'(api.payload)
	
	public Logger logger;		// import 'Logger'(org.apache.logging.log4j)
	
	@BeforeClass				// import 'BeforeClass'(org.testng.annotations
	public void setupData()
	{
		faker=new Faker();
		userpayload = new User();
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5,10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		
		//Logs
		logger=LogManager.getLogger(this.getClass());
		
	}
	
	
	@Test(priority=1)
	public void testPostUserByName()
	{
		logger.info("************* Creating User **********"); 
		
		Response response = UserEndPoints2.CreateUser(userpayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("************* User is Created ************");
	}
	
	@Test(priority=2)
	public void testGetUserByName()
	{
		logger.info("************* Getting User **********");
		
		Response response = UserEndPoints2.ReadeUser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("************* User info displayed **********");
	}
	
	
	
	@Test(priority=3)
	public void testUpdateUserByName()
	{
		
		
		logger.info("************* Updating User **********");
		//Update data using payload
		
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5,10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
				
		Response response = UserEndPoints2.UpdateUser(this.userpayload.getUsername(), userpayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("************* User Updated **********");

		
		//Check response after update
		Response responseafterupdate = UserEndPoints.ReadeUser(this.userpayload.getUsername());
		responseafterupdate.then().log().all();
		
		Assert.assertEquals(responseafterupdate.getStatusCode(),200);
	}
	
	@Test(priority=4)
	public void testDeleteUserByName()
	{
		
		logger.info("************* Deletingting User **********");
		
		Response response = UserEndPoints2.DeleteUser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("************* User Deleted **********");
	}

}

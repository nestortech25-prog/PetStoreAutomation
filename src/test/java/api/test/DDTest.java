package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTest {
	
	@Test(priority=1, dataProvider="Data", dataProviderClass = DataProviders.class)
	public void testPostuUer(String userID, String username, String fname, String lname, String email, String pwd, String ph)
	{
		User userpayload = new User();
		
		userpayload.setId(Integer.parseInt(userID));
		userpayload.setUsername(username);
		userpayload.setFirstName(fname);
		userpayload.setLastName(lname);
		userpayload.setEmail(email);
		userpayload.setPassword(pwd);
		userpayload.setPhone(ph);
		
		Response response = UserEndPoints.CreateUser(userpayload);
		Assert.assertEquals(response.statusCode(),200);
	}
	
	
	@Test(priority=2, dataProvider = "UserName", dataProviderClass = DataProviders.class)
	public void GetUser(String username)
	{
		Response response = UserEndPoints.ReadeUser(username);
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority=3, dataProvider = "UserName", dataProviderClass = DataProviders.class)
	public void DeleteUser(String username)
	{
		Response response = UserEndPoints.DeleteUser(username);
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}

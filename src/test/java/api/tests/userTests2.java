package api.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;


import api.endpoints.userEndPoints2;
import api.payloads.Users;
import io.restassured.response.Response;

//using properties file

public class userTests2 {
	Faker faker;
	Users userPayload;
	
	public Logger logger;  //created variable for logs
	
	@BeforeClass
	public void setup()
	{
	    faker = new Faker();
	    userPayload = new Users();  //setting the data using pojo 

	    userPayload.setId(faker.idNumber().hashCode());
	    userPayload.setUsername(faker.name().username());
	    userPayload.setFirstName(faker.name().firstName());
	    userPayload.setLastName(faker.name().lastName());
	    userPayload.setEmail(faker.internet().safeEmailAddress());
	    userPayload.setPassword(faker.internet().password(5, 10));
	    userPayload.setPhone(faker.phoneNumber().cellPhone());
	    
	    //logs
	    
	    logger= LogManager.getLogger(this.getClass()); //initiated variable by using logManager 
	    
	}
	
	@Test(priority = 1)
	public void testPostUser()
	{
		logger.info("**********creating user****************");
		
	    Response response = userEndPoints2.createUser(userPayload); //sending the data by using Payload
	    
	    response.then().log().all();
	    
	    Assert.assertEquals(response.getStatusCode(), 200);
	    
	    logger.info("**********user is created****************");
	}
	
	@Test(priority=2)
	public void testGetUserByName()
	{
		logger.info("**********getting user****************"); 
		
	    Response response=userEndPoints2.readUser(this.userPayload.getUsername());
	    response.then().log().all();
	    Assert.assertEquals(response.getStatusCode(),200);
	    
	}

	@Test(priority=3)
	public void testUpdateUserByName()
	{
		logger.info("**********updating user****************");
	    //update data using payload
	    userPayload.setFirstName(faker.name().firstName());
	    userPayload.setLastName(faker.name().lastName());
	    userPayload.setEmail(faker.internet().safeEmailAddress());
	    
	    
	    Response response=userEndPoints2.updateUser(this.userPayload.getUsername(),userPayload);
	    //response.then().log().all(); this is normal log messages
	    
	    //Assert.assertEquals(response.getStatusCode(),(200)); // this is normal assertion 
	    
	   //now combining these two lines as 
	   response.then().log().all().statusCode(200);
	   
	   //Checking data after update
	   Response responseAfterupdate=userEndPoints2.readUser(this.userPayload.getUsername());
	   Assert.assertEquals(responseAfterupdate.getStatusCode(),200);

	}

	@Test(priority=4)
	public void testDeleteUserByName()
	{
		logger.info("**********deleting user****************");
	    Response response=userEndPoints2.deleteUser(this.userPayload.getUsername());
	    Assert.assertEquals(response.getStatusCode(),200);
	    
	    logger.info("**********deleted user****************");
	}

}



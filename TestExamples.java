import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class TestExamples 
{
	Response response;
	
	
	@Test(priority = 1)
	public void Test_01() 
	{
		
		response=get("https://jsonplaceholder.typicode.com/users/8");
		System.out.println(response.getStatusCode());
		System.out.println(response.getTime());
		System.out.println(response.contentType());
		System.out.println(response.getBody().asString());
		
		Assert.assertEquals(response.getStatusCode(), 200);	
		String username = response.jsonPath().getString("username");
		Assert.assertEquals(username, "Maxime_Nienow");
	}
	
	@Test(priority = 2)
	public void Test_02() 
	{
		  given()
         .baseUri("https://reqres.in")
         .header("x-api-key", "pub_fd07c7cce0ae4c4cab58ddc672ef407b793dc9e66dfadfcba5381700e5e60deb")
         .when()
         .get("/api/users/2")
         .then()
         .statusCode(200);
		 
	}

}

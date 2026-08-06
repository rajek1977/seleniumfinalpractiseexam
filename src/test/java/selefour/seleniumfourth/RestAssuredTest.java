package selefour.seleniumfourth;
import org.bouncycastle.util.*;

//import org.json.JSONObject;
//import org.junit.Test;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import junit.framework.TestCase;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class RestAssuredTest extends TestCase {
	
//	@Test
	public void testGet() {
		
//		RestAssured
//		    .get("https://www.rediff.com/")
//		    .then()
//		    .assertThat()
//		    .statusCode(200);
		     
		
		Response res=RestAssured
				.given()
				.header("x-api-key", "pro_acab71473497eb860d5cbd593ae82b4e061781aa1a314a01449e0db4ee8f5c72")
				.when()
			    .get("https://reqres.in/api/users?page=2");
		
		System.out.println("Response Full is " + res.asPrettyString());
		System.out.println("Response Body is " + res.getBody().asPrettyString());
		System.out.println("Response code is " + res.getStatusCode());
		System.out.println("Response Header is " + res.getHeaders());
		System.out.println("Response Status Line is " + res.getStatusLine());
		
		
		Response res2=RestAssured
				.given()
				.header("x-api-key", "pro_acab71473497eb860d5cbd593ae82b4e061781aa1a314a01449e0db4ee8f5c72")
				.when()
			    .get("https://reqres.in/api/products");
		
		System.out.println("Response Full is " + res2.asPrettyString());
		System.out.println("Response Body is " + res2.getBody().asPrettyString());
		System.out.println("Response code is " + res2.getStatusCode());
		System.out.println("Response Header is " + res2.getHeaders());
		System.out.println("Response Status Line is " + res2.getStatusLine());
	}
//	@Test
	public void testAssert()
	{
		
//		Response res3=RestAssured
//				given()
//				.header("x-api-key", "pro_acab71473497eb860d5cbd593ae82b4e061781aa1a314a01449e0db4ee8f5c72")
//				.when()
		get("https://reqres.in/api/products")
			    .then()
			    .assertThat()
			    .body("data.name[5]", equalTo("blue turquoise"));
	}
	
//    .get("https://www.rediff.com/")
//    .then()
//    .assertThat()
//    .statusCode(200);
	
//	@Test
	public void testOne()
	{
		RestAssured
		   .get("http://www.rediff.com")
		   .then()
		   .statusCode(200);
		
		Response res2=RestAssured
				   .get("http://www.rediff.com");
		
		System.out.println("Response code is " + res2.getStatusCode());
		
		System.out.println(" Response is " + res2.asPrettyString());
	}
	
//	@Test
	public void testPostTwo()
	{
		Map<String,String> map= new HashMap<String,String>();
		map.put("name","Rajesh");
		map.put("job","QA Lead");
		JSONObject json= new JSONObject(map);
		
		given()
		   .header("Content-Type", "application/json")
		   .header("x-api-key","pub_00060d8964cf7f33f1fed9873bbc00f8be09bbe6aa3e7d810558ae9c1db0dba9")
		   .body(json.toJSONString()).when().
	    post("https://reqres.in/api/users").then().
	        statusCode(201);
		   
		
	}
	
//	@Test
	public void testPostThree()
	{
		
		Map<String,String> map2=new HashMap<String,String>();
		map2.put("name","Ram");
		map2.put("job", "Developer");
		
		JSONObject json2=new JSONObject(map2);
		
		given()
		   .header("Content-Type", "application/json")
		   .header("x-api-key","pub_00060d8964cf7f33f1fed9873bbc00f8be09bbe6aa3e7d810558ae9c1db0dba9")
		   .body(json2.toJSONString())
		.when()
		.post("https://reqres.in/api/users").then()
		.statusCode(201).and()
		.log().all();
		 
		
		Map<String,String> map= new HashMap<String,String>();
		map.put("name","Rajesh");
		map.put("job","QA Lead");
		JSONObject json= new JSONObject(map);
		
		given()
		   .header("Content-Type", "application/json")
		   .header("x-api-key","pub_00060d8964cf7f33f1fed9873bbc00f8be09bbe6aa3e7d810558ae9c1db0dba9")
		   .body(json.toJSONString()).when().
	    post("https://reqres.in/api/users").then().
	        statusCode(201).log().all();		   
		
	}
	
	@Test
	public void testJsonFourth()
	{
	given()
			   .header("Content-Type", "application/json")
			   .header("x-api-key","pub_00060d8964cf7f33f1fed9873bbc00f8be09bbe6aa3e7d810558ae9c1db0dba9").
			   when().
			   get("https://reqres.in/api/users").
			   then().
			   assertThat().
			   body("data.email[4]",equalTo("charles.morris@reqres.in"));
//	System.out.println("response is fourth " + res4.asPrettyString());
	}
//    .then()
//    .assertThat()
//    .body("data.name[5]", equalTo("charles.morris@reqres.in"));
	
	
//	get()
	
	@Test
	public void testJsonFifth()
	{
		given()
		.header("Content-Type", "application/json")
		.header("x-api-key","reqres_fed734793d8c45f5b73a46c2012e6ef2")
		.when().
		get("https://reqres.in/api/users")
		.then().assertThat().
		body("data.first_name[1]",equalTo("Janet"));
		System.out.println("Janet name found in response");
	
	}
	
	@Test
	public void testGet2()
	{
		//Response res=RestAssured.
				given()
				.header("Content-Type","application/json")
				.header("x-api-key","reqres_fed734793d8c45f5b73a46c2012e6ef2").
				when()
				.get("https://reqres.in/api/users")
				.then().extract();
				//.assertThat().body("data.email[1]", equalTo("janet.weaver@reqres.in"));
				//.statusCode(200);
		System.out.println("Email found was : janet.weaver@reqres.in " );
	}
	
	@Test
	public void testJSONObject2()
	{
		
		HashMap<String,String> hm=new HashMap<String,String>();
		
		hm.put("name","Rajesh");
		hm.put("job", "QA_Lead");
		
		JSONObject json3=new JSONObject(hm);
		given()
		   .header("Content-Type", "application/json")
		   .header("x-api-key","reqres_fed734793d8c45f5b73a46c2012e6ef2")
		   .body(json3.toJSONString()).
		when()
		   .post("https://reqres.in/api/users").
		then().statusCode(201).and().log().all();
		
	}

}

package com.RestAssured;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import org.json.JSONObject;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;

public class BDDRestAssuredTest {
	@BeforeClass
	public void setUp() {
		//Set Base URL
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}
	
	@Test
	public void testPostRequestBDD() {
		System.out.println("===BDD Approach===");
		
		//1. Create JSON Object
		JSONObject requestBody = new JSONObject();
		requestBody.put("title", "Test Post");
		requestBody.put("body", "This is my post");
		requestBody.put("userId" , 1);
		
		System.out.println("Request Body: " + requestBody.toString());
		
		//BDD Style Test - Given , When , Then
		given().log().all() //Log Request Details
		.header("Content-Type", "application/json")
		.body(requestBody.toString())
		.when()
		.post("/posts")
		.then()
		.log().all() //Log response details
		.statusCode(201) //Validate status code
		.statusLine(containsString("201")) //Validate status line
		.contentType("application/json") //Validate content type
		.body("title", equalTo("Test Post")) //Validate title
		.body("body" , equalTo("This is my post")) //Validate body
		.body("userId" , equalTo(1)) //Validate UserID
		.body("id", notNullValue()) //Validate id is not null
		.time(lessThan(6000L)); //Validate response time
		
		System.out.println("===BDD Approach Completed===");
	}
}
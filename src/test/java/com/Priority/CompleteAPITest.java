package com.Priority;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CompleteAPITest {
	
	@BeforeClass
	public void setUp() {
		//Set Base URL
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}

	
	@Test(priority = 1)
	public void testTraditionalApproach() {
		System.out.println("================TRAIDITIONAL Approach=====================");
		
		//1. Create JSON Object
		JSONObject requestBody = new JSONObject();
		requestBody.put("title", "Traditional Post");
		requestBody.put("body", "Testing traditional approach");
		requestBody.put("userId" , 1);
		
		
		//send request
		RequestSpecification request = given();
		request.header("Content-Type", "application/json");
		request.body(requestBody.toString());
		Response response = request.post("/posts");
		
		//print all details
		printResponseDetails(response, "Traditional");
		
		
	}
	
	@Test(priority = 2)
	public void testBDDApproach() {
		System.out.println("==============BDD Approach===============");
		
				//1. Create JSON Object
				JSONObject requestBody = new JSONObject();
				requestBody.put("title", "BDD Post");
				requestBody.put("body", "Testing BDD approach");
				requestBody.put("userId" , 1);
				
				//BDD Style
				given()
					.header("Content-Type", "application/json")
					.body(requestBody.toString())
				.when()
					.post("/posts")
				.then()
					.statusCode(201)
					.statusLine(containsString("201"))
					.contentType("application/json")
					.body("title", equalTo("BDD Post"))
					.body("userId", equalTo(1))
					.time(lessThan(6000L))
					.log().all();
				
	}
	
	@Test(priority=3)
	public void testBDDApproachWithExtraction() {
		System.out.println("===========BDD Approach with Extraction=============");
		
		//1. Create JSON Object
		JSONObject requestBody = new JSONObject();
		requestBody.put("title", "BDD Post");
		requestBody.put("body", "Testing BDD approach");
		requestBody.put("userId" , 1);
		
		//BDD with extraction
		Response response = given()
		.header("Content-Type", "application/json")
		.body(requestBody.toString())
	.when()
		.post("/posts")
	.then()
		.statusCode(201).extract().response();
		
		//print response details
		printResponseDetails(response, "BDD Extraction");
	}
	
	//Helper method to print
	private void printResponseDetails(Response response, String approach) {
		System.out.println("\n-----" + approach + " Approach Response Details------");
		
		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println("Status Line: " + response.getStatusLine());
		System.out.println("Content Type: " + response.getContentType());
		System.out.println("Response Time: " + response.getTime());
		System.out.println("Response Body: " + response.getBody().asString());
		System.out.println("Complete Response: " + response.asString());
		
		
	}
	
	
	
	
	}
	


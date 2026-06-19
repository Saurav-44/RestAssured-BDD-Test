package com.RestAssured;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetRequest {

	public static void main(String[] args) {

		Response response = RestAssured.get("https://dummy.restapiexample.com/api/v1/employees");

		// Status code
		System.out.println("Status Code: " + response.asPrettyString());

		// complete response
		System.out.println("Complete Response: ");
		System.out.println(response.asPrettyString());

		// Response Body
		System.out.println("Response Body: ");
		System.out.println(response.getBody());

		// Status line
		System.out.println("Status Line: " + response.getStatusLine());
		
		

	}

}

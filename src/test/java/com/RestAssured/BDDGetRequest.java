package com.RestAssured;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class BDDGetRequest {

	public static void main(String[] args) {
		
		Response response = 
				given()
				.when()
					.get("https://dummy.restapiexample.com/api/v1/employees")
				.then()
					.extract()
					.response();
				
				//Status code
				System.out.println("Status Code: " + response.asPrettyString());
				
				
				//complete response
				System.out.println("Complete Response: ");
				System.out.println(response.asPrettyString());
				
				//Response Body
				System.out.println("Response Body: ");
				System.out.println(response.getBody());
				
				//Status line
				System.out.println("Status Line: " + response.getStatusLine());
				
				//Content type
				System.out.println("Content Type: " + response.getContentType());
				
				//Response time
				System.out.println("Response Time: " + response.getTime() + " ms");


	}

}

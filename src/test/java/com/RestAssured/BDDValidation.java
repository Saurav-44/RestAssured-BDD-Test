package com.RestAssured;

import static io.restassured.RestAssured.given;

public class BDDValidation {

	public static void main(String[] args) {
		
		given()
			.when().get("https://api.restful-api.dev/objects")
			.then().statusCode(200).statusLine("HTTP/1.1 200 OK");

	}

}

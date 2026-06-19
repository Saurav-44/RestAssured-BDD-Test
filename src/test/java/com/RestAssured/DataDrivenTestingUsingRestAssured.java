package com.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DataDrivenTestingUsingRestAssured {

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @DataProvider(name = "postIds")
    public Object[][] getPostIds() {

        return new Object[][] {
                {1, 1},
                {2, 1},
                {3, 1},
                {4, 1},
                {5, 1}
        };
    }

    @Test(dataProvider = "postIds")
    public void testMultiplePostsTraditional(int postId, int expectedUserId) {

        System.out.println("\n========== TESTING POST ID : " + postId + " ==========");

        Response response = given()
                .header("Accept", "application/json")
                .pathParam("id", postId)

        .when()
                .get("/posts/{id}");

        System.out.println("Status Code : " + response.getStatusCode());
        System.out.println("Status Line : " + response.getStatusLine());
        System.out.println("Response Time : " + response.getTime() + " ms");
        System.out.println("Response Body : " + response.getBody().asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(
                response.jsonPath().getInt("id"),
                postId);

        Assert.assertEquals(
                response.jsonPath().getInt("userId"),
                expectedUserId);

        Assert.assertNotNull(
                response.jsonPath().getString("title"));
    }

    @Test(dataProvider = "postIds")
    public void testMultiplePostsBDD(int postId, int expectedUserId) {

        System.out.println("\n========== BDD TESTING POST ID : " + postId + " ==========");

        given()

                .pathParam("id", postId)
                .header("Accept", "application/json")

        .when()

                .get("/posts/{id}")

        .then()

                .statusCode(200)
                .body("id", equalTo(postId))
                .body("userId", equalTo(expectedUserId))
                .body("title", notNullValue())
                .time(lessThan(5000L))
                .log().ifValidationFails();
    }
}
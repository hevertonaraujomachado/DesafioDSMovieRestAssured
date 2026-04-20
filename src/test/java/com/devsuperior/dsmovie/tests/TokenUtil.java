package com.devsuperior.dsmovie.tests;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import org.json.JSONException;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class TokenUtil {

	public static String obtainAccessToken(String username, String password) {

		Response response = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("username", username)
				.formParam("password", password)
				.when()
				.post("/login");

		response.then().log().all(); // DEBUG

		return response.jsonPath().getString("access_token");
	}
}
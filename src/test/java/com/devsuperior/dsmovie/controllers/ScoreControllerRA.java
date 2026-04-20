package com.devsuperior.dsmovie.controllers;

import com.devsuperior.dsmovie.tests.TokenUtil;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ScoreControllerRA {

	@LocalServerPort
	private int port;




	@BeforeEach
	public void setup() throws JSONException {
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;
		RestAssured.basePath = "/dsmovie";






	}

	@Test
	public void saveScoreShouldReturnNotFoundWhenMovieIdDoesNotExist() throws Exception {


		String body = """
    {
        "movieId": 9999,
        "email": "user@test.com",
        "score": 4.0
    }
    """;

		given()
				.auth().basic("admin@gmail.com", "123456")
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.put("/scores")
				.then()
				.statusCode(404);
	}

	@Test
	public void saveScoreShouldReturnUnprocessableEntityWhenMissingMovieId() throws Exception {

		String body = """
        {
            "email": "user@test.com",
            "score": 4.0
        }
        """;

		given()
				.auth().basic("admin@gmail.com", "123456")
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.put("/scores")
				.then()
				.statusCode(422);
	}

	@Test
	public void saveScoreShouldReturnUnprocessableEntityWhenScoreIsLessThanZero() throws Exception {

		String body = """
        {
            "movieId": 1,
            "email": "user@test.com",
            "score": -1.0
        }
        """;

		given()
				.auth().basic("admin@gmail.com", "123456")
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.put("/scores")
				.then()
				.statusCode(422);
	}
}
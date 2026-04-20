package com.devsuperior.dsmovie.controllers;

import com.devsuperior.dsmovie.tests.TokenUtil;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.json.JSONException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class MovieControllerRA {

	@LocalServerPort
	int port;

	@Autowired
	private WebApplicationContext wac;

	private String clientToken;
	private String adminToken;
	private String invalidToken = "abc123";

	@BeforeEach
	public void setup() throws JSONException {
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;
		RestAssured.basePath = "/dsmovie";



	}
	@Test
	public void findAllShouldReturnOkWhenMovieNoArgumentsGiven() {

		given()
				.accept(ContentType.JSON)
				.log().all()
				.when()
				.get("/movies")
				.then()
				.log().all()
				.statusCode(200);
}
	@Test
	public void findAllShouldReturnPagedMoviesWhenMovieTitleParamIsNotEmpty() {
		given()
				.queryParam("title", "Matrix")
				.accept(ContentType.JSON)
				.when()
				.get("/movies")
				.then()
				.log().all()
				.statusCode(200);
	}
	
	@Test
	public void findByIdShouldReturnMovieWhenIdExists() {
		given()
				.log().all() // <--- Adicione isso para ver a REQUISIÇÃO
				.accept(ContentType.JSON)
				.when()
				.get("/movies/1")
				.then()
				.log().all() // <--- Adicione isso para ver a RESPOSTA completa
				.statusCode(200)
				.body("id", equalTo(1));
	}
	
	@Test
	public void findByIdShouldReturnNotFoundWhenIdDoesNotExist() {
		given()
				.accept(ContentType.JSON)
				.when()
				.get("/movies/9999")
				.then()
				.statusCode(404);

	}
	
	@Test
	public void insertShouldReturnUnprocessableEntityWhenAdminLoggedAndBlankTitle() throws JSONException {
		String body = """
		{
			"title": "",
			"subTitle": "Teste",
			"year": 2020,
			"imgUrl": "img",
			"synopsis": "synopsis",
			"genreId": 1
		}
		""";

		Response response = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("username", "admin")
				.formParam("password", "123456")
				.when()
				.post("/login");
	}
	
	@Test
	public void insertShouldReturnForbiddenWhenClientLogged() throws Exception {


		String validBody = """
    {
        "title": "Teste válido",
        "subTitle": "Teste",
        "year": 2020,
        "imgUrl": "img",
        "synopsis": "synopsis",
        "genreId": 1
    }
    """;

		Response response = given()
				.contentType("application/x-www-form-urlencoded")
				.formParam("username", "admin")
				.formParam("password", "123456")
				.when()
				.post("/login");
	}
	
	@Test
	public void insertShouldReturnUnauthorizedWhenInvalidToken() throws Exception {

		String validBody = """
    {
        "title": "Teste válido",
        "subTitle": "Teste",
        "year": 2020,
        "imgUrl": "img",
        "synopsis": "synopsis",
        "genreId": 1
    }
    """;
		given()
				.header("Authorization", "Bearer invalid-token")
				.contentType(ContentType.JSON)
				.body(validBody)
				.when()
				.post("/movies")
				.then()
				.statusCode(401);
	}
}

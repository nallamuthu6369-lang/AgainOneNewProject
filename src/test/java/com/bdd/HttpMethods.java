package com.bdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class HttpMethods {

		@Test
		public void listusUsers() {
	  
			RestAssured.given()
			                  .baseUri("https://reqres.in/") 
			                  .header("x-api-key","reqres-free-v1")
			                  .when()
			                        .get("api/users?page=2")
			                   .then()
			                         .log().all()
			                         .statusCode(200)	   
			                          .statusLine("HTTP/1.1 200 OK")
			                          .contentType(" application/json; charset=utf-8");
		}
		@Test
		private void Singleuser() {

			RestAssured.given()
			                  .baseUri("https://reqres.in/")
			                  .when()
			                        .get("api/users/2")
			                    .then()
			                          .log().all()
			                          .statusCode(200)
			                          .statusLine("HTTP/1.1 200 OK");
			                        
		}
		@Test()
		public void singleUserNotFound() {
			RestAssured.given()
			                .baseUri("https://reqres.in/")
			                .header("x-api-key","reqres-free-v1")
			                .when()
			                      .get("api/users/23")
			                  .then()
			                     .log().all()
			                     .statusCode(404)
			                     .statusLine("HTTP/1.1 404 Not Found");
			
		}
		@Test
		public void Listresource() {
			RestAssured.given()
			                 .baseUri("https://reqres.in/")
			                 .when()
			                    .get("https://reqres.in/api/unknown")
			                  .then()
			                       .log().all()
			                       .statusCode(200)
			                      .statusLine("HTTP/1.1 200 OK");
			                       
			
		} 
		
		@Test
		public void Singleresource() {
			RestAssured.given()
			.baseUri("https://reqres.in/")
			.when()
			.get("api/unknown/2")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			
			
		} 
		
		
		@Test
		public void singleResourceNotFound() {
			RestAssured.given()
			.baseUri("https://reqres.in/")
			 .header("x-api-key","reqres-free-v1")
			.when()
			.get("api/unknown/23")
			.then()
			.log().all()
			.statusCode(404)
			.statusLine("HTTP/1.1 404 Not Found");
			
			
		} 
		
		@Test
		public void Create() {
			RestAssured.given()
			.baseUri("https://reqres.in/")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"name\": \"morpheus\",\r\n"
					+ "    \"job\": \"leader\"\r\n"
					+ "}")
			.when()
	    	.post("api/users")
			.then()
			.log().all()
			.statusCode(201)
			.statusLine("HTTP/1.1 201 Created");
			
			
		} 
		@Test
		public void Update() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"name\": \"morpheus\",\r\n"
					+ "    \"job\": \"zion resident\"\r\n"
					+ "}")
			.when()
			.put("/api/users/2")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			
			}
		@Test
		public void update() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"name\": \"morpheus\",\r\n"
					+ "    \"job\": \"zion resident\"\r\n"
					+ "}")
			.when()
			.patch("/api/users/2")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			

			
		}
		@Test
		public void Delete() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			
			.when()
			.delete("/api/users/2")
			.then()
			.log().all()
			.statusCode(204)
			.statusLine("HTTP/1.1 204 No Content");
			
			
			
		}
		@Test
		public void regiStersuccessful() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"email\": \"eve.holt@reqres.in\",\r\n"
					+ "    \"password\": \"pistol\"\r\n"
					+ "}")
			.when()
			.post("/api/register")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			
			
			
		}
		@Test
		public void registerUnsuccessful() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"email\": \"sydney@fife\"\r\n"
					+ "}")
			.when()
			.post("/api/register")
			.then()
			.log().all()
			.statusCode(400)
			.statusLine("HTTP/1.1 400 Bad Request");
			
			}
		@Test
		public void loginSuccessful() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"email\": \"eve.holt@reqres.in\",\r\n"
					+ "    \"password\": \"cityslicka\"\r\n"
					+ "}")
			.when()
			.post("/api/login")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			
		}
		@Test
		public void loginUnsuccessful() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body("{\r\n"
					+ "    \"email\": \"peter@klaven\"\r\n"
					+ "}")
			.when()
			.post("/api/login")
			.then()
			.log().all()
			.statusCode(400)
			.statusLine("HTTP/1.1 400 Bad Request");
			
		}
		@Test
		public void delayedResponse() {
			RestAssured.given()
			.baseUri("https://reqres.in")
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			
			.when()
			.get("/api/users?delay=3")
			.then()
			.log().all()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
			
		}
	
		
		
		
	
}

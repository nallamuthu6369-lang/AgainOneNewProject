package com.bdd;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.pojo.PojoClass;

import netscape.javascript.JSObject;

public class CrudOperation {
	
	String baseUri ="https://reqres.in";
	
	//validactions
	@Test
	public void listusUsers() {

		given()
		  .baseUri("https://reqres.in")
		  .header("x-api-key","reqres-free-v1")
		  .when()
		  .get("/api/users?page=2")
		  .then()
		  .log().all()
		  .statusCode(200)
		  .statusLine("HTTP/1.1 200 OK")
		  .assertThat()
		  .body("page",equalTo(2) ).and()
		  .body("data[0].first_name",equalTo("Michael") ).and()
		  .body("data[1].avatar", equalTo( "https://reqres.in/img/faces/8-image.jpg")).and()
		  .body( "support.url",equalTo("https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral") ).and()
		  .body( "_meta.powered_by",equalTo( "🚀 ReqRes - Deploy backends in 30 seconds") ).and()
		  .body("data.find{it.id==11}.last_name",equalTo("Edwards") );
		  
		 }
	@Test
	public void post() {

	Map<Object,Object > map = new TreeMap<>();
	map.put("name", "karthick");
	map.put("role", "sariyana tester");
	map.put("salary", "148009554123");
	map.put("phonenumber", "6476793784");
	map.put("email", "karthick@gmail.com");
	map.put("location", "madhavaram");
	
	
     
       JSONObject jsonobject = new JSONObject(); 
       
          jsonobject.put("nmae","muthu");
          jsonobject.put("role", "QA -Automation");
          jsonobject.put("salry", "15000");
          jsonobject.put("email","muthu@gmail.com");
          jsonobject.put("location", "avadi");
       //  File jsonFile = new File("Json.json"); 
         File datafile = new File("E:\\muthu\\AgainOneMoreProject\\name.json");
         PojoClass pajoClass = new PojoClass();
         pajoClass.setName("muthu");
         pajoClass.setSalary("15000");
         pajoClass.setEmail("muthu@gmail.com");
         
          given()
     	 .baseUri(baseUri)
     		.header("x-api-key","reqres-free-v1")
     		.contentType("application/json")
    //		.body(jsonobject.toString())
     		.body(datafile)
     		.when()
      	.post("/api/users")
     		.then()
     		.log().all()
     		.statusCode(201)
     		.statusLine("HTTP/1.1 201 Created");
     	    
         
         
          
          
	
	
	}

}

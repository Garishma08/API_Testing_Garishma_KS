package dummy_restAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateEmp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		
		.contentType(ContentType.JSON)
		.body("{\"name\":\"SHA\","
				+ "\"salary\":\"90000\","
				+ "\"age\":\"27\"}")
		
		//HTTP Method
		
		.when()
		 .put("https://dummy.restapiexample.com/api/v1/update/13")
		 
		 .then()
		 .log().all();

	}

}

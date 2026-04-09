package dummy_restAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateARecord {

	public static void main(String[] args) {
		//Pre-Condition
				RestAssured.given()
				
					.contentType(ContentType.JSON)
					.body("{\"name\":\"Tom\","
							+ "\"salary\":\"40000\","
							+ "\"age\":\"22\"}")
					
					//HTTP Method
					
					.when()
					 .post("https://dummy.restapiexample.com/api/v1/create")
					 
					 .then()
					 .log().all();

	}

}

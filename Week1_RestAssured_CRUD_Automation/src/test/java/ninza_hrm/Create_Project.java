package ninza_hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Create_Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          //Pre-Condition
		RestAssured.given()
		
			.contentType(ContentType.JSON)
			.body("{\r\n"
					+ "  \"createdBy\": \"Garishma123\",\r\n"
					+ "  \"projectName\": \"Api_13\",\r\n"
					+ "  \"status\": \"Created\",\r\n"
					+ "  \"teamSize\": 0\r\n"
					+ "}")
			
			//HTTP Method
			
			.when()
			 .post("http://49.249.28.218:8091/addProject")
			 
			 .then()
			 .statusCode(201).log().all();
	}

}

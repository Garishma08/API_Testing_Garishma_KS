package ninza_hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateProject {

	public static void main(String[] args) {

		RestAssured
		.given()
		
		
		
		.contentType(ContentType.JSON)
		
		.body("{\n"
				+ "\"createdBy\":\"Shamee\",\n"
				+ "\"projectName\":\"API_Project\",\n"
				+ "\"status\":\"Created\"\n"
				+ "}")
		
		.when()
		.put("http://49.249.28.218:8091/project/NH_PROJ_2968")
		
		.then()
		.log().all();

	}
}
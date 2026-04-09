package responseValidation;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.lessThan;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateProject {
@Test
	
	public void createproject() {
		
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"Tom\",\r\n"
				+ "  \"projectName\": \"Testing\",\r\n"
				+ "  \"status\": \"Completed\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		.then()
		.log().all()
		.assertThat()
			.statusCode(201)
			.header("Content-Type", equalTo("application/json"))
			.body("projectName", containsString("Testing"))
			
			.time(lessThan(5000L));
			
			
	}
}

package ninza_hrm;

import io.restassured.RestAssured;


public class GetAllProjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.given()
		
		
		
		//HTTP Method
		
		.when()
		 .get("http://49.249.28.218:8091/projects")
		 
		 .then()
		 .log().all();

	}

}

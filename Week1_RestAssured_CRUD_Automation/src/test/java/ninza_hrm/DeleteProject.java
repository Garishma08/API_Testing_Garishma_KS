package ninza_hrm;

import io.restassured.RestAssured;

public class DeleteProject {

	public static void main(String[] args) {
		
			RestAssured.given()
		
		
		
		//HTTP Method
		
		.when()
		 .delete("http://49.249.28.218:8091/project/NH_PROJ_2364")
		 
		 .then()
		 .statusCode(204).log().all();

		// TODO Auto-generated method stub

	}

}

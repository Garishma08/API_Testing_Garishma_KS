package dummy_restAPI;

import io.restassured.RestAssured;

public class GetAllRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		RestAssured.given()
		
		
		
		//HTTP Method
		
		.when()
		 .get("https://dummy.restapiexample.com/api/v1/employees")
		 
		 .then()
		 .log().all();

	}

}

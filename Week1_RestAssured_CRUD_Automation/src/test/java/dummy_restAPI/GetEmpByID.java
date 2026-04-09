package dummy_restAPI;

import io.restassured.RestAssured;

public class GetEmpByID {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
RestAssured.given()
		
		
		
		//HTTP Method
		
		.when()
		 .get("https://dummy.restapiexample.com/api/v1/employee/13")
		 
		 .then()
		 .log().all();
	}

}

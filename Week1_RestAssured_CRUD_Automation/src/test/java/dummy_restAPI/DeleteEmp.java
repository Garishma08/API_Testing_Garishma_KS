package dummy_restAPI;

import io.restassured.RestAssured;

public class DeleteEmp {

	public static void main(String[] args) {
		
		RestAssured.given()
		
		
		
		//HTTP Method
		
		.when()
		 .delete("https://dummy.restapiexample.com/api/v1/delete/13")
		 
		 .then()
		 .log().all();

	}

}

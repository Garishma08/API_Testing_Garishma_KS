package crud_Petstore;

import io.restassured.RestAssured;

public class GetAllDetailsOfPet {

	public static void main(String[] args) {
		
		
		//Pre-Conditions
		 
		        
		        RestAssured.given()
		        .when()
		            .get("https://petstore.swagger.io/v2/pet/findByStatus?status=pending")
		        .then()
		            .statusCode(200).log().all();
		

	}

}

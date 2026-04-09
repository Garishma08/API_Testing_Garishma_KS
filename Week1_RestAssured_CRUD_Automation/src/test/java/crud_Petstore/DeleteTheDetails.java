package crud_Petstore;

import io.restassured.RestAssured;

public class DeleteTheDetails {
	public static void main(String[] args) {
		
		//Pre-Condition
		
		RestAssured.given()
		
		
		//HTTP Method
		.when()
			.delete("https://petstore.swagger.io/v2/pet/9223372036854775807")
			
		//Response
			
			.then()
            .log().all();
		
		
		
	}

}

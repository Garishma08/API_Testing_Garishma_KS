package requestBody;



import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojoClasses.createProject1;

//import Ninza_hrm.Create_Project;

public class RequestBody_FromPOJO {
	
@Test
	
	public void createProject() {
	
	createProject1 obj = new createProject1();
	
	obj.setCreatedBy("Gam");
	obj.setProjectName("Gam_01");
	obj.setStatus("Completed");
	obj.setTeamSize(0);
	
		
		
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(obj)
		
		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		.then()
		.log().all();
		
	}

}

package requestBody;

public class Payload {
	
	public static String CreateProject() {
		
		return "{\r\n"
				+ "  \"createdBy\": \"Tom\",\r\n"
				+ "  \"projectName\": \"Testing\",\r\n"
				+ "  \"status\": \"Created\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
	}

}

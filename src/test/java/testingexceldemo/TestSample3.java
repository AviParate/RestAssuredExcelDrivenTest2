package testingexceldemo;

import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;

import org.testng.annotations.Test;

public class TestSample3 {

	@Test
	public void addBook() throws IOException
	{
		Datadriven3 d3=new Datadriven3();
		ArrayList data3=d3.getData("RestAddbook","RestAssured");
		
			
		HashMap<String, Object>  map = new HashMap<>();
		map.put("name", data3.get(1));
		map.put("isbn", data3.get(2));
		map.put("aisle", data3.get(3));
		map.put("author", data3.get(4));
		
		RestAssured.baseURI="http://216.10.245.166";
		Response resp=given().
				header("Content-Type","application/json").
		body(map).
		when().
		post("/Library/Addbook.php").
		then().assertThat().statusCode(200).
		extract().response();
		 JsonPath js= Reusemethod.rawToJson(resp);
		   String id=js.get("ID");
		   System.out.println(id);
	}
	
	public static String GenerateStringFromResource(String path) throws IOException {

	    return new String(Files.readAllBytes(Paths.get(path)));

	}
}


package com.hm.CapstoneAirPortGapAPI;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

import org.apache.http.HttpStatus;
import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.hm.DataProvider.Dataprovider;
import com.hm.Utils.FileConstraints;
import com.hm.Utils.LoadProperties;
import com.hm.base.BaseTest;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;


public class AirportGapAPI extends BaseTest {
	
	Properties  properties=LoadProperties.loadProperties();
	JSONObject jsonObject = new JSONObject();
	
	String Token = properties.getProperty("Token");
	String favorites = properties.getProperty("favorites");
	String airports = properties.getProperty("airports");
	
	String TokenBarier;
	String R_id;
	
	RequestSpecification reqSqec;
	ResponseSpecification resSpec;
	

	@BeforeClass
	public void requestspec()
	{
		RestAssured.useRelaxedHTTPSValidation();
		baseURI=properties.getProperty("baseURI");
		reqSqec =new RequestSpecBuilder()
		.addHeader("Connection", "keep-alive")
		.addHeader("Content-Type", "application/json; charset=utf-8")
		.build();
		
		resSpec = RestAssured.expect();
		resSpec.contentType(ContentType.JSON);
		resSpec.statusCode(200);
		resSpec.statusLine("HTTP/1.1 200 OK");
	}

	
	
	@Test(priority = 1)
	public void getAllAirports() {
		String schema=null;
		try {
			schema = Files.readString(Paths.get(FileConstraints.FILE_PATH_SCHEMA));
		} catch (IOException e) {
			e.printStackTrace();
		}

		given().spec(reqSqec)
		
		.when().get(airports)
		.then().log().all()
		.assertThat()
		.body(JsonSchemaValidator.matchesJsonSchema(schema))
		.spec(resSpec).extract().response();
	}
	

	@DataProvider(name = "ID")
	public Object[][]  ID(){
		Object [][] data= Dataprovider.getData();
		return data;
	}
	@Test(priority = 2 ,dataProvider = "ID")
	public void getAirportsByID(String ID) {
		
		given().spec(reqSqec)
		.when().get( airports + ID)
		.then().log().all()
		.assertThat().spec(resSpec).extract().response();
	}
	
	
	@DataProvider(name = "PostDistance")
	public Object[][]  PostDistance(){
		Object [][] data= Dataprovider.PostDistance();
		return data;
	}
	
	@Test(priority = 3,dataProvider = "PostDistance")
	public void AirportsDistance(String Source, String Destination) {
		
		String distance = properties.getProperty("distance");
		jsonObject.put("from", Source);
		jsonObject.put("to", Destination);

		given().spec(reqSqec).body(jsonObject.toString())
		.when().post(airports + distance)
		.then().log().all().assertThat().spec(resSpec).extract().response();
	}
	
	
	@Test(priority = 4)
	public void PostTokens() {
		
		String email1=properties.getProperty("email");
		String password1=properties.getProperty("password");
		String tokens=properties.getProperty("tokens");
		
		jsonObject.put("email", email1);
		jsonObject.put("password",  password1);

		given().spec(reqSqec).body(jsonObject.toString())
		.when().post(tokens)
		.then().log().all().assertThat().spec(resSpec).extract().response();	
	}
	

	@DataProvider(name = "PostFavoriteAirport")
	public Object[][] getFavoriteAirport() throws Exception
	{
       Object [][] data =Dataprovider.PostFavorites();
       return data;
	}
	
	@Test(priority = 5,dataProvider = "PostFavoriteAirport")
	public void PostFavoriteAirport(String airport_id, String note) {
		
		jsonObject.put("airport_id", airport_id);
		jsonObject.put("note",  note);
	
		Response response=given().spec(reqSqec)
		.auth().oauth2(Token).body(jsonObject.toString())
		.when().post(favorites)
		
		.then().log().all()
		.assertThat().statusCode(HttpStatus.SC_CREATED).statusLine("HTTP/1.1 201 Created")
		.extract().response();
		
		R_id=response.path("data.id");
		System.out.println(R_id);
	}
	
	
	@Test(priority = 6)
	public void GetAllFavoriteAirports()  {
		
		given().spec(reqSqec).auth().oauth2(Token)
		.when().get(favorites)
		.then().log().all().assertThat().spec(resSpec).extract().response();
	}

	
		@Test(priority = 7)
		public void GetFavoriteAirportByID()  {

		Response res = given().spec(reqSqec).auth().oauth2(Token)
		.when().get(favorites + R_id)
		.then().log().all().assertThat().spec(resSpec).extract().response();
		Assert.assertEquals(res.path("data.id"), R_id);
	}
		
		
		@DataProvider(name = "note")
		public Object[][]  PatchNote(){
			Object [][] data= Dataprovider.PatchNoteOfAirport();
			return data;
		}

		@Test(priority = 8,dataProvider = "note")
		public void PatchFavoriteAirport(String note)  {
			jsonObject.put("note",  note);
			
		Response res = given().spec(reqSqec).auth().oauth2(Token).body(jsonObject.toString())
		.when().patch(favorites +R_id)
		.then().log().all()
		.assertThat()
		.statusCode(HttpStatus.SC_OK).statusLine("HTTP/1.1 200 OK").time(lessThan(8000L))
		.extract().response();
		Assert.assertEquals(res.path("data.id"), R_id);
	}
		
	
		@Test(priority = 9)
		public void DeleteByID() {
			
			given().spec(reqSqec).auth().oauth2(Token)
			.when().delete(favorites +R_id)
			.then().log().all()
			.assertThat().statusLine("HTTP/1.1 204 No Content")
			.extract().response();
			
		}

		
		@Test(priority = 10)
		public void DeleteAll() {
			String deleteAll = properties.getProperty("deleteAll");

			given().spec(reqSqec).auth().oauth2(Token)
			.when().delete(deleteAll)
			.then().log().all()
			.assertThat().time(lessThan(8000L)).statusLine("HTTP/1.1 204 No Content")
			.extract().response();	
		}
		
		
//		Negative Scenarios
		
		
		@Test(priority = 11)
		public void NegativeDeleteByIDgetAirportsByID() {
			
			given().spec(reqSqec)
			.when().get( airports + "MANE")
			.then().log().all()
			.assertThat().time(lessThan(8000L)).statusLine("HTTP/1.1 404 Not Found")
			.extract().response();
		}
		
		@Test(priority = 12)
		public void NegativeDeleteByID() {
			
			given().spec(reqSqec).auth().oauth2(Token)
			.when().delete(favorites +"90796")
			.then().log().all()
			.assertThat().time(lessThan(8000L)).statusLine("HTTP/1.1 404 Not Found")
			.extract().response();
		}
		
		@Test(priority = 13)
		public void NegativeGetAllFavoriteAirports()  {
			
			given().spec(reqSqec)
			.when().get(favorites)
			.then().log().all().assertThat().time(lessThan(8000L)).statusLine("HTTP/1.1 401 Unauthorized").extract().response();
		}
}
package Com.petstore.api;

import static io.restassured.RestAssured.given;

import Com.petstore.pojoForAddPet.AddPetMainClass;
import io.restassured.response.Response;

public class ReusableAPI {

		
	public static Response getPetStoreInventory() {
		return given(SpecBuilder.reqSpecBuild())
				.header("accept","application/json")		
				.when()
				.get("store/inventory")
				.then()
				.spec(SpecBuilder.resSpecBuild())
				.extract()
				.response();
	}
	
	
	public static Response postAddPetWIthID(AddPetMainClass jsonBody) {		
		return given(SpecBuilder.reqSpecBuild())
				.header("accept","application/json")	
				.header("Content-Type","application/json")	
				.body(jsonBody)
				.when()
				.post("pet")
				.then()
				.spec(SpecBuilder.resSpecBuild())
				.extract()
				.response();
	}
	
}

	
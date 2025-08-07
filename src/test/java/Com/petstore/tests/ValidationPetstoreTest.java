package Com.petstore.tests;

import java.io.IOException;

import org.junit.Assert;
import org.testng.annotations.Test;
import java.util.Arrays;
import java.util.Collections;
import Com.petstore.api.ReusableAPI;
import Com.petstore.pojoForAddPet.AddPetMainClass;
import Com.petstore.pojoForAddPet.Category;
import Com.petstore.pojoForAddPet.Tag;

import Util.GenericUtils;
import io.restassured.response.Response;

public class ValidationPetstoreTest {
	public static Long value;
	
	@Test(priority = 1)
	public void ValidationPetStoreInventory() throws IOException { 
		Response resp = ReusableAPI.getPetStoreInventory();
		Assert.assertEquals(resp.statusCode(),200);
		int valueOfParam = GenericUtils.fetchIntValueFromJsonPath(resp, "available");
		Assert.assertTrue(valueOfParam > 100);
	}
	
	@Test(priority = 2)
	public void ValidationAddNewPetTest() throws IOException { 
		AddPetMainClass pet = new AddPetMainClass();
		// Set basic fields
		pet.setId(0);
		pet.setName("Danny");
		pet.setStatus("available");
		// Set category
		Category category = new Category();
		category.setId(0);
		category.setName("Bulldog");
		pet.setCategory(category);
		// Set photoUrls
		pet.setPhotoUrls(Collections.singletonList("string"));
		// Set tags
		Tag tag = new Tag();
		tag.setId(0);
		tag.setName("Dog");
		pet.setTags(Arrays.asList(tag));

		 Response resp = ReusableAPI.postAddPetWIthID(pet);
		 Assert.assertEquals(resp.statusCode(),200);
		  AddPetMainClass resp1 = resp.as(AddPetMainClass.class);
		  Assert.assertEquals(resp1.getStatus(), "available");
	}
}

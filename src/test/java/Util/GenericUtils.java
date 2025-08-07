package Util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.restassured.response.Response;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import io.restassured.path.json.JsonPath;

public class GenericUtils {
	
	public static String readPropertiesFor(String data) throws IOException {
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
		Properties prop = new Properties();
		prop.load(file);
		return prop.getProperty(data);
	}
	
	public String readExcelFile(int i, int j) throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//Testdata.xlsx");
		Sheet excel = WorkbookFactory.create(file).getSheet("Sheet1");
		String value = excel.getRow(i).getCell(j).getStringCellValue();
	   	return value;
	}
	
	public static int fetchIntValueFromJsonPath(Response resp ,String param) {
		JsonPath jp = resp.jsonPath();
		int valueOfParam = jp.getInt(param);
		return valueOfParam;
	}
	
	public static String fetchStringValueFromJsonPath(Response resp ,String param) {
		JsonPath jp = resp.jsonPath();
		String valueOfParam = jp.getString(param);
		return valueOfParam;
	}


}

//package com.TheITDepot;
//
//import java.io.IOException;
//import java.util.List;
//
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindAll;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import com.TheITDepot.dataprovider.ExcelDataProvider;
//import com.TheITDepot.util.ConfigProperties;
//
//public class App {
//	
//	public static List<String> fillAddressInformation2() throws IOException {
//		List<String> data = ExcelDataProvider.readAddressData();
////		String scientificNotation = data.get(6);
////		double number = Double.parseDouble(scientificNotation);
////		long longValue = (long) number;
////		System.out.println(longValue);
////		
////		System.out.println(((int)Double.parseDouble(data.get(3))));
//		
////		List<String> data2 = ExcelDataProvider.readLoginData();
////		System.out.println(data2.get(0));
////		System.out.println(data2.get(1));
////		
//////		long data3 =Long.parseLong(data2.get(1).substring(0,data2.get(1).length()-2));
//////		System.out.println(data3);
////		double x=Double.parseDouble(data2.get(1));
////		System.out.println((int)x);
////		long data3 =(long)data2.get(1);
//		
////		System.out.println(data3);
//		
//		
////		System.out.println(Double.parseDouble(data.get(6)));
////		System.out.println(((int)Double.parseDouble(data.get(6))));
//		return data;
//		
//		
//	}
//	
//	public static void main(String[] args) throws IOException {
//		fillAddressInformation2();
////		List<String> data2 = ExcelDataProvider.readLoginData();
////		String email = (String) ConfigProperties.setEmail();
////		System.out.println(email);
////		ConfigProperties.setEmailPasswordFromExcel();
////		System.out.println(data2.get(0));
////		System.out.println(data2.get(1));
//		
////		emailInputBox.sendKeys(ConfigProperties.getEmail());
//	}
//	
//	
////	checkoutPage.fillAddressInformation2(title,name,city,pincode,state,email,mobileno,address);
//
//	
////	String name = "sam";
////	String add = "Hotel millenium";
////	
////	WebDriverWait wait;
////	@FindAll(@FindBy(xpath ="//select[@id='customer_billing_id']/option"))
////	 List<WebElement> addressList;
////	public void main() {
////		String result = (name+", "+add);
////		System.out.println(result);
////	
////	
////	
////	
////	
////	for(WebElement address: wait.until(ExpectedConditions.visibilityOfAllElements(addressList))) {
////		wait.until(ExpectedConditions.visibilityOf(address));
////		if(address.getText().contains(excelAddrReader())) {
////			address.click();
////		}
////	}
////	}
////	private CharSequence excelAddrReader() {
////		// TODO Auto-generated method stub
////		return null;
////	}
//}

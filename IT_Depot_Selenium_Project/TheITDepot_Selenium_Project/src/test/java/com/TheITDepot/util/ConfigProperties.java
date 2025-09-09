package com.TheITDepot.util;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigProperties {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigProperties.class.getClassLoader().getResourceAsStream("TheItdepotConfig.properties")) {
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static String getBrowser() {
    	return properties.getProperty("browser");
    }

    public static String getURL() {
        return properties.getProperty("url");
    }

    public static String getEmail() {
        return properties.getProperty("email");
    }

    public static String getPassword() {
        return properties.getProperty("password");
    }
    
    public static String getEGiftVoucherNumber() {
        return properties.getProperty("egiftVoucherNumber");
    }
    
    public static String getCouponNumber() {
        return properties.getProperty("couponNumber");
    }
    
    public static String getPinNumber() {
        return properties.getProperty("pinNumber");
    }
    
    public static String getOrderComment() {
        return properties.getProperty("orderComment");
    }
    
    public static String getGSTInNumber() {
        return properties.getProperty("GSTInNumber");
    }
    
    public static void setEmailPassword(String email,String password) throws IOException {
    	FileWriter fileWriter= new FileWriter(System.getProperty("user.dir")+"\\src\\main\\resources\\TheItdepotConfig.properties");
        properties.setProperty("email",email);
         properties.setProperty("password",password);
         properties.store(fileWriter, "Configuration Properties");
    }
    
//    public static void setEmailPasswordFromExcel() throws IOException {
//    	FileWriter fileWriter= new FileWriter(System.getProperty("user.dir")+"\\src\\main\\resources\\theItdepotConfig.properties");
//    	List<String> data2 = ExcelDataProvider.readLoginData();
//        properties.setProperty("email",data2.get(0));
//        long data3 = (long)(Double.parseDouble(data2.get(1)));
//         properties.setProperty("password",Long.toString(data3));
//         properties.store(fileWriter, "Login Data");  
//    }
//        properties.store(, getOrderComment());
    
    
//    public static Object setPassword() throws IOException {
//    	
//    }


}

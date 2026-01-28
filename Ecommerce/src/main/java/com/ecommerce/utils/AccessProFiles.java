package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AccessProFiles {
      public Properties prop;
	public AccessProFiles() throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/propertyFiles/ConfigData");
		prop=new Properties();
		prop.load(fis);
	}
}

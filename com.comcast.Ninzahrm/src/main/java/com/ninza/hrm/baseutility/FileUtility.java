package com.ninza.hrm.baseutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	// TODO Auto-generated method stub
			public String getDataFromProprtiesFile(String key) throws Throwable {

				FileInputStream fis =new FileInputStream("C:\\Users\\triveni\\OneDrive\\Desktop\\commonninza.properties");
				Properties pObj= new Properties();
				pObj.load(fis);
				String data = pObj.getProperty(key);
				return data;
			}

}

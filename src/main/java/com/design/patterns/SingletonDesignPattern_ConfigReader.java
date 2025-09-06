package com.design.patterns;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SingletonDesignPattern_ConfigReader {
	private static SingletonDesignPattern_ConfigReader instance;
	private static Properties props;
	static {
		props = new Properties();
	}

	private SingletonDesignPattern_ConfigReader() {

		File file = new File(System.getProperty("user.dir") + File.separator + "config.properties");
		try (FileInputStream fis = new FileInputStream(file);) {
			props.load(fis);
		} catch (IOException e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}

	public static SingletonDesignPattern_ConfigReader getInstance() {
		if (instance == null) {
			synchronized (SingletonDesignPattern_ConfigReader.class) {
				if (instance == null) {
					instance = new SingletonDesignPattern_ConfigReader();
				}
			}
		}
		return instance;
	}

	public String getProperty(String propName) {
		return props.getProperty(propName);
	}
}

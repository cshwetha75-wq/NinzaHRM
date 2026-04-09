package com.ninza.hrm.baseutility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random random = new Random();

		int randomNumber =random.nextInt(10000);

		return randomNumber;
		}


		 public static String getPresentDate() {
		       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		       return LocalDate.now().format(formatter);
		   }

		   public static String getFutureDateAfterDays(int days) {
		       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		       return LocalDate.now().plusDays(days).format(formatter);
		   }

}

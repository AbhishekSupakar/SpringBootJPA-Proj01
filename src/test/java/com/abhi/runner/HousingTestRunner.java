package com.abhi.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.abhi.entity.Housing;
import com.abhi.service.IHousingService;

public class HousingTestRunner implements CommandLineRunner {
	@Autowired
	private IHousingService hrs;
	@Override
	public void run(String... args) throws Exception {
		try {
			Housing house = Housing.builder()
			        .ownerName("Abhishek")
			        .address("123 MG Road")
			        .city("Bangalore")
			        .state("Karnataka")
			        .postalCode("560001")
			        .price(7500000.0)
			        .bedrooms(3)
			        .bathrooms(2)
			        .build();

			String msg = hrs.addHouseDetails(house);
			
			System.out.println(hrs);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}

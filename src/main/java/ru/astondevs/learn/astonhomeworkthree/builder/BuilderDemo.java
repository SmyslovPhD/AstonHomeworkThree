/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.builder;

import java.util.Date;

/**
 *
 * @author fds
 */
public class BuilderDemo {
	
	public static void demo() {
	
		Building building;
		Date today = new Date();
		
		System.out.println("\nBuiler demo!");
		for (int i = 0; i < 3; i++) {
			Builder builder = new Builder();
			builder.addObjectOne("Some name for No.1");
			builder.addObjectTwo("Name for No.2");
			builder.addObjectThree(
					"Name for No.3",
					today,
					new Date(today.getTime() + 7 * Builder.DAY_IN_MILLISECONDS)
			);
			building = builder.build();
			building.doBusiness();
			today.setTime(today.getTime() + 7 * Builder.DAY_IN_MILLISECONDS);
		}
	}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.builder;

import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 * 
 * @author fds
 */
public class Builder {
	
	protected static final int DAY_IN_MILLISECONDS = 24*60*60*1000;
	private static int counter = 0;

	private ObjectOne objectOne;
	private ObjectTwo objectTwo;
	private List<ObjectThree> objectsThree = new LinkedList<>();
	
	public void addObjectOne(String name) {
		objectOne = new ObjectOne(name);
	}
	
	public void addObjectTwo(String name) {
		objectTwo = new ObjectTwo(name, counter++);
	}
	
	public void addObjectThree(String name, Date dateFrom, Date dateTo) {
		Date date = new Date(dateFrom.getTime());
		while (date.before(dateTo)) {
			objectsThree.add(new ObjectThree(name, new Date(date.getTime())));
			date.setTime(date.getTime() + DAY_IN_MILLISECONDS);
		}
	}
	
	public Building build() {
		return new Building(objectOne, objectTwo, objectsThree);
	}
}

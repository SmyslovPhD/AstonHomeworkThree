/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.builder;

import java.util.List;

/**
 *
 * @author fds
 */
public class Building {
	private ObjectOne objectOne;
	private ObjectTwo objectTwo;
	private List<ObjectThree> objectsThree;

	public Building(ObjectOne objectOne, ObjectTwo objectTwo, List<ObjectThree> objectsThree) {
		this.objectOne = objectOne;
		this.objectTwo = objectTwo;
		this.objectsThree = objectsThree;
	}
	
	public void doBusiness() {
		ObjectThree middle = objectsThree.get(objectsThree.size() / 2);
		
		System.out.println(objectOne.getId() + " " + objectOne.getName());
		System.out.println(objectTwo.getName() + ": " + objectTwo.getNum());
		
		System.out.println(middle.getName() + " " + middle.getDate());
	}
}

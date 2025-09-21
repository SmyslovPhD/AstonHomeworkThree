/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.decorator;

/**
 *
 * @author fds
 */
public class RealService implements Service {
	
	private String name = "Service";
	private int value;

	public RealService(int value) {
		this.value = value;
	}
	
	@Override
	public String getName() {
		return name;
	}
	
	@Override
	public int getValue() {
		return value;
	}
}

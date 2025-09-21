/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.decorator;

/**
 *
 * @author fds
 */
public abstract class Decorator implements Service {

	protected Service service;
	protected String name;
	protected int value;

	public Decorator(Service service, String name, int value) {
		this.service = service;
		this.name = name;
		this.value = value;
	}
	
	@Override
	public String getName() {
		return name + " of " + service.getName();
	}

	@Override
	public int getValue() {
		return value + service.getValue();
	}

	public Service getService() {
		return service;
	}
}
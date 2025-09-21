/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.decorator;

/**
 *
 * @author fds
 */
public class RealDecoratorTwo extends Decorator {
	
	public RealDecoratorTwo(Service service) {
		super(service, "Decorator Two (with mul)", 42);
	}

	@Override
	public int getValue() {
		return value * service.getValue();
	}
}

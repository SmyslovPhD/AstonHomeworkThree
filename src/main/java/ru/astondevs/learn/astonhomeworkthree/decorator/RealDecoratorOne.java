/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.decorator;

/**
 *
 * @author fds
 */
public class RealDecoratorOne extends Decorator {
	
	public RealDecoratorOne(Service service) {
		super(service, "Decorator One", 1337);
	}
}

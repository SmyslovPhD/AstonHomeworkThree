/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.decorator;

/**
 *
 * @author fds
 */
public class DecoratorDemo {
	public static void demo() {
		System.out.println("\nDecorator demo!");
		Service service = new RealService(1024);
		Service decoratorOne = new RealDecoratorOne(service);
		Service decoratorTwo = new RealDecoratorTwo(decoratorOne);
		
		System.out.println(service.getName());
		System.out.println(service.getValue());
		System.out.println(decoratorOne.getName());
		System.out.println(decoratorOne.getValue());
		System.out.println(decoratorTwo.getName());
		System.out.println(decoratorTwo.getValue());
	}
}

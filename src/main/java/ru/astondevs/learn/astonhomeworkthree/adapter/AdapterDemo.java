/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.adapter;

/**
 * 5 паттернов за вечер
 * @author fds
 */
public class AdapterDemo {
	public static void demo() {
		InterfaceTwo adapter = new Adapter(new InterfaceOne());
		
		System.out.println("\nAdapter demo!");
		adapter.newMethodOne();
		adapter.newMethodTwo();
	}
}

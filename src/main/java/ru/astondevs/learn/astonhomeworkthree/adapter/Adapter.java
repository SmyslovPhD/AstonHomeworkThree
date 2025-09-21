/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.adapter;

/**
 *
 * @author fds
 */
public class Adapter implements InterfaceTwo {
	
	private InterfaceOne interfaceOne;	

	public Adapter(InterfaceOne interfaceOne) {
		this.interfaceOne = interfaceOne;
	}
	
	public void newMethodOne() {
		interfaceOne.methodOne();
	}
	
	public void newMethodTwo() {
		interfaceOne.methodTwo();
	}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.proxy;

/**
 * Клиент для реализации прокси
 * @author fds
 */
public class ProxyDemo {
	
	public static void demo() {
		int userId = 1337;
		
		System.out.println("\nProxy demo!");
		
		Subject subject = new Proxy(userId);
		subject.request(userId);
		subject.request(userId);
		userId = 1312;
		subject.request(userId);
	}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.proxy;

/**
 *
 * @author fds
 */
public class Proxy extends Subject{

	RealSubject realSubject;

	public Proxy(int userId) {
		super(userId);
	}
	
	@Override
	public void request(int userId) {
		if (null == realSubject) {
			System.out.println("Create new request for user " + userId);
			realSubject = new RealSubject(super.getUserId());
		}
		if (userId == super.getUserId()) {
			realSubject.request(userId);
		}
		else {
			System.out.println("Authorization error: wrong user");
		}
	}
	
}

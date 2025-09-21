/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.proxy;

/**
 *
 * @author fds
 */
public class RealSubject extends Subject {

	public RealSubject(int userId) {
		super(userId);
	}

	@Override
	public void request(int userId) {
		System.out.println("Real subject of user " + super.getUserId() + " logic");
	}
}

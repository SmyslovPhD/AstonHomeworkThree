/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.proxy;

/**
 *
 * @author fds
 */
public abstract class Subject {
	
	private int userId;

	public Subject(int userId) {
		this.userId = userId;
	}

	public int getUserId() {
		return userId;
	}
	
	public abstract void request(int userId);
}

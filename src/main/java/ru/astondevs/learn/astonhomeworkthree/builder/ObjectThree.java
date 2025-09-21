/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.builder;

import java.util.Date;

/**
 *
 * @author fds
 */
public class ObjectThree {
	private Date date;
	private String name;

	public ObjectThree(String name, Date date) {
		this.name = name;
		this.date = date;
	}

	public Date getDate() {
		return date;
	}

	public String getName() {
		return name;
	}
}

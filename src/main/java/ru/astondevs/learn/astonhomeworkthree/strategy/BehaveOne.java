/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Первая реализация метода {@link StrategyAbstract#behave()}
 * @author fds
 */
public class BehaveOne implements StrategyBehavior {

	@Override
	public void behave() {
		
		System.out.println("Strategy behavior No.1");
	}
}

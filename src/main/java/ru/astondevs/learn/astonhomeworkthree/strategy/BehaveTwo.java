/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Вторая реализация метода {@link StrategyAbstract#behave()}
 * @author fds
 */
public class BehaveTwo implements StrategyBehavior {

	@Override
	public void behave() {
		System.out.println("Strategy behavior No.2");
	}
}

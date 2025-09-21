/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Вторая реализация {@link StrategyAbstract}
 * @author fds
 */
public class StrategyTwo extends StrategyAbstract {

	public StrategyTwo() {
		strategyBehavior = new BehaveTwo();
	}
}

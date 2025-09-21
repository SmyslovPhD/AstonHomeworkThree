/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Первая реализация {@link StrategyAbstract}
 * @author fds
 */
public class StrategyOne extends StrategyAbstract {
	
	public StrategyOne() {
		strategyBehavior = new BehaveOne();
	}
}

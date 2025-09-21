/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Супер реализация метода {@link StrategyAbstract#behave()}
 * @author fds
 */
public class BehaveAtRuntime implements StrategyBehavior {

	@Override
	public void behave() {
		System.out.println("Wow! Behavior Changed at runtime!");
	}
}

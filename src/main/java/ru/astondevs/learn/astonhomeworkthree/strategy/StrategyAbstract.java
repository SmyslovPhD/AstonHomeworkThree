/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

/**
 * Паттерн Strategy.
 * 
 * Инкапсулируем набор методов BehaveOne, BehaveTwo, BehaveThree
 * в интерфейс StrategyBehavior. Так, не меняя StrategyAbstract,
 * можно изменять поведение behave(). И возможность менять это поведение
 * в рантайме.
 * 
 * На самом деле Strategy не обязательно реализуется в абстрактном классе,
 * а можно и не абстрактном. Но так можно показать еще и полиморфизм,
 * у меня вышло три наследника и все они работают как в соответстии с их
 * родителем, что по сути подстановка Б. Лисков.
 * 
 * С
 * @author fds
 */
public abstract class StrategyAbstract {
	StrategyBehavior strategyBehavior;
	
	public void behave() {
		strategyBehavior.behave();
	}
	
	public void setBehavior(StrategyBehavior newBehavior) {
		strategyBehavior = newBehavior;
	}
}

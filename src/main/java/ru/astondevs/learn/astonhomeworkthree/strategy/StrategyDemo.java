/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.strategy;

import java.util.Random;

/**
* Для тестирования паттерна Strategy:
* Выбираем случайную реализацию и возвращаем ее
* как {@link StrategyAbstract}
*/
public class StrategyDemo {
	
	private static Random random = new Random();
	
	private static StrategyAbstract getRandomStrategy() {
		int i = random.nextInt(3);
		StrategyAbstract strategy;
		switch (i) {
			case 0:	
				strategy = new StrategyOne();
				break;
			case 1:
				strategy = new StrategyTwo();
				break;
			default:
				strategy = new StrategyThree();
		}
		return strategy;
	}
	
	public static void demo() {
		System.out.println("\nStrategy demo!");
		// Создаем десять случайных объектов на выбор
		// из трех реализаций и сразу же вызываем метод behave
		for(int i = 0; i < 10; i++) {
			StrategyAbstract strategy = getRandomStrategy();
			strategy.behave();
			//можно даже в рантайме менять поведение
			if (i == 9) {
			strategy.setBehavior(new BehaveAtRuntime());
				strategy.behave();
			}
		}
	}
}

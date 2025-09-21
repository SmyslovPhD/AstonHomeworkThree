/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.chain;

/**
 * Здесь формируется цепочка хендлеров и сам запрос.
 * 
 * @author fds
 */
public class ChainOfResponsibilityDemo {
	public static void demo() {
		System.out.println("\nChain of responsibility demo!");
		
		Handler chain = new HandlerOne();
		chain.addSuccessor(new HandlerTwo());
		chain.addSuccessor(new HandlerOne());
		
		chain.handleRequest(3);
	}
}

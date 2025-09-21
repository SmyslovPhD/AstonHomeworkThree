/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.astondevs.learn.astonhomeworkthree.chain;

/**
 * В качестве запроса для хендлера используем индекс конкретного хендлера, в
 * котором хотим вызвать метод destinate().
 * <p>Т.к. реализации класса не отличаются, методы реализуются здесь. Но подразумевается
 * их отличное друг от друга поведение их преобработки, отправки нужному
 * получателю и постобработки.
 * @author fds
 */
abstract class Handler {
	
	private Handler sucsessor;

	public boolean handleRequest(int num) {
		boolean result = true;
		
		System.out.println(this + " processing request");
		if (0 == num) {
			destinate();
		} else if (getSucsessor() != null) {
			System.out.println("Can't handle: pass to " + sucsessor);
			result = getSucsessor().handleRequest(num - 1);
			System.out.println(this + " postprocessing request");
		} else {
			result = false;
			System.out.println(this + " can't handle request and doesn't have succsessor =(");
		}
		return result;
	}

	protected void destinate() {
		System.out.println(this + " send request to his destination");
	}
	
	public void addSuccessor(Handler handler) {
		if (null == sucsessor) {
			sucsessor = handler;
		} else {
			sucsessor.addSuccessor(handler);
		}
	}
	
	protected Handler getSucsessor() {
		return sucsessor;
	}

	@Override
	public String toString() {
		return this.getClass().getSimpleName();
	}
}

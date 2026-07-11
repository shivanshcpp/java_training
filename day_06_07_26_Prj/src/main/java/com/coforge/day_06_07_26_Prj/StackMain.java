package com.coforge.day_06_07_26_Prj;

import java.util.Iterator;
import java.util.Stack;

public class StackMain {

	public static void main(String[] args) {

		Stack<Integer> stack = new Stack<Integer>();

		for (int i = 1; i <= 10; i++) {
			stack.add((int) (Math.round(Math.random() * 100)));
		}

		System.out.println("Stack");
		System.out.println(stack);

		System.out.println("\npush()");
		stack.push(77);
		stack.push(81);
		stack.push(7);
		System.out.println(stack);

		System.out.println("\npeek()");
		System.out.println(stack.peek());

		System.out.println("\nsearch()");
		System.out.println(stack.search(77));

		System.out.println("\npop()");
		System.out.println(stack.pop());
		System.out.println(stack);

		System.out.println("\nget()");
		System.out.println(stack.get(2));

		System.out.println("\nfirstElement()");
		System.out.println(stack.firstElement());

		System.out.println("\nlastElement()");
		System.out.println(stack.lastElement());

		System.out.println("\ncontains()");
		System.out.println(stack.contains(81));

		System.out.println("\nindexOf()");
		System.out.println(stack.indexOf(77));

		System.out.println("\nlastIndexOf()");
		System.out.println(stack.lastIndexOf(77));

		System.out.println("\nset()");
		stack.set(0, 500);
		System.out.println(stack);

		System.out.println("\nsize()");
		System.out.println(stack.size());

		System.out.println("\ncapacity()");
		System.out.println(stack.capacity());

		System.out.println("\nisEmpty()");
		System.out.println(stack.isEmpty());

		System.out.println("\nIterator");
		Iterator<Integer> itr = stack.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("\nFor Each");
		for (Integer i : stack) {
			System.out.println(i);
		}

		System.out.println("\ntoArray()");
		Object arr[] = stack.toArray();
		for (Object obj : arr) {
			System.out.println(obj);
		}

		Stack<Integer> stack2 = new Stack<Integer>();
		stack2.push(100);
		stack2.push(200);
		stack2.push(300);

		System.out.println("\naddAll()");
		stack.addAll(stack2);
		System.out.println(stack);

		System.out.println("\ncontainsAll()");
		System.out.println(stack.containsAll(stack2));

		System.out.println("\nremove(Object)");
		stack.remove(Integer.valueOf(200));
		System.out.println(stack);

		System.out.println("\nremove(index)");
		stack.remove(0);
		System.out.println(stack);

		System.out.println("\nclone()");
		Stack<Integer> copy = (Stack<Integer>) stack.clone();
		System.out.println(copy);

		System.out.println("\nequals()");
		System.out.println(stack.equals(copy));

		System.out.println("\nhashCode()");
		System.out.println(stack.hashCode());

		System.out.println("\nclear()");
		copy.clear();
		System.out.println(copy);

		System.out.println("\nAfter Clear");
		System.out.println(copy.isEmpty());

	}

}
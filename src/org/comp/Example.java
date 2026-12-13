package org.comp;



public class Example {
public static void main(String[] args) {
	for (int i = 1; i <=100; i++) {
		if (i %2 ==0) {
			if (i==6) {
				continue;
			}
			System.out.println(i);
		}
	}
}
}

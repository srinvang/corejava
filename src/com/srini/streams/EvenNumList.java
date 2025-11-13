package com.srini.streams;

import java.util.List;

public class EvenNumList {
	
	public static void main(String args[]) {
		List<Integer> list = List.of(1,2,3,4,5,6);
		long count = list.stream().filter(n -> n%2 == 0).count();
		System.out.println(count);
	}

}

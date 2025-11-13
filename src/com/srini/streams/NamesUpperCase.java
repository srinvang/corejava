package com.srini.streams;

import java.util.List;

/**
 * 
 */
/**
 * 
 */
public class NamesUpperCase {
	
	public static void main(String args[]) {
		List<String> names = List.of("alice", "bob");
		List<String> upper = names.stream().map(n -> n.toUpperCase()).toList();
		System.out.println(upper);
		
		//just print instead of getting into another list
		names.stream().map(String::toUpperCase).forEach(System.out::println);
	}

}

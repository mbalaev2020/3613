package com.learningjava.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.learningjava.repository.ABCRepository.ABC;

public class T1_ABCRepository {

	@Test
	@DisplayName("Count all Letters")
	void t1() {

		var repository = new ABCRepository();
		int expected = 26;
		int actual = repository.findAll().size();

		repository.findAll().forEach(System.out::println);

		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("Count only vowels")
	void t2() {

		var repository = new ABCRepository();
		int expected = 5;

		var list = repository.find(ABCFunctions.isVowel);

		for (ABC abc : list) {
			System.out.println(abc);
		}

		int actual = list.size();

		assertEquals(expected, actual);
	}

	

	@Test
	@DisplayName("Display the numbers that are divisiable by 3")
	void t4() {

		var repository = new ABCRepository();
		int expected = 8;

		var list = repository.find(ABCFunctions.DivisibleBy3);

		list.forEach(System.out::println);

		int actual = list.size();

		assertEquals(expected, actual);
	}
}
package Junit.Junit_pkg;

import org.junit.Ignore;
import org.junit.Test;

public class First_prog {
	
	@Test
	public void test1() {
		System.out.println("test 1 methord");
	}
	
	@Test
	public void test2() {
		System.out.println("test 2 methord");
	}
	
	@Test
	@Ignore
	public void test3() {
		System.out.println("test 3 methord");
	}
	
	@Test
	public void test4() {
		System.out.println("test 4 methord");
	}
}

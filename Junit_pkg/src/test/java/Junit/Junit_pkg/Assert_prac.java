package Junit.Junit_pkg;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Assert_prac {

	@Test
	public void test1() {
		System.out.println("test 1 methord");
	}
	
	@Test
	public void test2() {
		System.out.println("test 2 methord");
		
//		assertEquals(10, 10);
//		boolean flag = false;
//		assertTrue(flag);
		
		int a[] = {1,2,3,4,5};
		int b[] = {1,2,3,4,5};
		
		assertArrayEquals(a, b);
	}
}

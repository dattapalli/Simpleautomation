package TestNG.FrameWork;

import org.testng.annotations.*;

public class TestNGClass {
	@Test(priority = 2)

	public void hello() {
		System.out.println("Hello");

	}

	@Test(priority = 4)
	public void wish() {
		System.out.println("Hello maccha");

	}

	@Test(priority = 1)

	public void read() {
		System.out.println("Hello buddy");

	}

	@Test(priority = 5)

	public void bye() {
		System.out.println("Bye Friends");
	}

}

package AssertionMethods;

import org.testng.asserts.SoftAssert;

public class softAssertMethods {
    public void main() {
		String program = "java";
		String flre = "lava";
		SoftAssert  soft =  new SoftAssert();
		soft.assertEquals(program,flre,"failure is happned due to comparision is not same");
		System.out.println("going to the next steps");
		soft.assertAll();
	}
}

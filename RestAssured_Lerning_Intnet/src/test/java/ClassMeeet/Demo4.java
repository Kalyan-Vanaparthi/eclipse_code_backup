package ClassMeeet;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.nullValue;
import static org.hamcrest.Matchers.startsWith;

import org.testng.annotations.Test;

public class Demo4 {

	@Test
	void test()
	{
		String data = null;
		assertThat("Data should be null", data, nullValue());
		String str1 = "API Test Automation using Rest Assured";

		assertThat("String should start with 'A'", str1, startsWith("A"));
		assertThat("String should contain 'Test'", str1, containsString("Test"));
	}

}

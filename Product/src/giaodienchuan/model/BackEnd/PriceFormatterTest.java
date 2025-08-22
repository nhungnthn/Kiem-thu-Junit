package giaodienchuan.model.BackEnd;

import static org.junit.Assert.assertEquals;

import javax.annotation.processing.*;

import org.junit.Test;


public class PriceFormatterTest {

	private PriceFormatter createTestSubject() {
		return new PriceFormatter();
	}

	@Test
	public void testFormat() throws Exception {
		float num = 0;
		String result;

		// default test
		result = PriceFormatter.format(num);
		assertEquals(7, result);
	}
}
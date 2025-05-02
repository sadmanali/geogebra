package org.geogebra.common.kernel.arithmetic;

import static org.junit.Assert.*;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Kernel;
import org.geogebra.common.kernel.geos.GeoNumeric;
import org.junit.Before;
import org.junit.Test;

public class GeoNumericBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		kernel = createAppCommon().getKernel();
	}

	/**
	 * Test assigning a numeric value directly.
	 */
	@Test
	public void testSetAndGetValue() {
		GeoNumeric num = new GeoNumeric(kernel.getConstruction(), 0.0);
		num.setValue(10.5); // Public method
		assertEquals(10.5, num.getDouble(), 1e-10);
		System.out.println("GeoNumeric direct value: " + num.getDouble());
	}

	/**
	 * Test integration with MyDouble (bottom-up).
	 */
	@Test
	public void testIntegrationWithMyDouble() {
		MyDouble myVal = new MyDouble(kernel, 7.25);
		GeoNumeric num = new GeoNumeric(kernel.getConstruction(), 0.0);

		// Get value from MyDouble and assign it to GeoNumeric
		double val = myVal.getDouble();
		num.setValue(val);

		assertEquals(val, num.getDouble(), 1e-10);
		System.out.println("GeoNumeric from MyDouble: " + num.getDouble());
	}
}

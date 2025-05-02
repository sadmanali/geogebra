package org.geogebra.common.kernel.statistics;

import static org.junit.Assert.assertEquals;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.geos.GeoList;
import org.junit.Before;
import org.junit.Test;

public class AlgoStandardDeviationBottomUpTest extends BaseUnitTest {

	private GeoList list;

	@Before
	public void setUp() {
		list = add("{2, 4, 4, 4, 5, 5, 7, 9}");
	}

	@Test
	public void testStandardDeviation() {
		AlgoStandardDeviation algoSD = new AlgoStandardDeviation(getConstruction(), list);
		double expected = 2.0; // population SD = sqrt(variance)
		double actual = algoSD.getResult().getDouble();
		assertEquals(expected, actual, 1e-9);
	}
}

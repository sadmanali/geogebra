package org.geogebra.common.kernel.statistics;

import static org.junit.Assert.assertEquals;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.geos.GeoList;
import org.junit.Before;
import org.junit.Test;

public class AlgoMeanTest extends BaseUnitTest {

	private GeoList list;

	@Before
	public void setUp() {
		list = add("{1, 2, 3, 4, 5}");
	}

	@Test
	public void testMean() {
		AlgoMean algoMean = new AlgoMean(getConstruction(), list);
		double expected = 3.0;
		double actual = algoMean.getResult().getDouble();
		assertEquals(expected, actual, 1e-9);
	}

	@Test
	public void testEmptyList() {
		GeoList emptyList = add("{}");
		AlgoMean algoMean = new AlgoMean(getConstruction(), emptyList);
		double actual = algoMean.getResult().getDouble();
		assertEquals(Double.NaN, actual, 1e-9);
	}
}

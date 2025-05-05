package org.geogebra.common.kernel.arithmetic;

import static org.junit.Assert.*;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Kernel;
import org.geogebra.common.kernel.geos.GeoPoint;
import org.junit.Before;
import org.junit.Test;

public class GeoPointBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		kernel = createAppCommon().getKernel();
	}

	@Test
	public void testSetCoordsFromMyDouble() {
		GeoPoint point = new GeoPoint(kernel.getConstruction());
		MyDouble x = new MyDouble(kernel, 3.0);
		MyDouble y = new MyDouble(kernel, 4.0);

		point.setCoords(x.getDouble(), y.getDouble(), 1.0);

		assertEquals(3.0, point.getX(), 1e-10);
		assertEquals(4.0, point.getY(), 1e-10);
		assertEquals(1.0, point.getZ(), 1e-10);
		System.out.println("GeoPoint from MyDouble: x=" + point.getX() + ", y=" + point.getY());
	}
}

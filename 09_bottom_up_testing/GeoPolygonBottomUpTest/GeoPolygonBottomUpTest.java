package org.geogebra.common.kernel.geos;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.junit.Before;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class GeoPolygonBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		this.kernel = createAppCommon().getKernel();
	}

	@Test
	public void testTrianglePerimeter() {
		// Triangle with points (0,0),(3,0),(0,4)
		GeoPoint A = new GeoPoint(kernel.getConstruction(), 0, 0, 1);
		GeoPoint B = new GeoPoint(kernel.getConstruction(), 3, 0, 1);
		GeoPoint C = new GeoPoint(kernel.getConstruction(), 0, 4, 1);
		GeoPolygon triangle = new GeoPolygon(kernel.getConstruction(), new GeoPoint[]{A, B, C});
		double perimeter = triangle.getPerimeter();
		double expected = 3.0 + 5.0 + 4.0; // AB=3, BC=5, CA=4
		assertEquals(expected, perimeter, 1e-10);
		System.out.println("Triangle perimeter: " + perimeter);
	}
}

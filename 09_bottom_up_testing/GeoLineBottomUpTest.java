package org.geogebra.common.kernel.geos;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Kernel;
import org.junit.Before;
import org.junit.Test;

public class GeoLineBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		this.kernel = createAppCommon().getKernel();
	}

	/**
	 * Test creating a GeoLine with coefficients.
	 */
	@Test
	public void testLineCoefficients() {
		GeoLine line = new GeoLine(kernel.getConstruction(), 2.0, -3.0, 6.0); // 2x - 3y + 6 = 0

		assertEquals(2.0, line.getX(), 1e-10);
		assertEquals(-3.0, line.getY(), 1e-10);
		assertEquals(6.0, line.getZ(), 1e-10);

		System.out.println("Line Coefficients: x=" + line.getX() + ", y=" + line.getY() + ", z=" + line.getZ());
	}

	/**
	 * Test direction vector of GeoLine (based on coefficients).
	 */
	@Test
	public void testDirectionVector() {
		GeoLine line = new GeoLine(kernel.getConstruction(), 0.0, 1.0, 0.0); // Horizontal line (y-axis)

		GeoVec2D direction = new GeoVec2D(kernel, line.getY(), -line.getX()); // standard way to get direction

		assertEquals(1.0, direction.getX(), 1e-10);
		assertEquals(0.0, direction.getY(), 1e-10);

		System.out.println("Direction Vector: (" + direction.getX() + ", " + direction.getY() + ")");
	}

	/**
	 * Test if a point lies on the line.
	 */
	@Test
	public void testPointLiesOnLine() {
		GeoLine line = new GeoLine(kernel.getConstruction(), 1.0, -1.0, 0.0); // Line: x - y = 0

		GeoPoint point = new GeoPoint(kernel.getConstruction(), 2.0, 2.0, 1.0);

		// Manually compute ax + by + c
		double value = (line.getX() * point.getX()) + (line.getY() * point.getY()) + (line.getZ() * point.getZ());

		assertEquals(0.0, value, 1e-10);

		System.out.println("Point (2,2) lies on line x-y=0: evaluation result=" + value);
	}


}

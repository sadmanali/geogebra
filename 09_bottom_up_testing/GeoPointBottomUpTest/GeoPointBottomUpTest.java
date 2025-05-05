package org.geogebra.common.kernel.geos;

import org.geogebra.common.BaseUnitTest;
import static org.junit.Assert.*;

import org.geogebra.common.kernel.Construction;
import org.geogebra.common.kernel.Kernel;
import org.junit.Before;
import org.junit.Test;

public class GeoPointBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		this.kernel = createAppCommon().getKernel();
	}

	/**
	 * Test creating a GeoPoint and setting its coordinates.
	 */
	@Test
	public void testSetCoords() {
		GeoPoint point = new GeoPoint(kernel.getConstruction());
		point.setCoords(3.0, 4.0, 1.0); // (x, y, w)

		assertEquals(3.0, point.getX(), 1e-10);
		assertEquals(4.0, point.getY(), 1e-10);
		assertEquals(1.0, point.getZ(), 1e-10);

		System.out.println("Set Coords: x=" + point.getX() + ", y=" + point.getY() + ", z=" + point.getZ());
	}

	/**
	 * Test getting inhomogeneous coordinates (depends on GeoVec2D internally).
	 */
	@Test
	public void testInhomCoords() {
		GeoPoint point = new GeoPoint(kernel.getConstruction(), 2.0, 5.0, 1.0);
		double[] inhom = new double[2];
		point.getInhomCoords(inhom);

		assertEquals(2.0, inhom[0], 1e-10);
		assertEquals(5.0, inhom[1], 1e-10);

		System.out.println("Inhomogeneous Coords: (" + inhom[0] + ", " + inhom[1] + ")");
	}


	/**
	 * Test moving a GeoPoint by adding a vector (via GeoVec2D logic).
	 */
	@Test
	public void testMovePointByVector() {
		GeoPoint point = new GeoPoint(kernel.getConstruction(), 1.0, 2.0, 1.0);
		GeoVec2D moveVector = new GeoVec2D(kernel, 3.0, 4.0);

		// Manually move point
		point.setCoords(point.getX() + moveVector.getX(), point.getY() + moveVector.getY(), point.getZ());

		assertEquals(4.0, point.getX(), 1e-10);
		assertEquals(6.0, point.getY(), 1e-10);

		System.out.println("After Move: x=" + point.getX() + ", y=" + point.getY());
	}
}

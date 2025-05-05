package org.geogebra.common.kernel.geos;

import org.geogebra.common.BaseUnitTest;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class GeoVec2DTest extends BaseUnitTest{

	private Kernel kernel;

	@Before
	public void setUp() {
		kernel = new Kernel(null); // Initialize Kernel (adjust based on your test setup)
	}

	/**
	 * Test the default constructor (should initialize (NaN,NaN)).
	 */
	@Test
	public void testDefaultConstructor() {
		GeoVec2D vector = new GeoVec2D(kernel);
		assertTrue("Expected x to be NaN", Double.isNaN(vector.getX()));
		assertTrue("Expected y to be NaN", Double.isNaN(vector.getY()));
		System.out.println("Default Constructor: x=" + vector.getX() + ", y=" + vector.getY());
	}


	/**
	 * Test the constructor with specified coordinates.
	 */
	@Test
	public void testParameterizedConstructor() {
		GeoVec2D vector = new GeoVec2D(kernel, 3.0, 4.0);
		assertEquals(3.0, vector.getX(), 1e-10);
		assertEquals(4.0, vector.getY(), 1e-10);
		System.out.println("Parameterized Constructor: x=" + vector.getX() + ", y=" + vector.getY());
	}

	/**
	 * Test setting coordinates using setCoords().
	 */
	@Test
	public void testSetCoords() {
		GeoVec2D vector = new GeoVec2D(kernel);
		vector.setCoords(5.0, 12.0);
		assertEquals(5.0, vector.getX(), 1e-10);
		assertEquals(12.0, vector.getY(), 1e-10);
		System.out.println("Set Coords: x=" + vector.getX() + ", y=" + vector.getY());
	}

	/**
	 * Test vector addition using add().
	 */
	@Test
	public void testAdd() {
		GeoVec2D v1 = new GeoVec2D(kernel, 1.0, 2.0);
		GeoVec2D v2 = new GeoVec2D(kernel, 3.0, 4.0);
		GeoVec2D result = new GeoVec2D(kernel);
		GeoVec2D.add(v1, v2, result);

		assertEquals(4.0, result.getX(), 1e-10);
		assertEquals(6.0, result.getY(), 1e-10);
		System.out.println("After Add: x=" + result.getX() + ", y=" + result.getY());
	}


	/**
	 * Test length() method (using Pythagorean theorem).
	 */
	@Test
	public void testLength() {
		GeoVec2D vector = new GeoVec2D(kernel, 3.0, 4.0);
		assertEquals(5.0, vector.length(), 1e-10); // √(3² + 4²) = 5
		System.out.println("Length: " + vector.length());
	}
}

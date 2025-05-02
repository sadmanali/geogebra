package org.geogebra.common.kernel.geos;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class GeoSegmentTest extends BaseUnitTest {

	@Test
	public void testDefaultConstructor() {
		// Default endpoints should be undefined (NaN)
		GeoSegment seg = new GeoSegment(kernel.getConstruction());
		assertTrue(Double.isNaN(seg.getStartPoint().getX()));
		assertTrue(Double.isNaN(seg.getEndPoint().getY()));
		System.out.println("Default GeoSegment endpoints: (" + seg.getStartPoint().getX() + ", "
				+ seg.getStartPoint().getY() + ") to (" + seg.getEndPoint().getX() + ", "
				+ seg.getEndPoint().getY() + ")");
	}

	@Test
	public void testParameterizedConstructor() {
		// Construct segment between (0,0) and (3,4)
		GeoPoint A = new GeoPoint(kernel.getConstruction(), 0, 0, 1);
		GeoPoint B = new GeoPoint(kernel.getConstruction(), 3, 4, 1);
		GeoSegment seg = new GeoSegment(kernel.getConstruction(), A, B);
		assertEquals(0.0, seg.getStartPoint().getX(), 1e-10);
		assertEquals(4.0, seg.getEndPoint().getY(), 1e-10);
		System.out.println("Parameterized GeoSegment from A=" + A + " to B=" + B);
	}

	@Test
	public void testLength() {
		// Length should match distance between endpoints
		GeoPoint A = new GeoPoint(kernel.getConstruction(), 0, 0, 1);
		GeoPoint B = new GeoPoint(kernel.getConstruction(), 3, 4, 1);
		GeoSegment seg = new GeoSegment(kernel.getConstruction(), A, B);
		double expected = 5.0; // 3-4-5 triangle
		assertEquals(expected, seg.length(), 1e-10);
		System.out.println("GeoSegment length: " + seg.length());
	}

	@Test
	public void testMidpoint() {
		// Midpoint of (0,0)-(4,0) is (2,0)
		GeoPoint A = new GeoPoint(kernel.getConstruction(), 0, 0, 1);
		GeoPoint B = new GeoPoint(kernel.getConstruction(), 4, 0, 1);
		GeoSegment seg = new GeoSegment(kernel.getConstruction(), A, B);
		GeoPoint mid = seg.midpoint();
		assertEquals(2.0, mid.getX(), 1e-10);
		assertEquals(0.0, mid.getY(), 1e-10);
		System.out.println("GeoSegment midpoint: (" + mid.getX() + ", " + mid.getY() + ")");
	}
}

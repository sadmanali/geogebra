package org.geogebra.common.kernel.geos;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.junit.Before;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class GeoAngleBottomUpTest extends BaseUnitTest {

	private Kernel kernel;

	@Before
	public void setUp() {
		this.kernel = createAppCommon().getKernel();
	}

	@Test
	public void testRightAngleBetweenSegments() {
		// Horizontal segment and vertical segment at origin
		GeoPoint O = new GeoPoint(kernel.getConstruction(), 0, 0, 1);
		GeoPoint X = new GeoPoint(kernel.getConstruction(), 1, 0, 1);
		GeoPoint Y = new GeoPoint(kernel.getConstruction(), 0, 1, 1);
		GeoSegment seg1 = new GeoSegment(kernel.getConstruction(), O, X);
		GeoSegment seg2 = new GeoSegment(kernel.getConstruction(), O, Y);
		GeoAngle angle = new GeoAngle(kernel.getConstruction(), seg1, seg2);
		double degrees = angle.getValueInD();
		assertEquals(90.0, degrees, 1e-8);
		System.out.println("Angle between seg1 and seg2: " + degrees + "°");
	}
}
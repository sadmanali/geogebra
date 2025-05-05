package org.geogebra.common.kernel.algos;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.geos.GeoPoint;
import org.geogebra.common.kernel.geos.GeoVector;
import org.geogebra.common.kernel.matrix.Coords;
import org.junit.Test;

public class AlgoAngleVectorTest extends BaseUnitTest {

	@Test
	public void testGetVec3D() {
		GeoVector vec = (GeoVector) add("v = Vector((0,0), (1,0))");
		AlgoAngleVector algo = new AlgoAngleVector(getConstruction(), vec);
		assertEquals(vec, algo.getVec3D());
	}

	@Test
	public void testComputeWithGeoPoint() {
		GeoPoint point = (GeoPoint) add("P = (0, 1)");
		AlgoAngleVector algo = new AlgoAngleVector(getConstruction(), point);
		algo.compute();
		assertEquals(Math.PI / 2, algo.getAngle().getDouble(), 1e-9);
	}

	@Test
	public void testUpdateDrawInfoWithVector() {
		GeoVector vec = (GeoVector) add("v = Vector((2,3), (5,7))");
		AlgoAngleVector algo = new AlgoAngleVector(getConstruction(), vec);
		double[] m = new double[2];
		double[] firstVec = new double[2];
		boolean result = algo.updateDrawInfo(m, firstVec, null); // Pass null
		assertTrue(result);
		assertEquals(2.0, m[0], 1e-9);
		assertEquals(3.0, m[1], 1e-9);
	}

	@Test
	public void testGetCoordsInD3() {
		GeoVector vec = (GeoVector) add("v = Vector((0,0), (1,1))");
		AlgoAngleVector algo = new AlgoAngleVector(getConstruction(), vec);
		Coords[] coords = new Coords[3];
		boolean result = algo.getCoordsInD3(coords);
		assertTrue(result);
		assertNotNull(coords[0]); // start point
		assertNotNull(coords[1]); // X axis unit vector
		assertNotNull(coords[2]); // vector direction
		assertEquals(1.0, coords[2].getX(), 1e-9);
		assertEquals(1.0, coords[2].getY(), 1e-9);
	}
}

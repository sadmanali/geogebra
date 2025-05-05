package org.geogebra.common.kernel.geos;

import static org.junit.Assert.*;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Construction;
import org.geogebra.common.util.ExtendedBoolean;
import org.junit.Test;

public class GeoVectorBottomUpTest extends BaseUnitTest {

	@Test
	public void testVectorInitialization() {
		Construction cons = getKernel().getConstruction();
		GeoVector vector = new GeoVector(cons, "v", 3.0, 4.0, 0.0);
		assertEquals(3.0, vector.getX(), 1e-9);
		assertEquals(4.0, vector.getY(), 1e-9);
		assertEquals(0.0, vector.getZ(), 1e-9);
	}

	@Test
	public void testSetCoords() {
		Construction cons = getKernel().getConstruction();
		GeoVector vector = new GeoVector(cons);
		vector.setCoords(5.0, -2.0, 0.0);
		assertEquals(5.0, vector.getX(), 1e-9);
		assertEquals(-2.0, vector.getY(), 1e-9);
	}

	@Test
	public void testInhomogeneousCoords() {
		Construction cons = getKernel().getConstruction();
		GeoVector vector = new GeoVector(cons);
		vector.setCoords(2.0, 3.0, 0.0);
		double[] inhom = vector.getInhomCoords();
		assertArrayEquals(new double[]{2.0, 3.0}, inhom, 1e-9);
	}

	@Test
	public void testCopyConstructor() {
		Construction cons = getKernel().getConstruction();
		GeoVector original = new GeoVector(cons, "v", 1.0, 2.0, 0.0);
		GeoVector copy = new GeoVector(original);
		assertEquals(original.getX(), copy.getX(), 1e-9);
		assertEquals(original.getY(), copy.getY(), 1e-9);
	}

	@Test
	public void testVectorEquality() {
		Construction cons = getKernel().getConstruction();
		GeoVector a = new GeoVector(cons);
		GeoVector b = new GeoVector(cons);
		a.setCoords(1.0, 1.0, 0.0);
		b.setCoords(1.0, 1.0, 0.0);
		assertEquals(ExtendedBoolean.TRUE, a.isEqualExtended(b));
	}

	@Test
	public void testUndefinedVector() {
		Construction cons = getKernel().getConstruction();
		GeoVector vector = new GeoVector(cons);
		vector.setUndefined();
		assertFalse(vector.isDefined());
	}
}

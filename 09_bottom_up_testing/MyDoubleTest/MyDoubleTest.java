package org.geogebra.common.kernel.arithmetic;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class MyDoubleTest extends BaseUnitTest {

	private final Kernel kernel = createAppCommon().getKernel();

	@Test
	public void testSetValue() {
		MyDouble md = new MyDouble(kernel);
		md.set(7.5);
		assertEquals(7.5, md.getDouble(), 1e-10);
		System.out.println("Set Value: " + md.getDouble());
	}

	@Test
	public void testTan() {
		MyDouble md = new MyDouble(kernel, Math.PI / 4); // 45 degrees
		md.tan();
		assertEquals(1.0, md.getDouble(), 1e-10);
		System.out.println("tan(π/4): " + md.getDouble());
	}

	@Test
	public void testRoundWithDegrees() {
		MyDouble md = new MyDouble(kernel, 12.76);
		md.round(0, Kernel.ANGLE_DEGREE);
		assertEquals(Math.round(12.76), md.getDouble(), 1e-10);
		System.out.println("Rounded value (0 dp): " + md.getDouble());
	}

	@Test
	public void testAbs() {
		MyDouble md = new MyDouble(kernel, -9.3);
		md.abs();
		assertEquals(9.3, md.getDouble(), 1e-10);
		System.out.println("Abs(-9.3): " + md.getDouble());
	}

	@Test
	public void testCos() {
		MyDouble md = new MyDouble(kernel, 0.0);
		md.cos();
		assertEquals(1.0, md.getDouble(), 1e-10);
		System.out.println("cos(0): " + md.getDouble());
	}
}

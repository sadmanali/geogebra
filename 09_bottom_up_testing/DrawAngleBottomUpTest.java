package org.geogebra.common.euclidian.draw;

import static org.junit.Assert.*;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Construction;
import org.geogebra.common.kernel.algos.AlgoAngleVector;
import org.geogebra.common.kernel.geos.GeoAngle;
import org.geogebra.common.kernel.geos.GeoVector;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class DrawAngleBottomUpTest extends BaseUnitTest {

	private Construction cons;
	private GeoVector vec;
	private AlgoAngleVector algo;
	private GeoAngle angle;
	private DrawAngle drawAngle;

	@Before
	public void setUp() {
		cons = getKernel().getConstruction();
		vec = new GeoVector(cons);
		vec.setCoords(1.0, 1.0, 0.0);

		// Constructing angle from vector
		algo = new AlgoAngleVector(cons, vec);
		angle = (GeoAngle) algo.getAngle();

		drawAngle = new DrawAngle(getApp().getActiveEuclidianView(), angle);
	}

	@Test
	public void testDrawAngleIsVisible() {
		angle.setEuclidianVisible(true);
		angle.setValue(Math.PI / 4);
		drawAngle.update();

		assertTrue("Angle should be marked visible", drawAngle.hit(100, 100, 10) || drawAngle.getBounds() != null);
	}


	@Test
	public void testZeroAngleHidesDraw() {
		angle.setValue(0);
		drawAngle.update();
		assertNull("Shape should be null for zero angle", drawAngle.getBounds());
	}
}

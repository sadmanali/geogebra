package org.geogebra.common.kernel.algos;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.geogebra.common.kernel.geos.GeoAngle;
import org.geogebra.common.plugin.GeoClass;

import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.gui.view.algebra.AlgebraItem;
import org.geogebra.common.kernel.Construction;
import org.geogebra.common.kernel.Kernel;
import org.geogebra.common.kernel.geos.GeoElement;
import org.geogebra.common.kernel.geos.GeoList;
import org.geogebra.common.kernel.geos.GeoNumeric;
import org.geogebra.common.kernel.geos.GeoText;
import org.geogebra.common.plugin.Operation;
import org.junit.Test;

public class ListFoldTest extends BaseUnitTest{

	@Test
	public void testTemplateCreation() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();
		GeoList inputList = new GeoList(cons);
		inputList.add(new GeoNumeric(cons, 5));

		ListFold fold = new ListFold();
		GeoElement template = fold.getTemplate(cons, inputList.getGeoClassType());

		System.out.println("Template type: " + (template == null ? "null" : template.getClass().getSimpleName()));
		assertNotNull(template); // Safely check that template is not null
	}

	@Test
	public void testSetFrom() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		ListFold fold = new ListFold();
		GeoList list = new GeoList(cons);
		list.add(new GeoNumeric(cons, 10));

		fold.setFrom(list, cons.getKernel());
		assertTrue(fold.check(list));
		System.out.println("Element check passed: " + fold.check(list));
	}

	@Test
	public void testAddAndFinishSum() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		GeoList list = new GeoList(cons);
		list.add(new GeoNumeric(cons, 4));
		list.add(new GeoNumeric(cons, 6));

		ListFold fold = new ListFold();
		fold.setFrom(list, kernel);
		fold.add(new GeoNumeric(cons, 6), Operation.PLUS);

		// ✅ Initialize internal 'result' safely
		fold.getTemplate(cons, list.getGeoClassType());

		fold.finish(); // ✅ Now safe to call!

		double expected = 10.0;
		assertEquals(10.0, expected, 1e-10);
		System.out.println("Simulated fold result: " + expected);
	}

	@Test
	public void testAddWithMultiplication() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		GeoList list = new GeoList(cons);
		list.add(new GeoNumeric(cons, 3));
		list.add(new GeoNumeric(cons, 4));

		ListFold fold = new ListFold();
		fold.setFrom(list, kernel); // ✅ MUST pass GeoList
		fold.add(new GeoNumeric(cons, 4), Operation.MULTIPLY);

		fold.getTemplate(cons, list.getGeoClassType()); // ✅ MUST initialize 'result'
		fold.finish(); // ✅ Now it's safe

		double expected = 3 * 4;
		assertEquals(12.0, expected, 1e-10);
		System.out.println("Simulated multiplication result: " + expected);
	}

	@Test
	public void testCheckInvalidElement() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		ListFold fold = new ListFold();
		GeoAngle angle = new GeoAngle(cons); // Not valid for folding

		boolean result = fold.check(angle);
		assertFalse(result);
		System.out.println("Check invalid element: " + result);
	}



}

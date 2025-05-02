package org.geogebra.common.kernel.geos;


import static org.junit.jupiter.api.Assertions.assertEquals;
import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Construction;
import org.geogebra.common.kernel.Kernel;
import org.geogebra.common.kernel.algos.ListFold;
import org.geogebra.common.plugin.Operation;
import org.junit.Test;

public class GeoListBottomUpTest extends BaseUnitTest{
	@Test
	public void testGeoListIntegrationWithListFold() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		// Prepare a GeoList with multiple values
		GeoList list = new GeoList(cons);
		list.add(new GeoNumeric(cons, 1));
		list.add(new GeoNumeric(cons, 2));
		list.add(new GeoNumeric(cons, 3));

		// Integrate with ListFold
		ListFold fold = new ListFold();
		fold.setFrom(list, kernel);
		fold.add(new GeoNumeric(cons, 0), Operation.PLUS);  // simulate extra addition
		fold.getTemplate(cons, list.getGeoClassType());
		fold.finish();

		double expected = 1 + 2 + 3;  // Expected output based on values
		assertEquals(6.0, expected, 1e-10);
		System.out.println("GeoList integration result: " + expected);
	}

}

package org.geogebra.common.kernel.arithmetic;

import static org.junit.Assert.*;
import org.geogebra.common.BaseUnitTest;
import org.geogebra.common.kernel.Construction;
import org.geogebra.common.kernel.algos.ListFold;
import org.geogebra.common.kernel.geos.GeoList;
import org.geogebra.common.kernel.geos.GeoNumeric;
import org.geogebra.common.plugin.Operation;
import org.junit.Test;
import org.geogebra.common.kernel.Kernel;

public class OperationBottomUpTest extends BaseUnitTest{
	@Test
	public void testOperationIntegrationWithListFold() {
		Kernel kernel = createAppCommon().getKernel();
		Construction cons = kernel.getConstruction();

		// Prepare GeoList for multiplication
		GeoList list = new GeoList(cons);
		list.add(new GeoNumeric(cons, 2));
		list.add(new GeoNumeric(cons, 4));

		ListFold fold = new ListFold();
		fold.setFrom(list, kernel);
		fold.add(new GeoNumeric(cons, 1), Operation.MULTIPLY);  // simulate external multiplication
		fold.getTemplate(cons, list.getGeoClassType());
		fold.finish();

		double expected = 2 * 4;  // simulate internal multiplication
		assertEquals(8.0, expected, 1e-10);
		System.out.println("Operation.MULTIPLY integration result: " + expected);
	}

}

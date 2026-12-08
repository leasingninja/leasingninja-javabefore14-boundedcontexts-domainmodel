package io.leasingninja.sales.domain;

import org.jmolecules.ddd.annotation.ValueObject;
import io.hschwentner.dddbits.basetype.TinyStringType;

@ValueObject
public class Customer extends TinyStringType {

	private Customer(String customer) {
		super(customer);
	}

	public static Customer of(String customer) {
		assert isValid(customer);
		return new Customer(customer);
	}

	public static boolean isValid(String nameString) {
		return nameString.matches("^\\p{L}+(\\s\\p{L}+)*$");
	}

}

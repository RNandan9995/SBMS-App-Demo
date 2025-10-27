package com.nandan.first;

public class PetroEngine implements IEngine {
	@Override
	public int start() {
		System.out.println("Petrol Engine Started...");
		return 1;
	}

}

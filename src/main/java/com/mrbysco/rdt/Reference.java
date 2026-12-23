package com.mrbysco.rdt;

import net.minecraft.resources.Identifier;

public class Reference {
	public static final String MOD_ID = "randomdecorativethings";

	public static Identifier modLoc(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

package com.mrbysco.rdt;

import com.mojang.logging.LogUtils;
import com.mrbysco.rdt.init.RandomRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;

public class RandomDecorativeThings implements ModInitializer {
	public static final Logger LOGGER = LogUtils.getLogger();

	@Override
	public void onInitialize() {
		RandomRegistry.init();
	}
}

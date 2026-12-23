package com.mrbysco.rdt;

import com.mojang.logging.LogUtils;
import com.mrbysco.rdt.init.RandomRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(Reference.MOD_ID)
public class RandomDecorativeThings {
	public static final Logger LOGGER = LogUtils.getLogger();

	public RandomDecorativeThings(IEventBus eventBus) {
		RandomRegistry.BLOCKS.register(eventBus);
		RandomRegistry.ITEMS.register(eventBus);
		RandomRegistry.CREATIVE_MODE_TABS.register(eventBus);
	}
}
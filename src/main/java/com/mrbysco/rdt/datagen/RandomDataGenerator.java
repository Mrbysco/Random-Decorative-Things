package com.mrbysco.rdt.datagen;

import com.mrbysco.rdt.datagen.client.RDTLanguageProvider;
import com.mrbysco.rdt.datagen.client.RDTModelProvider;
import com.mrbysco.rdt.datagen.server.RDTBlockTagsProvider;
import com.mrbysco.rdt.datagen.server.RDTItemTagsProvider;
import com.mrbysco.rdt.datagen.server.RDTLootProvider;
import com.mrbysco.rdt.datagen.server.RDTRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class RandomDataGenerator {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(new LootTableProvider.SubProviderEntry(RDTLootProvider.RandomBlocks::new, LootContextParamSets.BLOCK));
		event.recipe(RDTRecipeProvider::new);
	}
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {

		event.createProvider(RDTBlockTagsProvider::new);
		event.createProvider(RDTItemTagsProvider::new);

		event.createProvider(RDTLanguageProvider::new);
		event.createProvider(RDTModelProvider::new);
	}
}

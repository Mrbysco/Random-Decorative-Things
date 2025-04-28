package com.mrbysco.rdt.datagen;

import com.mrbysco.rdt.datagen.client.RDTBlockStateProvider;
import com.mrbysco.rdt.datagen.client.RDTItemModelProvider;
import com.mrbysco.rdt.datagen.client.RDTLanguageProvider;
import com.mrbysco.rdt.datagen.server.RDTBlockTagsProvider;
import com.mrbysco.rdt.datagen.server.RDTItemTagsProvider;
import com.mrbysco.rdt.datagen.server.RDTLootProvider;
import com.mrbysco.rdt.datagen.server.RDTRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class RandomDataGenerator {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		ExistingFileHelper helper = event.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		if (event.includeServer()) {
			generator.addProvider(event.includeServer(), new RDTLootProvider(packOutput, lookupProvider));
			generator.addProvider(event.includeServer(), new RDTRecipeProvider(packOutput, lookupProvider));

			RDTBlockTagsProvider blockTags = new RDTBlockTagsProvider(packOutput, lookupProvider, helper);
			generator.addProvider(true, blockTags);
			generator.addProvider(true, new RDTItemTagsProvider(packOutput, lookupProvider, blockTags, helper));
		}
		if (event.includeClient()) {
			generator.addProvider(event.includeClient(), new RDTLanguageProvider(packOutput));
			generator.addProvider(event.includeClient(), new RDTBlockStateProvider(packOutput, helper));
			generator.addProvider(event.includeClient(), new RDTItemModelProvider(packOutput, helper));
		}
	}
}

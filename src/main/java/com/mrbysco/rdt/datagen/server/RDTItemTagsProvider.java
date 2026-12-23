package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.Tags.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class RDTItemTagsProvider extends ItemTagsProvider {

	public RDTItemTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider) {
		super(output, lookupProvider, Reference.MOD_ID);
	}

	@Override
	protected void addTags(Provider provider) {
		this.tag(Items.BOOKSHELVES).add(
				RandomRegistry.OAK_BOOKSHELF.asItem(),
				RandomRegistry.ACACIA_BOOKSHELF.asItem(),
				RandomRegistry.BIRCH_BOOKSHELF.asItem(),
				RandomRegistry.DARK_OAK_BOOKSHELF.asItem(),
				RandomRegistry.JUNGLE_BOOKSHELF.asItem(),
				RandomRegistry.SPRUCE_BOOKSHELF.asItem(),
				RandomRegistry.MANGROVE_BOOKSHELF.asItem()
		);
	}
}

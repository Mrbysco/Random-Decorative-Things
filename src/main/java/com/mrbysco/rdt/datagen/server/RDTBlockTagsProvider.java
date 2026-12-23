package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class RDTBlockTagsProvider extends BlockTagsProvider {

	public RDTBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, Reference.MOD_ID);
	}

	@Override
	protected void addTags(Provider provider) {
		this.tag(Tags.Blocks.BOOKSHELVES).add(
				RandomRegistry.OAK_BOOKSHELF.value(),
				RandomRegistry.SPRUCE_BOOKSHELF.value(),
				RandomRegistry.BIRCH_BOOKSHELF.value(),
				RandomRegistry.JUNGLE_BOOKSHELF.value(),
				RandomRegistry.ACACIA_BOOKSHELF.value(),
				RandomRegistry.DARK_OAK_BOOKSHELF.value(),
				RandomRegistry.MANGROVE_BOOKSHELF.value(),
				RandomRegistry.CHERRY_BOOKSHELF.value()
		);
	}
}

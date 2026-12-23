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
		this.tag(Tags.BlockItems.BOOKSHELVES.block()).add(
				RandomRegistry.OAK_BOOKSHELF.key(),
				RandomRegistry.SPRUCE_BOOKSHELF.key(),
				RandomRegistry.BIRCH_BOOKSHELF.key(),
				RandomRegistry.JUNGLE_BOOKSHELF.key(),
				RandomRegistry.ACACIA_BOOKSHELF.key(),
				RandomRegistry.DARK_OAK_BOOKSHELF.key(),
				RandomRegistry.MANGROVE_BOOKSHELF.key(),
				RandomRegistry.CHERRY_BOOKSHELF.key()
		);
	}
}

package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.Tags.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class RDTItemTagsProvider extends ItemTagsProvider {

	public RDTItemTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider) {
		super(output, lookupProvider, Reference.MOD_ID);
	}

	@Override
	protected void addTags(Provider provider) {
		this.tag(Tags.BlockItems.BOOKSHELVES.item()).add(
				RandomRegistry.OAK_BOOKSHELF_ITEM.key(),
				RandomRegistry.SPRUCE_BOOKSHELF_ITEM.key(),
				RandomRegistry.BIRCH_BOOKSHELF_ITEM.key(),
				RandomRegistry.JUNGLE_BOOKSHELF_ITEM.key(),
				RandomRegistry.ACACIA_BOOKSHELF_ITEM.key(),
				RandomRegistry.DARK_OAK_BOOKSHELF_ITEM.key(),
				RandomRegistry.MANGROVE_BOOKSHELF_ITEM.key(),
				RandomRegistry.CHERRY_BOOKSHELF_ITEM.key()
		);
	}
}

package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;

public class RDTLootProvider {

	public static class RandomBlocks extends BlockLootSubProvider {

		public RandomBlocks(Context context) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		protected void generate() {
			dropSelf(RandomRegistry.LAWNMOWER.get());
			dropSelf(RandomRegistry.TOY_CASTLE.get());
			dropSelf(RandomRegistry.OAK_CRATE.get());
			dropSelf(RandomRegistry.SPRUCE_CRATE.get());
			dropSelf(RandomRegistry.BIRCH_CRATE.get());
			dropSelf(RandomRegistry.JUNGLE_CRATE.get());
			dropSelf(RandomRegistry.ACACIA_CRATE.get());
			dropSelf(RandomRegistry.DARK_OAK_CRATE.get());
			dropSelf(RandomRegistry.MANGROVE_CRATE.get());
			dropSelf(RandomRegistry.CHERRY_CRATE.get());
			dropSelf(RandomRegistry.OAK_BARREL.get());
			dropSelf(RandomRegistry.SPRUCE_BARREL.get());
			dropSelf(RandomRegistry.BIRCH_BARREL.get());
			dropSelf(RandomRegistry.JUNGLE_BARREL.get());
			dropSelf(RandomRegistry.ACACIA_BARREL.get());
			dropSelf(RandomRegistry.DARK_OAK_BARREL.get());
			dropSelf(RandomRegistry.MANGROVE_BARREL.get());
			dropSelf(RandomRegistry.CHERRY_BARREL.get());
			add(RandomRegistry.OAK_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.SPRUCE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.BIRCH_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.JUNGLE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.ACACIA_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.DARK_OAK_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.MANGROVE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			add(RandomRegistry.CHERRY_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ContextIntProviders.exactly(3)));
			dropSelf(RandomRegistry.STRAWBERRY_CAKE.get());
			dropSelf(RandomRegistry.RED_PLUMBER.get());
			dropSelf(RandomRegistry.GREEN_PLUMBER.get());
			dropSelf(RandomRegistry.VILLAGE_HUT_2.get());
			dropSelf(RandomRegistry.VILLAGE_BLACKSMITH.get());
			dropSelf(RandomRegistry.VILLAGE_BUTCHER.get());
		}

		@Override
		protected Iterable<Block> getKnownBlocks() {
			return (Iterable<Block>) RandomRegistry.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
		}
	}
}

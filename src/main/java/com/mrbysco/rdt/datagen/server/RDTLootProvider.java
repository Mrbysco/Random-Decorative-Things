package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.WritableRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class RDTLootProvider extends LootTableProvider {

	public RDTLootProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
		super(packOutput, Set.of(), List.of(
				new SubProviderEntry(RandomBlocks::new, LootContextParamSets.BLOCK)
		), lookupProvider);
	}

	@Override
	protected void validate(WritableRegistry<LootTable> writableregistry, ValidationContext validationcontext, ProblemReporter.Collector problemreporter$collector) {
		super.validate(writableregistry, validationcontext, problemreporter$collector);
	}

	private static class RandomBlocks extends BlockLootSubProvider {

		protected RandomBlocks(HolderLookup.Provider provider) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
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
			add(RandomRegistry.OAK_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.SPRUCE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.BIRCH_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.JUNGLE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.ACACIA_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.DARK_OAK_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.MANGROVE_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
			add(RandomRegistry.CHERRY_BOOKSHELF.get(), (bookshelf) -> createSingleItemTableWithSilkTouch(bookshelf, Items.BOOK, ConstantValue.exactly(3)));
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

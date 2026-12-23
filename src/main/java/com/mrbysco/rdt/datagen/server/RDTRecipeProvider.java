package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class RDTRecipeProvider extends RecipeProvider {
	public RDTRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
		super(recipeOutput, advancementOutput);
	}

	@Override
	protected void buildRecipes() {
		createBarrel(output, RandomRegistry.ACACIA_BARREL.get(), Blocks.ACACIA_PLANKS, Blocks.ACACIA_SLAB);
		createBarrel(output, RandomRegistry.BIRCH_BARREL.get(), Blocks.BIRCH_PLANKS, Blocks.BIRCH_SLAB);
		createBarrel(output, RandomRegistry.DARK_OAK_BARREL.get(), Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_SLAB);
		createBarrel(output, RandomRegistry.JUNGLE_BARREL.get(), Blocks.JUNGLE_PLANKS, Blocks.JUNGLE_SLAB);
		createBarrel(output, RandomRegistry.OAK_BARREL.get(), Blocks.OAK_PLANKS, Blocks.OAK_SLAB);
		createBarrel(output, RandomRegistry.SPRUCE_BARREL.get(), Blocks.SPRUCE_PLANKS, Blocks.SPRUCE_SLAB);
		createBarrel(output, RandomRegistry.MANGROVE_BARREL.get(), Blocks.MANGROVE_PLANKS, Blocks.MANGROVE_SLAB);
		createBarrel(output, RandomRegistry.CHERRY_BARREL.get(), Blocks.CHERRY_PLANKS, Blocks.CHERRY_SLAB);

		createCrate(output, RandomRegistry.ACACIA_CRATE.get(), Blocks.ACACIA_PLANKS, Blocks.ACACIA_SLAB);
		createCrate(output, RandomRegistry.BIRCH_CRATE.get(), Blocks.BIRCH_PLANKS, Blocks.BIRCH_SLAB);
		createCrate(output, RandomRegistry.DARK_OAK_CRATE.get(), Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_SLAB);
		createCrate(output, RandomRegistry.JUNGLE_CRATE.get(), Blocks.JUNGLE_PLANKS, Blocks.JUNGLE_SLAB);
		createCrate(output, RandomRegistry.OAK_CRATE.get(), Blocks.OAK_PLANKS, Blocks.OAK_SLAB);
		createCrate(output, RandomRegistry.SPRUCE_CRATE.get(), Blocks.SPRUCE_PLANKS, Blocks.SPRUCE_SLAB);
		createCrate(output, RandomRegistry.MANGROVE_CRATE.get(), Blocks.MANGROVE_PLANKS, Blocks.MANGROVE_SLAB);
		createCrate(output, RandomRegistry.CHERRY_CRATE.get(), Blocks.CHERRY_PLANKS, Blocks.CHERRY_SLAB);

		shaped(RecipeCategory.DECORATIONS, RandomRegistry.OAK_BOOKSHELF.get())
				.pattern("B")
				.define('B', Blocks.BOOKSHELF)
				.unlockedBy("has_bookshelf", has(Blocks.BOOKSHELF))
				.save(output);
		createBookshelf(output, RandomRegistry.ACACIA_BOOKSHELF.get(), Blocks.ACACIA_PLANKS);
		createBookshelf(output, RandomRegistry.BIRCH_BOOKSHELF.get(), Blocks.BIRCH_PLANKS);
		createBookshelf(output, RandomRegistry.DARK_OAK_BOOKSHELF.get(), Blocks.DARK_OAK_PLANKS);
		createBookshelf(output, RandomRegistry.JUNGLE_BOOKSHELF.get(), Blocks.JUNGLE_PLANKS);
		createBookshelf(output, RandomRegistry.SPRUCE_BOOKSHELF.get(), Blocks.SPRUCE_PLANKS);
		createBookshelf(output, RandomRegistry.MANGROVE_BOOKSHELF.get(), Blocks.MANGROVE_PLANKS);


		shaped(RecipeCategory.DECORATIONS, RandomRegistry.GREEN_PLUMBER.get())
				.pattern("GG ")
				.pattern("WBW")
				.pattern("WWM")
				.define('G', Blocks.DYED_TERRACOTTA.green())
				.define('W', Blocks.DYED_TERRACOTTA.white())
				.define('B', Blocks.DYED_TERRACOTTA.lightBlue())
				.define('M', Blocks.DYED_TERRACOTTA.gray())
				.unlockedBy("has_green_terracotta", has(Blocks.DYED_TERRACOTTA.green()))
				.save(output);
		shaped(RecipeCategory.DECORATIONS, RandomRegistry.RED_PLUMBER.get())
				.pattern("RR ")
				.pattern("WBW")
				.pattern("WWM")
				.define('R', Blocks.DYED_TERRACOTTA.red())
				.define('W', Blocks.DYED_TERRACOTTA.white())
				.define('B', Blocks.DYED_TERRACOTTA.lightBlue())
				.define('M', Blocks.DYED_TERRACOTTA.gray())
				.unlockedBy("has_red_terracotta", has(Blocks.DYED_TERRACOTTA.red()))
				.save(output);

		shaped(RecipeCategory.DECORATIONS, RandomRegistry.LAWNMOWER.get())
				.pattern("  B")
				.pattern("RGR")
				.pattern("WRW")
				.define('B', Blocks.WOOL.black())
				.define('R', Blocks.DYED_TERRACOTTA.red())
				.define('G', Blocks.DYED_TERRACOTTA.gray())
				.define('W', Blocks.DYED_TERRACOTTA.white())
				.unlockedBy("has_black_wool", has(Blocks.WOOL.black()))
				.save(output);

		shaped(RecipeCategory.DECORATIONS, RandomRegistry.STRAWBERRY_CAKE.get())
				.pattern(" R ")
				.pattern("WWW")
				.pattern("OOO")
				.define('R', Blocks.DYED_TERRACOTTA.red())
				.define('W', Blocks.DYED_TERRACOTTA.white())
				.define('O', Blocks.DYED_TERRACOTTA.orange())
				.unlockedBy("has_red_terracotta", has(Blocks.DYED_TERRACOTTA.red()))
				.save(output);

		shaped(RecipeCategory.DECORATIONS, RandomRegistry.TOY_CASTLE.get())
				.pattern("RRR")
				.pattern("GGG")
				.pattern("GYG")
				.define('R', Blocks.WOOL.red())
				.define('G', Blocks.WOOL.lightGray())
				.define('Y', Blocks.WOOL.yellow())
				.unlockedBy("has_red_wool", has(Blocks.WOOL.red()))
				.save(output);

		shaped(RecipeCategory.DECORATIONS, RandomRegistry.VILLAGE_BLACKSMITH.get())
				.pattern("SSS")
				.pattern("SSP")
				.pattern("SSS")
				.define('S', Blocks.STONE)
				.define('P', Blocks.OAK_PLANKS)
				.unlockedBy("has_stone", has(Blocks.STONE))
				.save(output);
		shaped(RecipeCategory.DECORATIONS, RandomRegistry.VILLAGE_BUTCHER.get())
				.pattern("PPP")
				.pattern("PPP")
				.pattern("SSS")
				.define('P', Blocks.OAK_PLANKS)
				.define('S', Blocks.STONE)
				.unlockedBy("has_oak_planks", has(Blocks.OAK_PLANKS))
				.save(output);
		shaped(RecipeCategory.DECORATIONS, RandomRegistry.VILLAGE_HUT_2.get())
				.pattern("PPP")
				.pattern("SPS")
				.pattern("SSS")
				.define('P', Blocks.OAK_PLANKS)
				.define('S', Blocks.STONE)
				.unlockedBy("has_oak_planks", has(Blocks.OAK_PLANKS))
				.save(output);
	}

	private void createBarrel(RecipeOutput output, ItemLike result, ItemLike planks, ItemLike slab) {
		shaped(RecipeCategory.DECORATIONS, result)
				.pattern("BSB")
				.pattern("BXB")
				.pattern("BSB")
				.define('B', planks)
				.define('S', slab)
				.define('X', Items.STICK)
				.unlockedBy("has_planks", has(planks))
				.unlockedBy("has_slab", has(slab))
				.unlockedBy("has_stick", has(Items.STICK))
				.save(output);
	}

	private void createCrate(RecipeOutput output, ItemLike result, ItemLike planks, ItemLike slab) {
		shaped(RecipeCategory.DECORATIONS, result)
				.pattern("BSB")
				.pattern("S S")
				.pattern("BSB")
				.define('B', planks)
				.define('S', slab)
				.unlockedBy("has_planks", has(planks))
				.unlockedBy("has_slab", has(slab))
				.save(output);
	}

	private void createBookshelf(RecipeOutput output, ItemLike result, ItemLike planks) {
		shaped(RecipeCategory.DECORATIONS, result)
				.pattern("WWW")
				.pattern("BBB")
				.pattern("WWW")
				.define('B', Items.BOOK)
				.define('W', planks)
				.unlockedBy("has_book", has(Items.BOOK))
				.unlockedBy("has_planks", has(planks))
				.save(output);
	}
}

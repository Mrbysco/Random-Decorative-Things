package com.mrbysco.rdt.datagen.client;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.blocks.BarrelBlock;
import com.mrbysco.rdt.blocks.BookshelfBlock;
import com.mrbysco.rdt.blocks.CrateBlock;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class RDTBlockStateProvider extends BlockStateProvider {

	public RDTBlockStateProvider(PackOutput packOutput, ExistingFileHelper helper) {
		super(packOutput, Reference.MOD_ID, helper);
	}

	@Override
	protected void registerStatesAndModels() {
		buildBarrel(RandomRegistry.OAK_BARREL, "vertical_oak");
		buildBarrel(RandomRegistry.SPRUCE_BARREL, "vertical_spruce");
		buildBarrel(RandomRegistry.BIRCH_BARREL, "vertical_birch");
		buildBarrel(RandomRegistry.JUNGLE_BARREL, "vertical_jungle");
		buildBarrel(RandomRegistry.ACACIA_BARREL, "vertical_acacia");
		buildBarrel(RandomRegistry.DARK_OAK_BARREL, "vertical_dark_oak");
		buildBarrel(RandomRegistry.MANGROVE_BARREL, "vertical_mangrove");
		buildBarrel(RandomRegistry.CHERRY_BARREL, "vertical_cherry");

		buildBookshelf(RandomRegistry.OAK_BOOKSHELF, "oak_planks");
		buildBookshelf(RandomRegistry.SPRUCE_BOOKSHELF, "spruce_planks");
		buildBookshelf(RandomRegistry.BIRCH_BOOKSHELF, "birch_planks");
		buildBookshelf(RandomRegistry.JUNGLE_BOOKSHELF, "jungle_planks");
		buildBookshelf(RandomRegistry.ACACIA_BOOKSHELF, "acacia_planks");
		buildBookshelf(RandomRegistry.DARK_OAK_BOOKSHELF, "dark_oak_planks");
		buildBookshelf(RandomRegistry.MANGROVE_BOOKSHELF, "mangrove_planks");
		buildBookshelf(RandomRegistry.CHERRY_BOOKSHELF, "cherry_planks");

		buildCrate(RandomRegistry.OAK_CRATE, "oak_planks");
		buildCrate(RandomRegistry.SPRUCE_CRATE, "spruce_planks");
		buildCrate(RandomRegistry.BIRCH_CRATE, "birch_planks");
		buildCrate(RandomRegistry.JUNGLE_CRATE, "jungle_planks");
		buildCrate(RandomRegistry.ACACIA_CRATE, "acacia_planks");
		buildCrate(RandomRegistry.DARK_OAK_CRATE, "dark_oak_planks");
		buildCrate(RandomRegistry.MANGROVE_CRATE, "mangrove_planks");
		buildCrate(RandomRegistry.CHERRY_CRATE, "cherry_planks");
	}

	protected void buildBarrel(DeferredBlock<BarrelBlock> registryObject, String texturePath) {
		ResourceLocation blockID = registryObject.getId();
		ModelFile model;
		if (blockID.getPath().equals("oak_barrel")) {
			model = models().getExistingFile(modLoc("block/oak_barrel"));
		} else {
			model = models().withExistingParent(blockID.getPath(), modLoc("block/oak_barrel"))
					.texture("particle", "block/" + texturePath)
					.texture("texture", "block/" + texturePath);
		}
		getVariantBuilder(registryObject.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
	}

	protected void buildBookshelf(DeferredBlock<BookshelfBlock> registryObject, String texturePath) {
		ResourceLocation blockID = registryObject.getId();
		ModelFile model;
		if (blockID.getPath().equals("oak_bookshelf")) {
			model = models().getExistingFile(modLoc("block/oak_bookshelf"));
		} else {
			model = models().withExistingParent(blockID.getPath(), modLoc("block/oak_bookshelf"))
					.texture("particle", "minecraft:block/" + texturePath)
					.texture("planks", "minecraft:block/" + texturePath);
		}
		getVariantBuilder(registryObject.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
	}

	protected void buildCrate(DeferredBlock<CrateBlock> registryObject, String texturePath) {
		ResourceLocation blockID = registryObject.getId();
		ModelFile model;
		if (blockID.getPath().equals("oak_crate")) {
			model = models().getExistingFile(modLoc("block/oak_crate"));
		} else {
			model = models().withExistingParent(blockID.getPath(), modLoc("block/oak_crate"))
					.texture("particle", "minecraft:block/" + texturePath)
					.texture("texture", "minecraft:block/" + texturePath);
		}
		getVariantBuilder(registryObject.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());
	}
}

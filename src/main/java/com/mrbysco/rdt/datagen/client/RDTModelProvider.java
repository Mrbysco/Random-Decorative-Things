package com.mrbysco.rdt.datagen.client;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.blocks.BarrelBlock;
import com.mrbysco.rdt.blocks.CrateBlock;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;

public class RDTModelProvider extends ModelProvider {

	public RDTModelProvider(PackOutput packOutput) {
		super(packOutput, Reference.MOD_ID);
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		buildBarrel(blockModels, RandomRegistry.OAK_BARREL, "vertical_oak");
		buildBarrel(blockModels, RandomRegistry.SPRUCE_BARREL, "vertical_spruce");
		buildBarrel(blockModels, RandomRegistry.BIRCH_BARREL, "vertical_birch");
		buildBarrel(blockModels, RandomRegistry.JUNGLE_BARREL, "vertical_jungle");
		buildBarrel(blockModels, RandomRegistry.ACACIA_BARREL, "vertical_acacia");
		buildBarrel(blockModels, RandomRegistry.DARK_OAK_BARREL, "vertical_dark_oak");
		buildBarrel(blockModels, RandomRegistry.MANGROVE_BARREL, "vertical_mangrove");
		buildBarrel(blockModels, RandomRegistry.CHERRY_BARREL, "vertical_cherry");

		buildBookshelf(blockModels, RandomRegistry.OAK_BOOKSHELF, "oak_planks");
		buildBookshelf(blockModels, RandomRegistry.SPRUCE_BOOKSHELF, "spruce_planks");
		buildBookshelf(blockModels, RandomRegistry.BIRCH_BOOKSHELF, "birch_planks");
		buildBookshelf(blockModels, RandomRegistry.JUNGLE_BOOKSHELF, "jungle_planks");
		buildBookshelf(blockModels, RandomRegistry.ACACIA_BOOKSHELF, "acacia_planks");
		buildBookshelf(blockModels, RandomRegistry.DARK_OAK_BOOKSHELF, "dark_oak_planks");
		buildBookshelf(blockModels, RandomRegistry.MANGROVE_BOOKSHELF, "mangrove_planks");
		buildBookshelf(blockModels, RandomRegistry.CHERRY_BOOKSHELF, "cherry_planks");

		buildCrate(blockModels, RandomRegistry.OAK_CRATE, "oak_planks");
		buildCrate(blockModels, RandomRegistry.SPRUCE_CRATE, "spruce_planks");
		buildCrate(blockModels, RandomRegistry.BIRCH_CRATE, "birch_planks");
		buildCrate(blockModels, RandomRegistry.JUNGLE_CRATE, "jungle_planks");
		buildCrate(blockModels, RandomRegistry.ACACIA_CRATE, "acacia_planks");
		buildCrate(blockModels, RandomRegistry.DARK_OAK_CRATE, "dark_oak_planks");
		buildCrate(blockModels, RandomRegistry.MANGROVE_CRATE, "mangrove_planks");
		buildCrate(blockModels, RandomRegistry.CHERRY_CRATE, "cherry_planks");

		blockModels.createNonTemplateModelBlock(RandomRegistry.STRAWBERRY_CAKE.get());

		buildRotatable(blockModels, RandomRegistry.LAWNMOWER);
		buildRotatable(blockModels, RandomRegistry.TOY_CASTLE);
		buildRotatable(blockModels, RandomRegistry.GREEN_PLUMBER);
		buildRotatable(blockModels, RandomRegistry.RED_PLUMBER);
		buildRotatable(blockModels, RandomRegistry.VILLAGE_HUT_2);
		buildRotatable(blockModels, RandomRegistry.VILLAGE_BLACKSMITH);
		buildRotatable(blockModels, RandomRegistry.VILLAGE_BUTCHER);
	}

	private static final ModelTemplate BARREL_TEMPLATE = ModelTemplates.create("randomdecorativethings:oak_barrel", TextureSlot.TEXTURE, TextureSlot.PARTICLE);
	private static final ModelTemplate BOOKSHELF_TEMPLATE = ModelTemplates.create("randomdecorativethings:oak_bookshelf", TextureSlot.TEXTURE, TextureSlot.PARTICLE);
	private static final ModelTemplate CRATE_TEMPLATE = ModelTemplates.create("randomdecorativethings:oak_crate", TextureSlot.TEXTURE, TextureSlot.PARTICLE);

	protected void buildBarrel(BlockModelGenerators blockModels, DeferredBlock<BarrelBlock> deferredBlock, String texturePath) {
		Identifier blockID = deferredBlock.getId();
		if (blockID.getPath().equals("oak_barrel")) {
			blockModels.createNonTemplateModelBlock(deferredBlock.get());
		} else {
			Material material = new Material(modLocation("block/" + texturePath));
			TextureMapping mapping = TextureMapping.defaultTexture(material);
			mapping.put(TextureSlot.PARTICLE, material);

			Identifier modelId = BARREL_TEMPLATE.create(deferredBlock.get(), mapping, blockModels.modelOutput);
			MultiVariant barrel = BlockModelGenerators.plainVariant(modelId);

			blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(deferredBlock.get(), barrel));
			blockModels.registerSimpleItemModel(deferredBlock.asItem(), modelId);
		}
	}

	protected void buildBookshelf(BlockModelGenerators blockModels, DeferredBlock<Block> deferredBlock, String texturePath) {
		Identifier blockID = deferredBlock.getId();
		if (blockID.getPath().equals("oak_bookshelf")) {
			blockModels.createNonTemplateModelBlock(deferredBlock.get());
		} else {
			Material material = new Material(mcLocation("block/" + texturePath));
			TextureMapping mapping = TextureMapping.defaultTexture(material);
			mapping.put(TextureSlot.PARTICLE, material);

			Identifier modelId = BOOKSHELF_TEMPLATE.create(deferredBlock.get(), mapping, blockModels.modelOutput);
			MultiVariant bookshelf = BlockModelGenerators.plainVariant(modelId);

			blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(deferredBlock.get(), bookshelf));
			blockModels.registerSimpleItemModel(deferredBlock.asItem(), modelId);
		}
	}

	protected void buildCrate(BlockModelGenerators blockModels, DeferredBlock<CrateBlock> deferredBlock, String texturePath) {
		Identifier blockID = deferredBlock.getId();
		if (blockID.getPath().equals("oak_crate")) {
			blockModels.createNonTemplateModelBlock(deferredBlock.get());
		} else {
			Material material = new Material(mcLocation("block/" + texturePath));
			TextureMapping mapping = TextureMapping.defaultTexture(material);
			mapping.put(TextureSlot.PARTICLE, material);

			Identifier modelId = CRATE_TEMPLATE.create(deferredBlock.get(), mapping, blockModels.modelOutput);
			MultiVariant crate = BlockModelGenerators.plainVariant(modelId);

			blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(deferredBlock.get(), crate));
			blockModels.registerSimpleItemModel(deferredBlock.asItem(), modelId);
		}
	}

	protected void buildRotatable(BlockModelGenerators blockModels, DeferredBlock<? extends Block> deferredBlock) {
		Identifier modelId = ModelLocationUtils.getModelLocation(deferredBlock.get());
		if (deferredBlock.is(RandomRegistry.VILLAGE_BUTCHER.getKey())) {
			MultiVariant variant = BlockModelGenerators.plainVariant(
					modelId
			);

			blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(deferredBlock.get(), variant)
					.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
			blockModels.registerSimpleTintedItemModel(deferredBlock.get(), modelId, new GrassColorSource());
		} else {
			MultiVariant variant = BlockModelGenerators.plainVariant(
					modelId
			);
			blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(deferredBlock.get(), variant)
					.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
			blockModels.registerSimpleItemModel(deferredBlock.asItem(), modelId);
		}
	}
}

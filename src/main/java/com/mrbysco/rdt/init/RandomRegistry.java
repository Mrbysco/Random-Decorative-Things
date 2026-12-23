package com.mrbysco.rdt.init;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.blocks.BarrelBlock;
import com.mrbysco.rdt.blocks.BookshelfBlock;
import com.mrbysco.rdt.blocks.CrateBlock;
import com.mrbysco.rdt.blocks.GreenPlumberBlock;
import com.mrbysco.rdt.blocks.LawnMowerBlock;
import com.mrbysco.rdt.blocks.RedPlumberBlock;
import com.mrbysco.rdt.blocks.StrawBerryCakeBlock;
import com.mrbysco.rdt.blocks.ToyCastleBlock;
import com.mrbysco.rdt.blocks.villages.BlacksmithVillageBlock;
import com.mrbysco.rdt.blocks.villages.VillageButcherBlock;
import com.mrbysco.rdt.blocks.villages.VillageHut2Block;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class RandomRegistry {
	public static final List<Block> BLOCKS = new ArrayList<>();

	public static final LawnMowerBlock LAWNMOWER = register("lawnmower", LawnMowerBlock::new, Block.Properties.of().mapColor(MapColor.COLOR_RED).destroyTime(1.0F).sound(SoundType.STONE));
	public static final ToyCastleBlock TOY_CASTLE = register("toy_castle", ToyCastleBlock::new, Block.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).destroyTime(1.0F).sound(SoundType.STONE));
	public static final CrateBlock OAK_CRATE = register("oak_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock SPRUCE_CRATE = register("spruce_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock BIRCH_CRATE = register("birch_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock JUNGLE_CRATE = register("jungle_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock ACACIA_CRATE = register("acacia_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock DARK_OAK_CRATE = register("dark_oak_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock MANGROVE_CRATE = register("mangrove_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final CrateBlock CHERRY_CRATE = register("cherry_crate", CrateBlock::new, Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock OAK_BARREL = register("oak_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock SPRUCE_BARREL = register("spruce_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock BIRCH_BARREL = register("birch_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock JUNGLE_BARREL = register("jungle_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock ACACIA_BARREL = register("acacia_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock DARK_OAK_BARREL = register("dark_oak_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock MANGROVE_BARREL = register("mangrove_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BarrelBlock CHERRY_BARREL = register("cherry_barrel", BarrelBlock::new, Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock OAK_BOOKSHELF = register("oak_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock SPRUCE_BOOKSHELF = register("spruce_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock BIRCH_BOOKSHELF = register("birch_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock JUNGLE_BOOKSHELF = register("jungle_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock ACACIA_BOOKSHELF = register("acacia_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock DARK_OAK_BOOKSHELF = register("dark_oak_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock MANGROVE_BOOKSHELF = register("mangrove_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final BookshelfBlock CHERRY_BOOKSHELF = register("cherry_bookshelf", BookshelfBlock::new, Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(SoundType.WOOD));
	public static final StrawBerryCakeBlock STRAWBERRY_CAKE = register("strawberry_cake", StrawBerryCakeBlock::new, Block.Properties.ofFullCopy(Blocks.CAKE).destroyTime(1.0F).sound(SoundType.WOOL));
	public static final RedPlumberBlock RED_PLUMBER = register("red_plumber", RedPlumberBlock::new, Block.Properties.of().mapColor(MapColor.COLOR_RED).destroyTime(1.0F).sound(SoundType.STONE));
	public static final GreenPlumberBlock GREEN_PLUMBER = register("green_plumber", GreenPlumberBlock::new, Block.Properties.of().mapColor(MapColor.COLOR_GREEN).destroyTime(1.0F).sound(SoundType.STONE));
	public static final VillageHut2Block VILLAGE_HUT_2 = register("village_hut_2", VillageHut2Block::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(SoundType.WOOD));
	public static final BlacksmithVillageBlock VILLAGE_BLACKSMITH = register("village_blacksmith", BlacksmithVillageBlock::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(SoundType.WOOD));
	public static final VillageButcherBlock VILLAGE_BUTCHER = register("village_butcher", VillageButcherBlock::new, Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(SoundType.WOOD));

	private static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(Reference.MOD_ID, name);
	}

	/** Registers a block, and its item under the same name. */
	private static <T extends Block> T register(String name, Function<Block.Properties, T> maker, Block.Properties properties) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id(name));
		T block = Registry.register(BuiltInRegistries.BLOCK, key, maker.apply(properties.setId(key)));
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id(name));
		Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
		BLOCKS.add(block);
		return block;
	}

	public static void init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("tab"), FabricCreativeModeTab.builder()
				.icon(() -> new ItemStack(VILLAGE_BUTCHER))
				.title(Component.translatable("itemGroup.randomdecorativethings"))
				.displayItems((displayParameters, output) -> BLOCKS.forEach(output::accept)).build());
	}
}

package com.mrbysco.rdt.init;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.blocks.BarrelBlock;
import com.mrbysco.rdt.blocks.CrateBlock;
import com.mrbysco.rdt.blocks.GreenPlumberBlock;
import com.mrbysco.rdt.blocks.LawnMowerBlock;
import com.mrbysco.rdt.blocks.RedPlumberBlock;
import com.mrbysco.rdt.blocks.StrawBerryCakeBlock;
import com.mrbysco.rdt.blocks.ToyCastleBlock;
import com.mrbysco.rdt.blocks.villages.BlacksmithVillageBlock;
import com.mrbysco.rdt.blocks.villages.VillageButcherBlock;
import com.mrbysco.rdt.blocks.villages.VillageHut2Block;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class RandomRegistry {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Reference.MOD_ID);
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reference.MOD_ID);
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);

	public static final DeferredBlock<LawnMowerBlock> LAWNMOWER = BLOCKS.registerBlock("lawnmower", LawnMowerBlock::new, () -> Block.Properties.of().mapColor(MapColor.COLOR_RED).destroyTime(1.0F).sound(BlockSoundSets.STONE));
	public static final DeferredBlock<ToyCastleBlock> TOY_CASTLE = BLOCKS.registerBlock("toy_castle", ToyCastleBlock::new, () -> Block.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).destroyTime(1.0F).sound(BlockSoundSets.STONE));

	public static final DeferredBlock<CrateBlock> OAK_CRATE = BLOCKS.registerBlock("oak_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> SPRUCE_CRATE = BLOCKS.registerBlock("spruce_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> BIRCH_CRATE = BLOCKS.registerBlock("birch_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> JUNGLE_CRATE = BLOCKS.registerBlock("jungle_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> ACACIA_CRATE = BLOCKS.registerBlock("acacia_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> DARK_OAK_CRATE = BLOCKS.registerBlock("dark_oak_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> MANGROVE_CRATE = BLOCKS.registerBlock("mangrove_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<CrateBlock> CHERRY_CRATE = BLOCKS.registerBlock("cherry_crate", CrateBlock::new, () -> Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.CHERRY_WOOD));

	public static final DeferredBlock<BarrelBlock> OAK_BARREL = BLOCKS.registerBlock("oak_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> SPRUCE_BARREL = BLOCKS.registerBlock("spruce_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> BIRCH_BARREL = BLOCKS.registerBlock("birch_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> JUNGLE_BARREL = BLOCKS.registerBlock("jungle_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> ACACIA_BARREL = BLOCKS.registerBlock("acacia_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> DARK_OAK_BARREL = BLOCKS.registerBlock("dark_oak_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> MANGROVE_BARREL = BLOCKS.registerBlock("mangrove_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BarrelBlock> CHERRY_BARREL = BLOCKS.registerBlock("cherry_barrel", BarrelBlock::new, () -> Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.CHERRY_WOOD));

	public static final DeferredBlock<Block> OAK_BOOKSHELF = BLOCKS.registerSimpleBlock("oak_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> SPRUCE_BOOKSHELF = BLOCKS.registerSimpleBlock("spruce_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> BIRCH_BOOKSHELF = BLOCKS.registerSimpleBlock("birch_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> JUNGLE_BOOKSHELF = BLOCKS.registerSimpleBlock("jungle_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> ACACIA_BOOKSHELF = BLOCKS.registerSimpleBlock("acacia_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> DARK_OAK_BOOKSHELF = BLOCKS.registerSimpleBlock("dark_oak_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> MANGROVE_BOOKSHELF = BLOCKS.registerSimpleBlock("mangrove_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> CHERRY_BOOKSHELF = BLOCKS.registerSimpleBlock("cherry_bookshelf", () -> Block.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).destroyTime(3.0F).sound(BlockSoundSets.CHERRY_WOOD));

	public static final DeferredBlock<StrawBerryCakeBlock> STRAWBERRY_CAKE = BLOCKS.registerBlock("strawberry_cake", StrawBerryCakeBlock::new, () -> Block.Properties.ofFullCopy(Blocks.CAKE).destroyTime(1.0F).sound(BlockSoundSets.WOOL));
	public static final DeferredBlock<RedPlumberBlock> RED_PLUMBER = BLOCKS.registerBlock("red_plumber", RedPlumberBlock::new, () -> Block.Properties.of().mapColor(MapColor.COLOR_RED).destroyTime(1.0F).sound(BlockSoundSets.STONE));
	public static final DeferredBlock<GreenPlumberBlock> GREEN_PLUMBER = BLOCKS.registerBlock("green_plumber", GreenPlumberBlock::new, () -> Block.Properties.of().mapColor(MapColor.COLOR_GREEN).destroyTime(1.0F).sound(BlockSoundSets.STONE));
	public static final DeferredBlock<VillageHut2Block> VILLAGE_HUT_2 = BLOCKS.registerBlock("village_hut_2", VillageHut2Block::new, () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<BlacksmithVillageBlock> VILLAGE_BLACKSMITH = BLOCKS.registerBlock("village_blacksmith", BlacksmithVillageBlock::new, () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<VillageButcherBlock> VILLAGE_BUTCHER = BLOCKS.registerBlock("village_butcher", VillageButcherBlock::new, () -> Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).destroyTime(1.0F).sound(BlockSoundSets.WOOD));

	public static final DeferredItem<BlockItem> LAWNMOWER_ITEM = ITEMS.registerSimpleBlockItem(LAWNMOWER);
	public static final DeferredItem<BlockItem> TOY_CASTLE_ITEM = ITEMS.registerSimpleBlockItem(TOY_CASTLE);

	public static final DeferredItem<BlockItem> OAK_CRATE_ITEM = ITEMS.registerSimpleBlockItem(OAK_CRATE);
	public static final DeferredItem<BlockItem> SPRUCE_CRATE_ITEM = ITEMS.registerSimpleBlockItem(SPRUCE_CRATE);
	public static final DeferredItem<BlockItem> BIRCH_CRATE_ITEM = ITEMS.registerSimpleBlockItem(BIRCH_CRATE);
	public static final DeferredItem<BlockItem> JUNGLE_CRATE_ITEM = ITEMS.registerSimpleBlockItem(JUNGLE_CRATE);
	public static final DeferredItem<BlockItem> ACACIA_CRATE_ITEM = ITEMS.registerSimpleBlockItem(ACACIA_CRATE);
	public static final DeferredItem<BlockItem> DARK_OAK_CRATE_ITEM = ITEMS.registerSimpleBlockItem(DARK_OAK_CRATE);
	public static final DeferredItem<BlockItem> MANGROVE_CRATE_ITEM = ITEMS.registerSimpleBlockItem(MANGROVE_CRATE);
	public static final DeferredItem<BlockItem> CHERRY_CRATE_ITEM = ITEMS.registerSimpleBlockItem(CHERRY_CRATE);

	public static final DeferredItem<BlockItem> OAK_BARREL_ITEM = ITEMS.registerSimpleBlockItem(OAK_BARREL);
	public static final DeferredItem<BlockItem> SPRUCE_BARREL_ITEM = ITEMS.registerSimpleBlockItem(SPRUCE_BARREL);
	public static final DeferredItem<BlockItem> BIRCH_BARREL_ITEM = ITEMS.registerSimpleBlockItem(BIRCH_BARREL);
	public static final DeferredItem<BlockItem> JUNGLE_BARREL_ITEM = ITEMS.registerSimpleBlockItem(JUNGLE_BARREL);
	public static final DeferredItem<BlockItem> ACACIA_BARREL_ITEM = ITEMS.registerSimpleBlockItem(ACACIA_BARREL);
	public static final DeferredItem<BlockItem> DARK_OAK_BARREL_ITEM = ITEMS.registerSimpleBlockItem(DARK_OAK_BARREL);
	public static final DeferredItem<BlockItem> MANGROVE_BARREL_ITEM = ITEMS.registerSimpleBlockItem(MANGROVE_BARREL);
	public static final DeferredItem<BlockItem> CHERRY_BARREL_ITEM = ITEMS.registerSimpleBlockItem(CHERRY_BARREL);

	public static final DeferredItem<BlockItem> OAK_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(OAK_BOOKSHELF);
	public static final DeferredItem<BlockItem> SPRUCE_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(SPRUCE_BOOKSHELF);
	public static final DeferredItem<BlockItem> BIRCH_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(BIRCH_BOOKSHELF);
	public static final DeferredItem<BlockItem> JUNGLE_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(JUNGLE_BOOKSHELF);
	public static final DeferredItem<BlockItem> ACACIA_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(ACACIA_BOOKSHELF);
	public static final DeferredItem<BlockItem> DARK_OAK_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(DARK_OAK_BOOKSHELF);
	public static final DeferredItem<BlockItem> MANGROVE_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(MANGROVE_BOOKSHELF);
	public static final DeferredItem<BlockItem> CHERRY_BOOKSHELF_ITEM = ITEMS.registerSimpleBlockItem(CHERRY_BOOKSHELF);

	public static final DeferredItem<BlockItem> STRAWBERRY_CAKE_ITEM = ITEMS.registerSimpleBlockItem(STRAWBERRY_CAKE);
	public static final DeferredItem<BlockItem> RED_PLUMBER_ITEM = ITEMS.registerSimpleBlockItem(RED_PLUMBER);
	public static final DeferredItem<BlockItem> GREEN_PLUMBER_ITEM = ITEMS.registerSimpleBlockItem(GREEN_PLUMBER);
	public static final DeferredItem<BlockItem> VILLAGE_HUT_2_ITEM = ITEMS.registerSimpleBlockItem(VILLAGE_HUT_2);
	public static final DeferredItem<BlockItem> VILLAGE_BLACKSMITH_ITEM = ITEMS.registerSimpleBlockItem(VILLAGE_BLACKSMITH);
	public static final DeferredItem<BlockItem> VILLAGE_BUTCHER_ITEM = ITEMS.registerSimpleBlockItem(VILLAGE_BUTCHER);


	public static final Supplier<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("tab", () -> CreativeModeTab.builder().icon(() -> new ItemStack(RandomRegistry.VILLAGE_BUTCHER.get())).withTabsBefore(CreativeModeTabs.SPAWN_EGGS).title(Component.translatable("itemGroup.randomdecorativethings")).displayItems((displayParameters, output) -> {
		List<ItemStack> stacks = RandomRegistry.ITEMS.getEntries().stream().map(reg -> new ItemStack(reg.get())).toList();
		output.acceptAll(stacks);
	}).build());
}
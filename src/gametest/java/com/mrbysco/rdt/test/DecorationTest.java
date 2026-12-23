package com.mrbysco.rdt.test;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.blocks.base.BaseRotatable;
import com.mrbysco.rdt.init.RandomRegistry;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** Places every block the way a player does, breaks it, and takes a picture of all of them. */
public class DecorationTest implements FabricClientGameTest {
	private static final BlockPos SPOT = new BlockPos(0, -60, 0);

	@Override
	public void runTest(ClientGameTestContext context) {
		try (TestSingleplayerContext world = context.worldBuilder().create()) {
			TestServerContext server = world.getServer();
			server.runCommand("gamemode creative @a");
			server.runCommand("time set noon");
			server.runCommand("tp @a 8 -60 14 180 40");
			context.waitTicks(5);
			server.runOnServer(this::data);
			server.runOnServer(this::place);
			server.runOnServer(this::enchanting);
			context.runOnClient(this::names);
			server.runCommand("gamemode spectator @a");
			server.runCommand("tp @a 7.5 -54 13 180 40");
			context.waitTicks(60);
			context.takeScreenshot("decorations");
		}
	}

	private void data(MinecraftServer server) {
		long recipes = server.getRecipeManager().getRecipes().stream().filter(recipe -> recipe.id().identifier().getNamespace().equals(Reference.MOD_ID)).count();
		check(recipes == 31, recipes + " recipes");
		var silkTouch = new ItemStack(Items.NETHERITE_AXE);
		silkTouch.enchant(server.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH), 1);
		for (Block block : RandomRegistry.BLOCKS) {
			List<ItemStack> drops = Block.getDrops(block.defaultBlockState(), server.overworld(), SPOT, null, null, silkTouch);
			check(drops.size() == 1 && drops.getFirst().is(block.asItem()), block + " drops " + drops);
		}
		List<ItemStack> books = Block.getDrops(RandomRegistry.OAK_BOOKSHELF.defaultBlockState(), server.overworld(), SPOT, null, null, new ItemStack(Items.NETHERITE_AXE));
		check(books.size() == 1 && books.getFirst().is(Items.BOOK) && books.getFirst().getCount() == 3, "A bookshelf drops " + books);
	}

	private void place(MinecraftServer server) {
		var player = server.getPlayerList().getPlayers().getFirst();
		var level = server.overworld();
		int count = 0;
		for (Block block : RandomRegistry.BLOCKS) {
			BlockPos at = SPOT.offset(count % 8 * 2, 0, count / 8 * 2);
			count++;
			player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(block));
			player.gameMode.useItemOn(player, level, player.getMainHandItem(), InteractionHand.MAIN_HAND,
					new BlockHitResult(Vec3.atCenterOf(at.below()).add(0, 0.5, 0), Direction.UP, at.below(), false));
			check(level.getBlockState(at).is(block), block + " was not placed");
			if (block instanceof BaseRotatable) {
				check(level.getBlockState(at).getValue(BaseRotatable.FACING) == Direction.SOUTH, block + " does not face the player");
			}
		}
		check(count == 32, count + " blocks");
	}

	private void enchanting(MinecraftServer server) {
		var level = server.overworld();
		BlockPos table = SPOT.offset(20, 0, 0);
		BlockPos offset = EnchantingTableBlock.BOOKSHELF_OFFSETS.getFirst();
		level.setBlockAndUpdate(table, Blocks.ENCHANTING_TABLE.defaultBlockState());
		level.setBlockAndUpdate(table.offset(offset), RandomRegistry.CHERRY_BOOKSHELF.defaultBlockState());
		check(EnchantingTableBlock.isValidBookShelf(level, table, offset), "The bookshelf gives no power");
	}

	private void names(Minecraft client) {
		for (Block block : RandomRegistry.BLOCKS) check(Language.getInstance().has(block.getDescriptionId()), block + " has no name");
	}

	private static void check(boolean holds, String otherwise) {
		if (!holds) throw new AssertionError(otherwise);
	}
}

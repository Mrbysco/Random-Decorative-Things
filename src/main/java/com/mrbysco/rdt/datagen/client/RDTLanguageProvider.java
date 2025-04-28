package com.mrbysco.rdt.datagen.client;

import com.mrbysco.rdt.Reference;
import com.mrbysco.rdt.init.RandomRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class RDTLanguageProvider extends LanguageProvider {
	public RDTLanguageProvider(PackOutput packOutput) {
		super(packOutput, Reference.MOD_ID, "en_us");
	}

	@Override
	protected void addTranslations() {
		add("itemGroup.randomdecorativethings", "Random Decorative Things");

		add(RandomRegistry.LAWNMOWER.get(), "Lawnmower");
		add(RandomRegistry.TOY_CASTLE.get(), "Toy Castle");
		add(RandomRegistry.OAK_CRATE.get(), "Oak Crate");
		add(RandomRegistry.SPRUCE_CRATE.get(), "Spruce Crate");
		add(RandomRegistry.BIRCH_CRATE.get(), "Birch Crate");
		add(RandomRegistry.JUNGLE_CRATE.get(), "Jungle Crate");
		add(RandomRegistry.ACACIA_CRATE.get(), "Acacia Crate");
		add(RandomRegistry.DARK_OAK_CRATE.get(), "Dark Oak Crate");
		add(RandomRegistry.MANGROVE_CRATE.get(), "Mangrove Crate");
		add(RandomRegistry.CHERRY_CRATE.get(), "Cherry Crate");
		add(RandomRegistry.OAK_BARREL.get(), "Oak Barrel");
		add(RandomRegistry.SPRUCE_BARREL.get(), "Spruce Barrel");
		add(RandomRegistry.BIRCH_BARREL.get(), "Birch Barrel");
		add(RandomRegistry.JUNGLE_BARREL.get(), "Jungle Barrel");
		add(RandomRegistry.ACACIA_BARREL.get(), "Acacia Barrel");
		add(RandomRegistry.DARK_OAK_BARREL.get(), "Dark Oak Barrel");
		add(RandomRegistry.MANGROVE_BARREL.get(), "Mangrove Barrel");
		add(RandomRegistry.CHERRY_BARREL.get(), "Cherry Barrel");
		add(RandomRegistry.OAK_BOOKSHELF.get(), "Oak Bookshelf");
		add(RandomRegistry.SPRUCE_BOOKSHELF.get(), "Spruce Bookshelf");
		add(RandomRegistry.BIRCH_BOOKSHELF.get(), "Birch Bookshelf");
		add(RandomRegistry.JUNGLE_BOOKSHELF.get(), "Jungle Bookshelf");
		add(RandomRegistry.ACACIA_BOOKSHELF.get(), "Acacia Bookshelf");
		add(RandomRegistry.DARK_OAK_BOOKSHELF.get(), "Dark Oak Bookshelf");
		add(RandomRegistry.MANGROVE_BOOKSHELF.get(), "Mangrove Bookshelf");
		add(RandomRegistry.CHERRY_BOOKSHELF.get(), "Cherry Bookshelf");
		add(RandomRegistry.STRAWBERRY_CAKE.get(), "Strawberry Cake");
		add(RandomRegistry.RED_PLUMBER.get(), "Red Plumber");
		add(RandomRegistry.GREEN_PLUMBER.get(), "Green Plumber");
		add(RandomRegistry.VILLAGE_HUT_2.get(), "Village Hut 2");
		add(RandomRegistry.VILLAGE_BLACKSMITH.get(), "Village Blacksmith");
		add(RandomRegistry.VILLAGE_BUTCHER.get(), "Village Butcher");
	}
}

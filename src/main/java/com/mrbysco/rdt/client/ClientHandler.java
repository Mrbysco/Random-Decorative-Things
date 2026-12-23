package com.mrbysco.rdt.client;

import com.mrbysco.rdt.init.RandomRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSources;

import java.util.List;

public class ClientHandler implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockColorRegistry.register(List.of(BlockTintSources.grass()), RandomRegistry.VILLAGE_BUTCHER);
	}
}

package com.mrbysco.rdt.datagen.server;

import com.mrbysco.rdt.Reference;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class RDTBlockTagsProvider extends BlockTagsProvider {

	public RDTBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper fileHelper) {
		super(output, lookupProvider, Reference.MOD_ID, fileHelper);
	}

	@Override
	protected void addTags(Provider provider) {

	}
}

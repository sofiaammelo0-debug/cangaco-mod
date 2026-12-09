package com.cangaco;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItemIds {
	public static final ResourceKey<Item> FACAO = create("facao");
	public static final ResourceKey<Item> MILHO = create("milho");
	public static final ResourceKey<Item> SEMENTES_DE_MILHO = create("sementes_de_milho");
	public static final ResourceKey<Item> CUSCUZ = create("cuscuz");
	public static final ResourceKey<Item> CACHACA_BRANCA = create("cachaca_branca");
	public static final ResourceKey<Item> CACHACA_AMBURANA = create("cachaca_amburana");
	public static final ResourceKey<Item> CACHACA_ENVELHECIDA = create("cachaca_envelhecida");

	private ModItemIds() {
	}

	private static ResourceKey<Item> create(String name) {
		return ResourceKey.create(Registries.ITEM, Cangaco.id(name));
	}
}

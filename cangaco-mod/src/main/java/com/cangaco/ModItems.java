package com.cangaco;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;

public final class ModItems {
	public static final Item FACAO = register(
			ModItemIds.FACAO,
			FacaoItem::new,
			new Item.Properties().sword(ToolMaterial.IRON, 3.5f, -2.6f)
	);

	public static final Item MILHO = register(
			ModItemIds.MILHO,
			Item::new,
			new Item.Properties()
	);

	public static final Item SEMENTES_DE_MILHO = register(
			ModItemIds.SEMENTES_DE_MILHO,
			properties -> new BlockItem(ModBlocks.MILHARAL, properties),
			new Item.Properties().useItemDescriptionPrefix()
	);

	public static final Item CUSCUZ = register(
			ModItemIds.CUSCUZ,
			Item::new,
			new Item.Properties().food(new FoodProperties.Builder()
					.nutrition(6)
					.saturationModifier(0.6f)
					.build())
	);

	public static final Item CACHACA_BRANCA = register(
			ModItemIds.CACHACA_BRANCA,
			properties -> new CachacaItem(properties, MobEffects.STRENGTH, 30, 0),
			garrafa()
	);

	public static final Item CACHACA_AMBURANA = register(
			ModItemIds.CACHACA_AMBURANA,
			properties -> new CachacaItem(properties, MobEffects.RESISTANCE, 40, 0),
			garrafa()
	);

	public static final Item CACHACA_ENVELHECIDA = register(
			ModItemIds.CACHACA_ENVELHECIDA,
			properties -> new CachacaItem(properties, MobEffects.STRENGTH, 20, 1, MobEffects.NAUSEA, 8),
			garrafa()
	);

	private ModItems() {
	}

	private static Item.Properties garrafa() {
		return new Item.Properties()
				.stacksTo(16)
				.food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1f).alwaysEdible().build(),
						Consumables.DEFAULT_DRINK)
				.usingConvertsTo(Items.GLASS_BOTTLE);
	}

	private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties properties) {
		Item item = factory.apply(properties.setId(key));
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}

	public static void initialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
			output.accept(FACAO);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
			output.accept(CACHACA_BRANCA);
			output.accept(CACHACA_AMBURANA);
			output.accept(CACHACA_ENVELHECIDA);
		});

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
			output.accept(MILHO);
			output.accept(SEMENTES_DE_MILHO);
			output.accept(CUSCUZ);
		});
	}
}

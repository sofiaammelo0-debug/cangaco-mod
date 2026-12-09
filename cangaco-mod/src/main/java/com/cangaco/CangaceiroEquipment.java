package com.cangaco;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class CangaceiroEquipment {
	private CangaceiroEquipment() {
	}

	public static void register() {
		ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
			if (entity instanceof Mob mob) {
				tirarBandeira(mob);
				level.getServer().execute(() -> tirarBandeira(mob));
			}
		});

		ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
			if (entity.getType() == EntityTypes.RAVAGER) {
				level.getServer().execute(() -> trocarRavagerPorCavalo(level, entity));
			}
		});

		ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
			if (entity.getType() == EntityTypes.VINDICATOR && entity instanceof LivingEntity capanga) {
				if (capanga.getMainHandItem().is(Items.IRON_AXE)) {
					capanga.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.FACAO));
					if (!capanga.isPassenger()) {
						level.getServer().execute(() -> montar(level, capanga));
					}
				}
				return;
			}
			if (entity.getType() != EntityTypes.PILLAGER || !(entity instanceof LivingEntity cangaceiro)) {
				return;
			}

			ItemStack mainHand = cangaceiro.getMainHandItem();
			boolean novo = mainHand.get(DataComponents.ITEM_MODEL) == null;
			if (mainHand.isEmpty()) {
				mainHand = new ItemStack(Items.CROSSBOW);
			}
			if (mainHand.is(Items.CROSSBOW) && mainHand.get(DataComponents.ITEM_MODEL) == null) {
				mainHand.set(DataComponents.ITEM_MODEL, Cangaco.id("arpao"));
				mainHand.set(DataComponents.CUSTOM_NAME, Component.translatable("item.cangaco.arpao"));
			}
			cangaceiro.setItemSlot(EquipmentSlot.MAINHAND, mainHand);

			if (cangaceiro.getOffhandItem().isEmpty()) {
				cangaceiro.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(ModItems.FACAO));
			}

			if (novo && !cangaceiro.isPassenger()) {
				level.getServer().execute(() -> montar(level, cangaceiro));
			}
		});
	}

	private static void tirarBandeira(Mob mob) {
		if (mob.isAlive() && mob.getItemBySlot(EquipmentSlot.HEAD).is(ItemTags.BANNERS)) {
			mob.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
		}
	}

	private static Entity criarCavalo(ServerLevel level, Entity perto) {
		Entity cavalo = EntityTypes.HORSE.spawn(level, perto.blockPosition(), EntitySpawnReason.EVENT);
		if (cavalo == null) {
			return null;
		}
		if (cavalo instanceof LivingEntity animal) {
			animal.setItemSlot(EquipmentSlot.SADDLE, new ItemStack(Items.SADDLE));
		}
		if (cavalo instanceof Mob mob) {
			mob.setPersistenceRequired();
		}
		return cavalo;
	}

	private static void montar(ServerLevel level, LivingEntity cangaceiro) {
		if (!cangaceiro.isAlive() || cangaceiro.isPassenger()) {
			return;
		}
		Entity cavalo = criarCavalo(level, cangaceiro);
		if (cavalo != null) {
			cangaceiro.startRiding(cavalo);
		}
	}

	private static void trocarRavagerPorCavalo(ServerLevel level, Entity ravager) {
		Entity cavaleiro = ravager.getFirstPassenger();
		if (!ravager.isAlive() || cavaleiro == null) {
			return;
		}
		Entity cavalo = criarCavalo(level, ravager);
		if (cavalo == null) {
			return;
		}
		cavaleiro.stopRiding();
		cavaleiro.startRiding(cavalo);
		ravager.discard();
	}
}

package com.cangaco;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CachacaItem extends Item {
	private final Holder<MobEffect> efeito;
	private final int segundos;
	private final int nivel;
	private final Holder<MobEffect> efeitoColateral;
	private final int segundosColateral;

	public CachacaItem(Properties properties, Holder<MobEffect> efeito, int segundos, int nivel) {
		this(properties, efeito, segundos, nivel, null, 0);
	}

	public CachacaItem(Properties properties, Holder<MobEffect> efeito, int segundos, int nivel,
			Holder<MobEffect> efeitoColateral, int segundosColateral) {
		super(properties);
		this.efeito = efeito;
		this.segundos = segundos;
		this.nivel = nivel;
		this.efeitoColateral = efeitoColateral;
		this.segundosColateral = segundosColateral;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
		if (!level.isClientSide()) {
			entity.addEffect(new MobEffectInstance(efeito, segundos * 20, nivel));
			if (efeitoColateral != null) {
				entity.addEffect(new MobEffectInstance(efeitoColateral, segundosColateral * 20, 0));
			}
		}
		return super.finishUsingItem(stack, level, entity);
	}
}

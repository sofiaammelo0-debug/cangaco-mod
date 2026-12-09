package com.cangaco;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class FacaoItem extends Item {
	private static final int SANGRAMENTO_TICKS = 60;

	public FacaoItem(Properties properties) {
		super(properties);
	}

	@Override
	public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		super.hurtEnemy(stack, target, attacker);
		if (!attacker.level().isClientSide()) {
			target.addEffect(new MobEffectInstance(MobEffects.POISON, SANGRAMENTO_TICKS, 0));
		}
	}
}

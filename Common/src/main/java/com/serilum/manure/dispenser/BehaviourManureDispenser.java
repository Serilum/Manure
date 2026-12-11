package com.serilum.manure.dispenser;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class BehaviourManureDispenser implements DispenseItemBehavior {
	protected final Item MANURE;

	public BehaviourManureDispenser(Item itemIn){
		MANURE = itemIn;
	}

	@Override
	@SuppressWarnings("deprecation")
	public @NotNull ItemStack dispense(BlockSource source, @NotNull ItemStack itemstack) {
		Level level = source.getLevel();
		if (level.isClientSide) {
			return itemstack;
		}

		BlockPos pos = source.getPos();
		BlockState state = source.getBlockState();
		Direction facing = state.getValue(DispenserBlock.FACING);
		BlockPos facePos = pos.relative(facing);

		if (BoneMealItem.growCrop(itemstack, level, facePos)) {
			level.levelEvent(LevelEvent.PARTICLES_AND_SOUND_PLANT_GROWTH, facePos, 0);
		}
		
		return itemstack;
	}
}

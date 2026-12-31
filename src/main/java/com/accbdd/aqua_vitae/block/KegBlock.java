package com.accbdd.aqua_vitae.block;

import com.accbdd.aqua_vitae.api.KegType;
import com.accbdd.aqua_vitae.block.entity.FermenterBlockEntity;
import com.accbdd.aqua_vitae.block.entity.KegBlockEntity;
import com.accbdd.aqua_vitae.registry.ModBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class KegBlock extends BaseAgingBlock {

    private final KegType keg;

    public KegBlock(KegType keg) {
        this.keg = keg;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new KegBlockEntity(blockPos, blockState, keg);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (player.isCrouching()) {
            level.setBlock(pos, state.cycle(BlockStateProperties.OPEN), 2);
            level.invalidateCapabilities(pos);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            KegBlockEntity keg = level.getBlockEntity(pos, ModBlockEntities.KEG.get()).orElse(null);
            if (keg.getFluid().isEmpty()) {
                player.displayClientMessage(Component.translatable("tooltip.aqua_vitae.empty"), true);
            } else {
                player.displayClientMessage(keg.getFluid().getHoverName().copy().append(": " + keg.getFluid().getAmount()), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

    }

    public KegType getKeg() {
        return keg;
    }
}

package com.accbdd.aqua_vitae.block;

import com.accbdd.aqua_vitae.block.entity.MashTunBlockEntity;
import com.accbdd.aqua_vitae.datagen.BlockTagGenerator;
import com.accbdd.aqua_vitae.network.FluidSyncPacket;
import com.accbdd.aqua_vitae.registry.ModBlockEntities;
import com.accbdd.aqua_vitae.screen.MashTunMenu;
import com.accbdd.aqua_vitae.util.FluidUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.stream.Stream;

public class MashTunBlock extends BaseEntityBlock {
    public static MapCodec<MashTunBlock> CODEC = simpleCodec((prop) -> new MashTunBlock());
    private final static VoxelShape SHAPE = Stream.of(
            Block.box(0, 3, 0, 16, 14, 16),
            Block.box(0, 0, 12, 4, 3, 16),
            Block.box(12, 0, 12, 16, 3, 16),
            Block.box(0, 0, 0, 4, 3, 4),
            Block.box(12, 0, 0, 16, 3, 4)
    ).reduce(Shapes::or).get();

    public MashTunBlock() {
        super(Properties.ofFullCopy(Blocks.CAULDRON)
                .mapColor(MapColor.TERRACOTTA_PINK)
                .noOcclusion());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.HORIZONTAL_FACING).add(BlockStateProperties.LIT);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(BlockStateProperties.HORIZONTAL_FACING, context.getHorizontalDirection())
                .setValue(BlockStateProperties.LIT, false);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        BlockState below = level.getBlockState(pos.below());
        if (below.is(BlockTagGenerator.HEAT_SOURCES)) {
            level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, true));
        }
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide)
            return ItemInteractionResult.SUCCESS;

        MashTunBlockEntity mashTun = level.getBlockEntity(pos, ModBlockEntities.MASH_TUN.get()).orElse(null);
        if (mashTun == null)
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        if (FluidUtils.handleInteraction(player, hand, stack, mashTun.getFluidHandler())) {
            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            player.getInventory().setChanged();
            return ItemInteractionResult.SUCCESS;
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof MashTunBlockEntity mash) {
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (id, inv, plr) -> new MashTunMenu(id, inv, ContainerLevelAccess.create(level, pos), mash.getItems(), mash.getContainerData()),
                    Component.translatable("block.aqua_vitae.mash_tun")
            ));
            PacketDistributor.sendToPlayer(serverPlayer, new FluidSyncPacket(pos, mash.getFluidHandler().getFluidInTank(0), 0));
            PacketDistributor.sendToPlayer(serverPlayer, new FluidSyncPacket(pos, mash.getFluidHandler().getFluidInTank(1), 1));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (!level.isClientSide) {
            return (lvl, pos, st, blockEntity) -> {
                if (blockEntity instanceof MashTunBlockEntity be) {
                    be.tickServer();
                }
            };
        }
        return null;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(BlockStateProperties.HORIZONTAL_FACING, rotation.rotate(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MashTunBlockEntity(blockPos, blockState);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (level.isClientSide)
            return;

        if (neighborPos.equals(pos.below())) {
            BlockState below = level.getBlockState(neighborPos);
            if (below.is(BlockTagGenerator.HEAT_SOURCES)) {
                level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, true));
            } else {
                level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, false));
            }
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(BlockStateProperties.LIT)) {
            if (random.nextFloat() < 0.25F) {
                double x = (double)pos.getX() + 0.5 + (random.nextDouble() * 0.4 - 0.2);
                double y = (double)pos.getY() + 1;
                double z = (double)pos.getZ() + 0.5 + (random.nextDouble() * 0.4 - 0.2);
                double motionY = random.nextBoolean() ? 0.015 : 0.005;
                level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0.0, motionY, 0.0);
            }
        }
    }
}

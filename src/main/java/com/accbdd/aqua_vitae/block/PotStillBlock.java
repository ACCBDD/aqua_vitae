package com.accbdd.aqua_vitae.block;

import com.accbdd.aqua_vitae.block.entity.PotStillBlockEntity;
import com.accbdd.aqua_vitae.datagen.BlockTagGenerator;
import com.accbdd.aqua_vitae.registry.ModBlockEntities;
import com.accbdd.aqua_vitae.util.FluidUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PotStillBlock extends BaseEntityBlock {
    public static final MapCodec<PotStillBlock> CODEC = simpleCodec((prop) -> new PotStillBlock());
    public static BooleanProperty TRAY = BooleanProperty.create("tray");

    public PotStillBlock() {
        super(Properties.of()
                .strength(3)
                .explosionResistance(4)
                .sound(SoundType.METAL)
                .noOcclusion());
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = getClickedPos(context);
        return this.defaultBlockState()
                .setValue(BlockStateProperties.HORIZONTAL_FACING, context.getHorizontalDirection().getOpposite())
                .setValue(BlockStateProperties.LIT, isHeated(level.getBlockState(pos.below())))
                .setValue(TRAY, getTrayState(level, pos));
    }

    private static @NotNull BlockPos getClickedPos(BlockPlaceContext context) {
        return context.getClickedPos();
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return state.setValue(TRAY, getTrayState(level, pos));
    }

    private static boolean getTrayState(LevelAccessor level, BlockPos pos) {
        return level.getBlockState(pos.below()).is(BlockTagGenerator.TRAY_HEAT_SOURCES);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.HORIZONTAL_FACING).add(BlockStateProperties.LIT).add(TRAY);
    }

    public boolean isHeated(BlockState below) {
        if (below.is(BlockTagGenerator.HEAT_SOURCES)) {
            if (below.hasProperty(BlockStateProperties.LIT))
                return below.getValue(BlockStateProperties.LIT);
            return true;
        }
        return false;
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (level.isClientSide)
            return;

        if (neighborPos.equals(pos.below())) {
            BlockState below = level.getBlockState(neighborPos);
            level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, isHeated(below)));
        }
    }

    @Override
    public BlockState rotate(BlockState state, LevelAccessor level, BlockPos pos, Rotation direction) {
        return state.setValue(BlockStateProperties.HORIZONTAL_FACING, direction.rotate(state.getValue(BlockStateProperties.HORIZONTAL_FACING)));
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext collisionContext) {
        VoxelShape shape;
        if (state.getValue(BlockStateProperties.HORIZONTAL_FACING) == Direction.WEST || state.getValue(BlockStateProperties.HORIZONTAL_FACING) == Direction.EAST)
            shape = Block.box(4, 0, 1, 12, 12, 15);
        else
            shape = Block.box(1, 0, 4, 15, 12, 12);

        if (state.getValue(TRAY))
            shape = Shapes.or(shape, Block.box(0.0F, -1.0F, 0.0F, 16.0F, 0.0F, 16.0F));

        return shape;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(BlockStateProperties.HORIZONTAL_FACING) == Direction.WEST || state.getValue(BlockStateProperties.HORIZONTAL_FACING) == Direction.EAST)
            return Block.box(4, 0, 1, 12, 12, 15);
        else
            return Block.box(1, 0, 4, 15, 12, 12);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new PotStillBlockEntity(blockPos, blockState);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (!level.isClientSide) {
            return (lvl, pos, st, blockEntity) -> {
                if (blockEntity instanceof PotStillBlockEntity be) {
                    be.tickServer();
                }
            };
        }
        return null;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        PotStillBlockEntity still = level.getBlockEntity(pos, ModBlockEntities.POT_STILL.get()).orElse(null);
        if (FluidUtils.handleInteraction(player, hand, stack, still.getFluidHandler())) {
            level.playSound(null, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            player.getInventory().setChanged();
            return ItemInteractionResult.SUCCESS;
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}

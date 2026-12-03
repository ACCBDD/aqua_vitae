package com.accbdd.aqua_vitae.client.renderer;

import com.accbdd.aqua_vitae.block.entity.PotStillBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

public class PotStillRenderer implements BlockEntityRenderer<PotStillBlockEntity> {

    public PotStillRenderer(BlockEntityRendererProvider.Context context) {

    }

    @Override
    public void render(PotStillBlockEntity still, float partialTick, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, int packedOverlay) {
        FluidStack input = still.getInput();
        FluidStack output = still.getOutput();
        Direction facing = still.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        switch (facing) {
            case WEST -> poseStack.mulPose(Axis.YP.rotationDegrees(270f));
            case NORTH -> poseStack.mulPose(Axis.YP.rotationDegrees(180f));
            case EAST -> poseStack.mulPose(Axis.YP.rotationDegrees(90f));
            default -> poseStack.mulPose(Axis.YP.rotationDegrees(0f));
        }
        poseStack.translate(-0.5, 0.0, -0.5);

        renderFluidTop(poseStack, multiBufferSource, packedLight, packedOverlay, input, 1, 4, 9, 12, 6.99f);
        renderFluidSide(poseStack, multiBufferSource, packedLight, packedOverlay, input, 1, 9, 11.99f, 7);
        renderFluidTop(poseStack, multiBufferSource, packedLight, packedOverlay, output, 10, 5.5f, 15, 10.5f, 4.99f);
        renderFluidSide(poseStack, multiBufferSource, packedLight, packedOverlay, output, 10, 15, 10.49f, 5);


        poseStack.popPose();
    }

    private void renderFluidTop(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, FluidStack fluid, float x, float z, float x2, float z2, float maxHeight) {
        if (fluid.isEmpty())
            return;

        IClientFluidTypeExtensions props = IClientFluidTypeExtensions.of(fluid.getFluid());
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(props.getStillTexture());
        int color = props.getTintColor(fluid);

        float y = Math.max(maxHeight * (fluid.getAmount() / (float) PotStillBlockEntity.CAPACITY), 0.02f) / 16f;
        float u0 = sprite.getU(x / 16f), u1 = sprite.getU(x2 / 16f);
        float v0 = sprite.getV(z / 16f), v1 = sprite.getV(z2 / 16f);

        VertexConsumer vc = buffer.getBuffer(Sheets.translucentCullBlockSheet());
        PoseStack.Pose pose = poseStack.last();

        vc.addVertex(pose, x / 16f, y, z / 16f).setColor(color).setUv(u0, v0).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(pose, x / 16f, y, z2 / 16f).setColor(color).setUv(u0, v1).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(pose, x2 / 16f, y, z2 / 16f).setColor(color).setUv(u1, v1).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(pose, x2 / 16f, y, z / 16f).setColor(color).setUv(u1, v0).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
    }

    private void renderFluidSide(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, FluidStack fluid, float x, float x2, float z, float maxHeight) {
        if (fluid.isEmpty())
            return;

        IClientFluidTypeExtensions props = IClientFluidTypeExtensions.of(fluid.getFluid());
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(props.getStillTexture());
        int color = props.getTintColor(fluid);

        float y0 = 0.01f;
        float y1 = Math.max(maxHeight * (fluid.getAmount() / (float) PotStillBlockEntity.CAPACITY) / 16f, 0.02f);
        float u0 = sprite.getU(x / 16f), u1 = sprite.getU(x2 / 16f);
        float v0 = sprite.getV(1f - y1), v1 = sprite.getV(1f - y0);

        VertexConsumer vc = buffer.getBuffer(Sheets.translucentCullBlockSheet());
        PoseStack.Pose pose = poseStack.last();

        vc.addVertex(pose, x / 16f, y1, z / 16f).setColor(color).setUv(u0, v0).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(pose, x / 16f, y0, z / 16f).setColor(color).setUv(u0, v1).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(pose, x2 / 16f, y0, z / 16f).setColor(color).setUv(u1, v1).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(pose, x2 / 16f, y1, z / 16f).setColor(color).setUv(u1, v0).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
    }
}

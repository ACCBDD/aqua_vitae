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
        poseStack.mulPose(Axis.YP.rotationDegrees(facing.toYRot()));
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


        float height = maxHeight * (fluid.getAmount() / (float) PotStillBlockEntity.CAPACITY) / 16f;
        poseStack.pushPose();
        poseStack.translate(0, height, 0);

        VertexConsumer vc = buffer.getBuffer(Sheets.translucentCullBlockSheet());

        vc.addVertex(poseStack.last().pose(), x / 16f, 0, z / 16f).setColor(color).setUv(sprite.getU0(), sprite.getV0()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(poseStack.last().pose(), x / 16f, 0, z2 / 16f).setColor(color).setUv(sprite.getU0(), sprite.getV1()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(poseStack.last().pose(), x2 / 16f, 0, z2 / 16f).setColor(color).setUv(sprite.getU1(), sprite.getV1()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);
        vc.addVertex(poseStack.last().pose(), x2 / 16f, 0, z / 16f).setColor(color).setUv(sprite.getU1(), sprite.getV0()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 1, 0);

        poseStack.popPose();
    }

    private void renderFluidSide(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, FluidStack fluid, float x, float x2, float z, float maxHeight) {
        if (fluid.isEmpty())
            return;
        IClientFluidTypeExtensions props = IClientFluidTypeExtensions.of(fluid.getFluid());
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(props.getStillTexture());
        int color = props.getTintColor(fluid);

        float height = maxHeight * (fluid.getAmount() / (float) PotStillBlockEntity.CAPACITY) / 16f;
        poseStack.pushPose();

        VertexConsumer vc = buffer.getBuffer(Sheets.translucentCullBlockSheet());

        vc.addVertex(poseStack.last().pose(), x / 16f, height, z / 16f).setColor(color).setUv(sprite.getU0(), sprite.getV0()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(poseStack.last().pose(), x / 16f, -0.1f, z / 16f).setColor(color).setUv(sprite.getU0(), sprite.getV1()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(poseStack.last().pose(), x2 / 16f, -0.1f, z / 16f).setColor(color).setUv(sprite.getU1(), sprite.getV1()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);
        vc.addVertex(poseStack.last().pose(), x2 / 16f, height, z / 16f).setColor(color).setUv(sprite.getU1(), sprite.getV0()).setLight(packedLight).setOverlay(packedOverlay).setNormal(0, 0, 1);

        poseStack.popPose();
    }
}

package cn.oillusions.cct_ipanel.content.interactive_panel.block;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelRenderer;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelState;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class InteractivePanelBlockEntityRenderer implements BlockEntityRenderer<InteractivePanelBlockEntity> {
    public static final int RENDER_RESOLUTION = 512;

    private final Minecraft mc = Minecraft.getInstance();
    private final BlockEntityRendererProvider.Context context;

    private static TextureTarget target;
    private static final RenderType DYNAMIC_TEXTURE = RenderType.create(
        CCTInteractivePanel.modLoc("interactive_panel_content").toString(),
        DefaultVertexFormat.POSITION_TEX,
        VertexFormat.Mode.QUADS,
        1024,
        false,
        false,
        RenderType.CompositeState.builder()
            .setShaderState(RenderStateShard.POSITION_TEX_SHADER)
            .setTextureState(new RenderStateShard.EmptyTextureStateShard(
                    () -> RenderSystem.setShaderTexture(0, target.getColorTextureId()),
                    () -> {}
            ))
            .setCullState(RenderStateShard.NO_CULL)
            .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
            .createCompositeState(false)
    );
    private final MultiBufferSource.BufferSource bufferSource = MultiBufferSource.immediate(new ByteBufferBuilder(1048576));
    private final InteractivePanelGraphics graphics = new InteractivePanelGraphics(mc, bufferSource);
    private final InteractivePanelRenderer iPanelRenderer = new InteractivePanelRenderer();


    public InteractivePanelBlockEntityRenderer(@NotNull BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    @Override
    public void render(
        @NotNull InteractivePanelBlockEntity be,
        float v,
        @NotNull PoseStack poseStack,
        @NotNull MultiBufferSource multiBufferSource,
        int packedL, int packedO
    ) {
        Direction facing = be.getBlockState().getValue(InteractivePanelBlock.FACING);

        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        poseStack.mulPose(facing.getRotation());
        poseStack.mulPose(new Matrix4f().rotate((float) Math.toRadians(270.0), new Vector3f(1, 0, 0)));
        poseStack.translate(0, 0, 0.501);

        renderContext(be);

        var vc = multiBufferSource.getBuffer(DYNAMIC_TEXTURE);
        var pose = poseStack.last();

        vc.addVertex(pose, -0.5f, -0.5f, 0).setUv(0, 0);
        vc.addVertex(pose, 0.5f, -0.5f, 0).setUv(1, 0);
        vc.addVertex(pose, 0.5f, 0.5f, 0).setUv(1, 1);
        vc.addVertex(pose, -0.5f, 0.5f, 0).setUv(0, 1);

        if (multiBufferSource instanceof MultiBufferSource.BufferSource bs) {
            bs.endBatch(DYNAMIC_TEXTURE);
        }

        poseStack.popPose();
    }

    private void renderContext(@NotNull InteractivePanelBlockEntity be) {
        var oldProjectionMatrix = RenderSystem.getProjectionMatrix();
        var oldVertexSorting = RenderSystem.getVertexSorting();
        var oldLineWidth = RenderSystem.getShaderLineWidth();
        var target = getTarget();
        var uv = be.LogicalUV();

        RenderSystem.setProjectionMatrix(new Matrix4f().ortho(
            RENDER_RESOLUTION * uv.x, RENDER_RESOLUTION + RENDER_RESOLUTION * uv.x,
            RENDER_RESOLUTION + RENDER_RESOLUTION * uv.y, RENDER_RESOLUTION * uv.y,
            -100000, 100000), VertexSorting.ORTHOGRAPHIC_Z
        );
        RenderSystem.getModelViewStack().pushMatrix();
        RenderSystem.getModelViewStack().identity();
        RenderSystem.applyModelViewMatrix();

        mc.getMainRenderTarget().unbindWrite();
        target.setClearColor(0, 0, 0, 0);
        target.clear(Minecraft.ON_OSX);
        target.bindWrite(true);

        InteractivePanelState state = be.interactivePanelState();
        if (state != null) {
            iPanelRenderer.render(graphics, getTarget(), state, 0, 0);
        }

        target.unbindWrite();
        mc.getMainRenderTarget().bindWrite(true);

        RenderSystem.lineWidth(oldLineWidth);
        RenderSystem.setProjectionMatrix(oldProjectionMatrix, oldVertexSorting);
        RenderSystem.getModelViewStack().popMatrix();
        RenderSystem.applyModelViewMatrix();
    }

    private static TextureTarget getTarget() {
        if (target == null) {
            target = new TextureTarget(RENDER_RESOLUTION, RENDER_RESOLUTION, true, Minecraft.ON_OSX);
            target.setClearColor(0, 0, 0, 1);
        }
        return target;
    }
}
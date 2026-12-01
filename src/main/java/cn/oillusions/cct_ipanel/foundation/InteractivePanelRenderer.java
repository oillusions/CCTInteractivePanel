package cn.oillusions.cct_ipanel.foundation;

import cn.oillusions.cct_ipanel.foundation.element.Element;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

public class InteractivePanelRenderer {
    private final Minecraft mc = Minecraft.getInstance();

    public InteractivePanelRenderer() {}

    public void render(
        @NotNull InteractivePanelGraphics graphics,
        @NotNull TextureTarget target,
        @NotNull InteractivePanelState state,
        int indexX,
        int indexY
    ) {
        PoseStack poseStack = graphics.pose();
        poseStack.pushPose();

        poseStack.pushPose();
        poseStack.scale(2.0f, 2.0f, 1.0f);

        Collection<Element> elements = state.elements().values();

        for (Element element : elements) {
            element.render(graphics);
        }

        poseStack.popPose();
        poseStack.popPose();
    }
}

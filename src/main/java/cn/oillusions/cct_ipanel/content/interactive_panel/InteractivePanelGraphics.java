package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayDeque;
import java.util.Queue;

public class InteractivePanelGraphics extends GuiGraphics {
    protected final ScissorStack scissorStack = new ScissorStack();

    public InteractivePanelGraphics(
        Minecraft mc, MultiBufferSource.BufferSource bufferSource) {
        super(mc, bufferSource);
    }

    @Override
    public void enableScissor(int minX, int minY, int maxX, int maxY) {
        applyScissor(scissorStack.push(new Scissor(minX, minY, maxX, maxY)));
    }

    @Override
    public void disableScissor() {
        scissorStack.pop();
        applyScissor(Scissor.EMPTY);
    }

    protected void applyScissor(@NotNull Scissor scissor) {
        if (scissor != Scissor.EMPTY) {
            RenderSystem.enableScissor(
                Math.max(scissor.minX(), 0), Math.max(scissor.minY(), 0),
                scissor.maxX(),
                scissor.maxY()
            );
        } else {
            RenderSystem.disableScissor();
        }
    }

    protected record Scissor(int minX, int minY, int maxX, int maxY) {
        public static Scissor EMPTY = new Scissor(0, 0, 0, 0);

        @NotNull
        public Scissor subScissor(int minX, int minY, int maxX, int maxY) {
            return new Scissor(
                Math.min(this.minX + minX, this.minX),
                Math.min(this.minY + minY, this.minY),
                Math.min(this.minX + maxX, this.maxX),
                Math.min(this.minY + maxY, this.maxY)
            );
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof Scissor other) {
                if (minX != other.minX) return false;
                if (minY != other.minY) return false;
                if (maxX != other.maxX) return false;
                return maxY == other.maxY;
            } else {
                return false;
            }
        }
    }

    protected static class ScissorStack {
        private final Queue<Scissor> scissorStack = new ArrayDeque<>();

        public ScissorStack() {}

        @NotNull
        public Scissor push(@NotNull Scissor scissor) {
            if (scissorStack.peek() == null) {
                if (!scissorStack.add(new Scissor(scissor.minX(), scissor.minY(), scissor.maxX(), scissor.maxY()))) {
                    CCTInteractivePanel.LOGGER.warn("Scissor stack push exception");
                    return Scissor.EMPTY;
                }
                if (scissorStack.peek() == null) {
                    CCTInteractivePanel.LOGGER.warn("Scissor stack peek exception");
                    return Scissor.EMPTY;
                }

                return scissorStack.peek();
            } else {
                if (scissorStack.peek() == null) {
                    CCTInteractivePanel.LOGGER.warn("Scissor stack peek exception");
                    return Scissor.EMPTY;
                }

                var parentScissor = scissorStack.peek();
                if (parentScissor == Scissor.EMPTY) {
                    if (!scissorStack.add(new Scissor(scissor.minX(), scissor.minY(), scissor.maxX(), scissor.maxY()))) {
                        CCTInteractivePanel.LOGGER.warn("Scissor stack push exception");
                        return Scissor.EMPTY;
                    }
                    if (scissorStack.peek() == null) {
                        CCTInteractivePanel.LOGGER.warn("Scissor stack peek exception");
                        return Scissor.EMPTY;
                    }

                    return scissorStack.peek();
                } else {
                    if (!scissorStack.add(parentScissor.subScissor(scissor.minX(), scissor.minY(), scissor.maxX(), scissor.maxY()))) {
                        CCTInteractivePanel.LOGGER.warn("Scissor stack push exception");
                        return Scissor.EMPTY;
                    }
                    if (scissorStack.peek() == null) {
                        CCTInteractivePanel.LOGGER.warn("Scissor stack peek exception");
                        return Scissor.EMPTY;
                    }

                    return scissorStack.peek();
                }
            }
        }

        @NotNull
        public Scissor pop() {
            if (!scissorStack.isEmpty()) {
                return scissorStack.poll();
            } else {
                return Scissor.EMPTY;
            }
        }
    }
}
package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class TooltipElement extends Element {
    protected String content;
    protected int x;
    protected int y;

    public static final MapCodec<TooltipElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.STRING.fieldOf("content").forGetter(TooltipElement::getContent),
        Codec.INT.fieldOf("x").forGetter(TooltipElement::getX),
        Codec.INT.fieldOf("y").forGetter(TooltipElement::getY)
    ).apply(i, TooltipElement::new));
    public static final ElementType<TooltipElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("tooltip"), CODEC);

    public TooltipElement(
        @NotNull String content,
        int x, int y
    ) {
        this.content = content;
        this.x = x;
        this.y = y;
        setDirty();
    }

    public String getContent() {
        return content;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setContent(@NotNull String newContent) {
        this.content = newContent;
        setDirty();
    }

    public void setX(int newX) {
        this.x = newX;
        setDirty();
    }

    public void setY(int newY) {
        this.y = newY;
        setDirty();
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.renderTooltip(Minecraft.getInstance().font, Component.literal(content), x, y);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }
}

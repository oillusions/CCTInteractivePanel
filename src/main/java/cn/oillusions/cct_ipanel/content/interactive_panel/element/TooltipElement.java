package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.element.Element;
import cn.oillusions.cct_ipanel.foundation.element.ElementType;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.*;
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
    }

    public TooltipElement() {
        this(
            "",
            0, 0
        );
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

    @LuaFunction
    public TooltipElement setContent(@NotNull String newContent) {
        this.content = newContent;
        setDirty();

        return this;
    }

    @LuaFunction
    public TooltipElement setX(int newX) {
        this.x = newX;
        setDirty();

        return this;
    }

    @LuaFunction
    public TooltipElement setY(int newY) {
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public TooltipElement setPos(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        setDirty();

        return this;
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.renderTooltip(Minecraft.getInstance().font, Component.literal(content), x, y);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof TooltipElement other) {
            if (!this.content.equals(other.content)) return false;
            if (this.x != other.x) return false;
            return this.y == other.y;
        }
        return false;
    }
}

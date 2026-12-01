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
import org.jspecify.annotations.NonNull;

public class LabelElement extends Element {
    protected String content;
    protected int x;
    protected int y;
    protected int color;
    protected boolean shadow;

    public static final MapCodec<LabelElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.STRING.fieldOf("content").forGetter(LabelElement::getContent),
        Codec.INT.fieldOf("x").forGetter(LabelElement::getX),
        Codec.INT.fieldOf("y").forGetter(LabelElement::getY),
        Codec.INT.fieldOf("color").forGetter(LabelElement::getColor),
        Codec.BOOL.fieldOf("shadow").forGetter(LabelElement::isShadow)
    ).apply(i, LabelElement::new));
    public static final ElementType<LabelElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("label"), CODEC);

    public LabelElement(
        @NotNull String content,
        int x,
        int y,
        int color,
        boolean shadow
    ) {
        this.content = content;
        this.x = x;
        this.y = y;
        this.color = color;
        this.shadow = shadow;
    }

    public LabelElement() {
        this(
            "",
            0, 0,
            0xFFFFFFFF,
            false
        );
    }

    @LuaFunction
    public String getContent() {
        return content;
    }

    @LuaFunction
    public int getX() {
        return x;
    }

    @LuaFunction
    public int getY() {
        return y;
    }

    @LuaFunction
    public LabelElement setPos(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public int getColor() {
        return color;
    }

    @LuaFunction
    public boolean isShadow() {
        return shadow;
    }


    @LuaFunction
    public void setContent(@NotNull String newContent) {
        this.content = newContent;
        setDirty();
    }

    @LuaFunction
    public LabelElement setX(int newX) {
        this.x = newX;
        setDirty();

        return this;
    }

    @LuaFunction
    public LabelElement setY(int newY) {
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public LabelElement setColor(int newColor) {
        this.color = newColor;
        setDirty();

        return this;
    }

    @LuaFunction
    public LabelElement setShadow(boolean newState) {
        this.shadow = newState;
        setDirty();

        return this;
    }

    @Override
    public void render(@NonNull InteractivePanelGraphics graphics) {
        graphics.drawString(Minecraft.getInstance().font, Component.literal(content), x, y, color, shadow);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof LabelElement other) {
            if (!this.content.equals(other.content)) return false;
            if (this.x != other.x) return false;
            if (this.y != other.y) return false;
            if (this.color != other.color) return false;
            return this.shadow == other.shadow;
        }
        return false;
    }
}

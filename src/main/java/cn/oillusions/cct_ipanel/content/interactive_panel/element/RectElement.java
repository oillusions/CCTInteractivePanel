package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.element.Element;
import cn.oillusions.cct_ipanel.foundation.element.ElementType;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.*;
import org.jetbrains.annotations.NotNull;

public class RectElement extends Element {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected int color;

    public static final MapCodec<RectElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.INT.fieldOf("x").forGetter(RectElement::getX),
        Codec.INT.fieldOf("y").forGetter(RectElement::getY),
        Codec.INT.fieldOf("width").forGetter(RectElement::getWidth),
        Codec.INT.fieldOf("height").forGetter(RectElement::getHeight),
        Codec.INT.fieldOf("color").forGetter(RectElement::getColor)
    ).apply(i, RectElement::new));
    public static final ElementType<RectElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("rect"), CODEC);

    public RectElement(
        int x,
        int y,
        int width,
        int height,
        int color
    ) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public RectElement() {
        this(
            0, 0,
            10, 10,
            0xFFFFFFFF
        );
    }

    public int getX() {
        return x;
    }

    public int getY() { return y; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public int getColor() {
        return color;
    }

    public void setX(int newX) {
        this.x = newX;
        setDirty();
    }

    public void setY(int newY) {
        this.y = newY;
        setDirty();
    }

    @LuaFunction
    public RectElement setPos(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public RectElement setWidth(int newWidth) {
        this.width = newWidth;
        setDirty();

        return this;
    }

    @LuaFunction
    public RectElement setHeight(int newHeight) {
        this.height = newHeight;
        setDirty();

        return this;
    }

    @LuaFunction
    public RectElement setSize(int newWidth, int newHeight) {
        this.width = newWidth;
        this.height = newHeight;
        setDirty();

        return this;
    }

    @LuaFunction
    public RectElement setColor(int newColor) {
        this.color = newColor;
        setDirty();

        return this;
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.fill(x, y, x + width, y + height, color);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof RectElement other) {
            if (this.x != other.x) return false;
            if (this.y != other.y) return false;
            if (this.width != other.width) return false;
            if (this.height != other.height) return false;
            return this.color == other.color;
        }
        return false;
    }
}

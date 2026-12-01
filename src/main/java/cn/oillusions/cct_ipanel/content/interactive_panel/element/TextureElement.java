package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.element.Element;
import cn.oillusions.cct_ipanel.foundation.element.ElementType;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class TextureElement extends Element {
    protected ResourceLocation key;
    protected int x;
    protected int y;
    protected double u;
    protected double v;
    protected int width;
    protected int height;
    protected int textureWidth;
    protected int textureHeight;

    public static final MapCodec<TextureElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.STRING.fieldOf("key").forGetter(e -> e.getKey().toString()),
        Codec.INT.fieldOf("x").forGetter(TextureElement::getX),
        Codec.INT.fieldOf("y").forGetter(TextureElement::getY),
        Codec.DOUBLE.fieldOf("u").forGetter(TextureElement::getU),
        Codec.DOUBLE.fieldOf("v").forGetter(TextureElement::getV),
        Codec.INT.fieldOf("width").forGetter(TextureElement::getWidth),
        Codec.INT.fieldOf("height").forGetter(TextureElement::getHeight),
        Codec.INT.fieldOf("texWidth").forGetter(TextureElement::getWidth),
        Codec.INT.fieldOf("texHeight").forGetter(TextureElement::getHeight)

    ).apply(i, TextureElement::new));
    public static final ElementType<TextureElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("texture"), CODEC);

    public TextureElement(
        @NotNull String key,
        int x,
        int y,
        double u,
        double v,
        int width,
        int height,
        int texWidth,
        int texHeight
    ) {
        this.key = ResourceLocation.parse(key);
        this.x = x;
        this.y = y;
        this.u = u;
        this.v = v;
        this.width = width;
        this.height = height;
        this.textureWidth = texWidth;
        this.textureHeight = texHeight;
    }

    public TextureElement() {
        this(
            "",
            0, 0,
            0, 0,
            10, 10,
            16, 16
        );
    }

    @LuaFunction
    public String getKey() { return key.toString(); }

    @LuaFunction
    public int getX() {
        return x;
    }

    @LuaFunction
    public int getY() {
        return y;
    }

    @LuaFunction
    public double getU() { return u; }

    @LuaFunction
    public double getV() { return v; }

    @LuaFunction
    public int getWidth() { return width; }

    @LuaFunction
    public int getHeight() { return height; }

    @LuaFunction
    public int getTexWidth() { return textureWidth; }

    @LuaFunction
    public int getTexHeight() { return textureHeight; }

    @LuaFunction
    public TextureElement setKey(@NotNull String newKey) {
        this.key = ResourceLocation.parse(newKey);
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setX(int newX) {
        this.x = newX;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setY(int newY) {
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setPos(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setU(double newU) {
        this.u = newU;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setV(double newV) {
        this.v = newV;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setUV(int newU, int newV) {
        this.u = newU;
        this.v = newV;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setWidth(int newWidth) {
        this.width = newWidth;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setHeight(int newHeight) {
        this.height = newHeight;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setSize(int newWidth, int newHeight) {
        this.width = newWidth;
        this.height = newHeight;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setTexWidth(int newTexWidth) {
        this.textureWidth = newTexWidth;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setTexHeight(int newTexHeight) {
        this.textureHeight = newTexHeight;
        setDirty();

        return this;
    }

    @LuaFunction
    public TextureElement setTexSize(int newTexWidth, int newTexHeight) {
        this.textureWidth = newTexWidth;
        this.textureHeight = newTexHeight;
        setDirty();

        return this;
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.blit(key, x, y, (float) u, (float) v, width, height, width, height);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof TextureElement other) {
            if (this.x != other.x) return false;
            if (this.y != other.y) return false;
            if (this.u != other.u) return false;
            if (this.v != other.v) return false;
            if (this.width != other.width) return false;
            if (this.height != other.height) return false;
            if (this.textureWidth != other.textureWidth) return false;
            return this.textureHeight == other.textureHeight;
        }
        return false;
    }
}

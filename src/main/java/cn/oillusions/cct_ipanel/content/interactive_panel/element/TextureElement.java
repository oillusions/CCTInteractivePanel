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
    protected double srcX;
    protected double srcY;
    protected int width;
    protected int height;
    protected int srcWidth;
    protected int srcHeight;
    protected int texWidth;
    protected int texHeight;

    public static final MapCodec<TextureElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.STRING.fieldOf("key").forGetter(TextureElement::getKey),
        Codec.INT.fieldOf("x").forGetter(TextureElement::getX),
        Codec.INT.fieldOf("y").forGetter(TextureElement::getY),
        Codec.DOUBLE.fieldOf("srcX").forGetter(TextureElement::getSrcX),
        Codec.DOUBLE.fieldOf("srcY").forGetter(TextureElement::getSrcY),
        Codec.INT.fieldOf("width").forGetter(TextureElement::getWidth),
        Codec.INT.fieldOf("height").forGetter(TextureElement::getHeight),
        Codec.INT.fieldOf("srcWidth").forGetter(TextureElement::getSrcWidth),
        Codec.INT.fieldOf("srcHeight").forGetter(TextureElement::getSrcHeight),
        Codec.INT.fieldOf("texWidth").forGetter(TextureElement::getTexWidth),
        Codec.INT.fieldOf("texHeight").forGetter(TextureElement::getTexHeight)
    ).apply(i, TextureElement::new));
    public static final ElementType<TextureElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("texture"), CODEC);

    public TextureElement(
        @NotNull String key,
        int x,
        int y,
        double srcX,
        double srcY,
        int width,
        int height,
        int srcWidth,
        int srcHeight,
        int texWidth,
        int texHeight
    ) {
        this.key = ResourceLocation.parse(key);
        this.x = x;
        this.y = y;
        this.srcX = srcX;
        this.srcY = srcY;
        this.width = width;
        this.height = height;
        this.srcWidth = srcWidth;
        this.srcHeight = srcHeight;
        this.texWidth = texWidth;
        this.texHeight = texHeight;
    }

    public TextureElement() {
        this(
            "",
            0, 0,
            0, 0,
            16, 16,
            0, 0,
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
    public double getSrcX() { return srcX; }

    @LuaFunction
    public double getSrcY() { return srcY; }

    @LuaFunction
    public int getWidth() { return width; }

    @LuaFunction
    public int getHeight() { return height; }

    @LuaFunction
    public int getSrcWidth() { return srcWidth; }

    @LuaFunction
    public int getSrcHeight() { return srcHeight; }

    @LuaFunction
    public int getTexWidth() { return texWidth; }

    @LuaFunction
    public int getTexHeight() { return texHeight; }

    @LuaFunction
    public TextureElement setKey(@NotNull String key) {
        this.key = ResourceLocation.parse(key);

        return this;
    }

    @LuaFunction
    public TextureElement setX(int x) {
        this.x = x;

        return this;
    }

    @LuaFunction
    public TextureElement setY(int y) {
        this.y = y;

        return this;
    }

    @LuaFunction
    public TextureElement setPos(int x, int y) {
        this.x = x;
        this.y = y;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcX(double x) {
        this.srcX = x;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcY(double y) {
        this.srcY = y;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcPos(int x, int y) {
        this.srcX = x;
        this.srcY = y;

        return this;
    }

    @LuaFunction
    public TextureElement setWidth(int width) {
        this.width = width;

        return this;
    }

    @LuaFunction
    public TextureElement setHeight(int height) {
        this.height = height;


        return this;
    }

    @LuaFunction
    public TextureElement setSize(int width, int height) {
        this.width = width;
        this.height = height;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcWidth(int width) {
        this.srcWidth = width;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcHeight(int height) {
        this.srcHeight = height;

        return this;
    }

    @LuaFunction
    public TextureElement setSrcSize(int width, int height) {
        this.srcWidth = width;
        this.srcHeight = height;

        return this;
    }

    @LuaFunction
    public TextureElement setTexWidth(int width) {
        this.texWidth = width;
        if (srcWidth == 0) {
            srcWidth = width;
        }

        return this;
    }

    @LuaFunction
    public TextureElement setTexHeight(int height) {
        this.texHeight = height;
        if (srcHeight == 0) {
            srcHeight = height;
        }

        return this;
    }

    @LuaFunction
    public TextureElement setTexSize(int width, int height) {
        this.texWidth = width;
        this.texHeight = height;
        if (srcWidth == 0) {
            srcWidth = width;
        }
        if (srcHeight == 0) {
            srcHeight = height;
        }

        return this;
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.blit(key, x, y, width, height, (float) srcX, (float) srcY, srcWidth, srcHeight, texWidth, texHeight);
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
            if (this.srcX != other.srcX) return false;
            if (this.srcY != other.srcY) return false;
            if (this.width != other.width) return false;
            if (this.height != other.height) return false;
            if (this.srcWidth != other.srcWidth) return false;
            if (this.srcHeight != other.srcHeight) return false;
            if (this.texWidth != other.texWidth) return false;
            return this.texHeight == other.texHeight;
        }
        return false;
    }
}

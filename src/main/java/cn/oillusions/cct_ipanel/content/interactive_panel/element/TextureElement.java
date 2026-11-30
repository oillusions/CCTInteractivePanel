package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.*;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class TextureElement extends Element implements IDynamicLuaObject {
    protected ResourceLocation key;
    protected int x;
    protected int y;
    protected float u;
    protected float v;
    protected int width;
    protected int height;
    protected int textureWidth;
    protected int textureHeight;


    public static final String[] FUNCTIONS = {
        "getKey", "setKey",
        "getX", "setX",
        "getY", "setY",
        "getU", "setU",
        "getV", "setV",
        "getWidth", "setWidth",
        "getHeight", "setHeight",
        "getTexWidth", "setTexWidth",
        "getTexHeight", "setTexHeight",
        "close"
    };

    public static final MapCodec<TextureElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.STRING.fieldOf("key").forGetter(e -> e.getKey().toString()),
        Codec.INT.fieldOf("x").forGetter(TextureElement::getX),
        Codec.INT.fieldOf("y").forGetter(TextureElement::getY),
        Codec.FLOAT.fieldOf("u").forGetter(TextureElement::getU),
        Codec.FLOAT.fieldOf("v").forGetter(TextureElement::getV),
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
        float u,
        float v,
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

    public ResourceLocation getKey() { return key; }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public float getU() { return u; }

    public float getV() { return v; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public int getTexWidth() { return textureWidth; }

    public int getTexHeight() { return textureHeight; }

    public void setKey(ResourceLocation newKey) {
        this.key = newKey;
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

    public void setU(float newU) {
        this.u = newU;
        setDirty();
    }

    public void setV(float newV) {
        this.v = newV;
        setDirty();
    }

    public void setWidth(int newWidth) {
        this.width = newWidth;
        setDirty();
    }

    public void setHeight(int newHeight) {
        this.height = newHeight;
        setDirty();
    }

    public void setTexWidth(int newTexWidth) {
        this.textureWidth = newTexWidth;
        setDirty();
    }

    public void setTexHeight(int newTexHeight) {
        this.textureHeight = newTexHeight;
        setDirty();
    }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
        graphics.blit(key, x, y, u, v, width, height, width, height);
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public String @NotNull [] getMethodNames() {
        return FUNCTIONS;
    }

    @Override
    @NotNull
    public MethodResult callMethod(
        @NotNull ILuaContext context,
        int i,
        @NotNull IArguments args
    ) throws LuaException {
        switch (i) {
            case 0 -> { return MethodResult.of(getKey()); }
            case 2 -> { return MethodResult.of(getX()); }
            case 4 -> { return MethodResult.of(getY()); }
            case 6 -> { return MethodResult.of(getU()); }
            case 8 -> { return MethodResult.of(getV()); }
            case 10 -> { return MethodResult.of(getWidth()); }
            case 12 -> { return MethodResult.of(getHeight()); }
            case 14 -> { return MethodResult.of(getTexWidth()); }
            case 16 -> { return MethodResult.of(getTexHeight()); }
            case 1 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof String newKey) {
                    setKey(ResourceLocation.parse(newKey));
                }
            }
            case 3 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newX) {
                    setX(newX.intValue());
                }
            }
            case 5 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newU) {
                    setU(newU.floatValue());
                }
            }
            case 7 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newV) {
                    setV(newV.floatValue());
                }
            }
            case 9 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newY) {
                    setY(newY.intValue());
                }
            }
            case 11 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newWidth) {
                    setWidth(newWidth.intValue());
                }
            }
            case 13 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newHeight) {
                    setHeight(newHeight.intValue());
                }
            }
            case 15 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newTexWidth) {
                    setTexWidth(newTexWidth.intValue());
                }
            }
            case 17 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newTexHeight) {
                    setTexHeight(newTexHeight.intValue());
                }
            }
            case 18 -> setRemove();
        }
        return MethodResult.of();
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

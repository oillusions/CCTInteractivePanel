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
import org.checkerframework.checker.units.qual.N;
import org.jetbrains.annotations.NotNull;

public class RectElement extends Element implements IDynamicLuaObject {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected int color;

    public static final String[] FUNCTIONS = {
        "getX", "setX",
        "getY", "setY",
        "getWidth", "setWidth",
        "getHeight", "setHeight",
        "getColor", "setColor",
        "close"
    };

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

    public void setWidth(int newWidth) {
        this.width = newWidth;
        setDirty();
    }

    public void setHeight(int newHeight) {
        this.height = newHeight;
        setDirty();
    }

    public void setColor(int newColor) {
        this.color = newColor;
        setDirty();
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
            case 0 -> { return MethodResult.of(getX()); }
            case 2 -> { return MethodResult.of(getY()); }
            case 4 -> { return MethodResult.of(getWidth()); }
            case 6 -> { return MethodResult.of(getHeight()); }
            case 8 -> { return MethodResult.of(getColor()); }
            case 1 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newX) {
                    setX(newX.intValue());
                }
            }
            case 3 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newY) {
                    setY(newY.intValue());
                }
            }
            case 5 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newWidth) {
                    setWidth(newWidth.intValue());
                }
            }
            case 7 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newHeight) {
                    setHeight(newHeight.intValue());
                }
            }
            case 9 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newColor) {
                    setColor((int) newColor.longValue());
                }
            }
            case 10 -> setRemove();
        }
        return MethodResult.of();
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

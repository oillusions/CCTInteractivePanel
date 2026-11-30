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
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class LabelElement extends Element implements IDynamicLuaObject {
    protected String content;
    protected int x;
    protected int y;
    protected int color;
    protected boolean shadow;

    public static final String[] FUNCTIONS = {
        "getContent", "setContent",
        "getX", "setX", "getY", "setY",
        "getColor", "setColor",
        "isShadow", "setShadow",
        "close"
    };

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

    public String getContent() {
        return content;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getColor() {
        return color;
    }

    public boolean isShadow() {
        return shadow;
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

    public void setColor(int newColor) {
        this.color = newColor;
        setDirty();
    }

    public void setShadow(boolean newState) {
        this.shadow = newState;
        setDirty();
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
    public String @NonNull [] getMethodNames() {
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
            case 0 -> { return MethodResult.of(getContent()); }
            case 2 -> { return MethodResult.of(getX()); }
            case 4 -> { return MethodResult.of(getY()); }
            case 6 -> { return MethodResult.of(getColor()); }
            case 8 -> { return MethodResult.of(isShadow()); }
            case 1 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof String newContent) {
                    setContent(newContent);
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
                if (args.get(0) instanceof Number newY) {
                    setY(newY.intValue());
                }
            }
            case 7 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Number newColor) {
                    setColor((int) newColor.longValue());
                }
            }
            case 9 -> {
                if (args.count() == 0) throw new LuaException("赋值参数为空");
                if (args.get(0) instanceof Boolean newState) {
                    setShadow(newState);
                }
            }
            case 10 -> setRemove();
        }
        return MethodResult.of();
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

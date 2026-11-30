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

public class TooltipElement extends Element implements IDynamicLuaObject {
    protected String content;
    protected int x;
    protected int y;

    public static final String[] FUNCTIONS = {
        "getContent", "setContent",
        "getX", "setX",
        "getY", "setY",
        "close"
    };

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
            case 0 -> { return MethodResult.of(getContent()); }
            case 2 -> { return MethodResult.of(getX()); }
            case 4 -> { return MethodResult.of(getY()); }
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
            case 6 -> setRemove();
        }
        return MethodResult.of();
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

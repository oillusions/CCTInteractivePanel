package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.*;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class LabelElement extends Element {
    protected final Minecraft mc;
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
        this.mc = Minecraft.getInstance();
        this.content = content;
        this.x = x;
        this.y = y;
        this.color = color;
        this.shadow = shadow;
        this.isDirty = true;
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
        this.content = content;
    }

    public void setX(int newX) {
        this.x = newX;
    }

    public void setY(int newY) {
        this.y = newY;
    }

    public void setColor(int newColor) {
        this.color = newColor;
    }

    public void enableShadow() {
        this.shadow = true;
    }

    public void disableShadow() {
        this.shadow = false;
    }

    public void setShadow(boolean newState) {
        this.shadow = newState;
    }

    @Override
    public void render(@NonNull InteractivePanelGraphics graphics) {
        graphics.drawString(mc.font, Component.literal(content), x, y, color, shadow);
    }

    @Override
    public boolean isDirty() {
        return false;
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }
}

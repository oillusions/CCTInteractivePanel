package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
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
        setDirty();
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
}

package cn.oillusions.cct_ipanel.content.interactive_panel.element;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelGraphics;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dan200.computercraft.api.lua.IArguments;
import dan200.computercraft.api.lua.ILuaContext;
import dan200.computercraft.api.lua.LuaException;
import dan200.computercraft.api.lua.MethodResult;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

public class CursorInteractiveElement extends Element {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected int cursorX;
    protected int cursorY;
    protected boolean isLeftPressed = false;
    protected boolean isRightPressed = false;
    protected boolean isMiddlePressed = false;
    protected int wheelValue = 0;

    public static final MapCodec<CursorInteractiveElement> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.INT.fieldOf("x").forGetter(CursorInteractiveElement::getX),
        Codec.INT.fieldOf("y").forGetter(CursorInteractiveElement::getY),
        Codec.INT.fieldOf("width").forGetter(CursorInteractiveElement::getWidth),
        Codec.INT.fieldOf("height").forGetter(CursorInteractiveElement::getHeight),
        Codec.INT.fieldOf("cursorX").forGetter(CursorInteractiveElement::getCursorX),
        Codec.INT.fieldOf("cursorY").forGetter(CursorInteractiveElement::getCursorY)
    ).apply(i, CursorInteractiveElement::new));
    public static final ElementType<CursorInteractiveElement> TYPE = new ElementType<>(CCTInteractivePanel.modLoc("cursor"), CODEC);

    public CursorInteractiveElement(
        int x, int y,
        int width, int height
    ) {
        this(
            x, y,
            width, height,
            0, 0
        );
    }

    protected CursorInteractiveElement(
        int x, int y,
        int width, int height,
        int cursorX, int cursorY,
        boolean leftPressed,
        boolean rightPressed,
        boolean middlePressed,
        int wheelValue
    ) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.cursorX = cursorX;
        this.cursorY = cursorY;
        this.isLeftPressed = leftPressed;
        this.isRightPressed = rightPressed;
        this.isMiddlePressed = middlePressed;
        this.wheelValue = wheelValue;
    }

    protected CursorInteractiveElement(
        int x, int y,
        int width, int height,
        int cursorX, int cursorY
    ) {
        this(
            x, y,
            width, height,
            cursorX, cursorY,
            false, false, false,
            0
        );
    }

    public int getX() {
        return x;
    }

    public int getY() { return y; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }

    public int getCursorX() { return cursorX; }

    public int getCursorY() { return cursorY; }

    public void setX(int newX) {
        this.x = newX;
    }

    public void setY(int newY) {
        this.y = newY;
    }

    public void setWidth(int newWidth) { this.width = newWidth; }

    public void setHeight(int newHeight) { this.height = newHeight; }

    public void setCursorX(int newCursorX) { this.cursorX = newCursorX; }

    public void setCursorY(int newCursorY) { this.cursorY = newCursorY; }

    @Override
    public void render(@NotNull InteractivePanelGraphics graphics) {
    }

    @Override
    public ElementType<?> getType() {
        return TYPE;
    }

    @Override
    public String @NotNull [] getMethodNames() {
        return new String[0];
    }

    @Override
    @NotNull
    public MethodResult callMethod(
        @NotNull ILuaContext iLuaContext,
        int i,
        @NotNull IArguments iArguments
    ) throws LuaException {
        return MethodResult.of();
    }
}

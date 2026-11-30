package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlockEntity;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.LabelElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.RectElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TextureElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TooltipElement;
import dan200.computercraft.api.lua.IDynamicLuaObject;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IPeripheral;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class InteractivePanelPeripheral implements IPeripheral {
    protected final InteractivePanelBlockEntity be;

    public InteractivePanelPeripheral(@NotNull InteractivePanelBlockEntity be) {
        this.be = be;
    }

    @Nullable
    public InteractivePanelState state() {
        var state = be.interactivePanelState();
        if (state == null) {
            CCTInteractivePanel.LOGGER.warn("获取交互面板状态示例异常");
        }
        return state;
    }

    @LuaFunction(mainThread = true)
    public IDynamicLuaObject addLabel(String content, int x, int y, int color, boolean shadow) {
        var state = state();
        if (state != null) {
            return state.addElement(new LabelElement(content, x, y, color, shadow));
        }
        return null;
    }

    @LuaFunction(mainThread = true)
    public IDynamicLuaObject addTooltip(String content, int x, int y) {
        var state = state();
        if (state != null) {
            return state.addElement(new TooltipElement(content, x, y));
        }
        return null;
    }

    @LuaFunction(mainThread = true)
    public IDynamicLuaObject addRect(int x, int y, int width, int height, int color) {
        var state = state();
        if (state != null) {
            return state.addElement(new RectElement(x, y, width, height, color));
        }
        return null;
    }

    @LuaFunction(mainThread = true)
    public IDynamicLuaObject addTexture(
        String key,
        int x, int y,
        double u, double v,
        int width, int height,
        int texWidth, int texHeight
    ) {
        var state = state();
        if (state != null) {
            return state.addElement(new TextureElement(key, x, y, (float) u, (float) v, width, height, texWidth, texHeight));
        }
        return null;
    }

    @LuaFunction(mainThread = true)
    public void enableImmediate() {
        var state = state();
        if (state != null) {
            state.enableImmediate();
        }
    }

    @LuaFunction(mainThread = true)
    public void disableImmediate() {
        var state = state();
        if (state != null) {
            state.disableImmediate();
        }
    }

    @LuaFunction(mainThread = true)
    public boolean isImmediate() {
        var state = state();
        if (state != null) {
            return state.isImmediate();
        }
        return false;
    }

    @LuaFunction(mainThread = true)
    public void flush() {
        var state = state();
        if (state != null) {
            state.flush();
        }
    }


    @Override
    @NotNull
    public String getType() {
        return "ipanel";
    }



    @Override
    public boolean equals(@Nullable IPeripheral other) {
        if (other instanceof InteractivePanelPeripheral peripheral) {
            return peripheral.state() == state();
        } else {
            return false;
        }
    }
}

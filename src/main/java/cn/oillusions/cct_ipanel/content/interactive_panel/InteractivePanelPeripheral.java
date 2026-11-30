package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlockEntity;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.LabelElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.RectElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TooltipElement;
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
    public long addLabel(String content, int x, int y, int color, boolean shadow) {
        var state = state();
        if (state != null) {
            return state.addElement(new LabelElement(content, x, y, color, shadow));
        }
        return -1;
    }

    @LuaFunction(mainThread = true)
    public long addTooltip(String content, int x, int y) {
        var state = state();
        if (state != null) {
            return state.addElement(new TooltipElement(content, x, y));
        }
        return -1;
    }

    @LuaFunction(mainThread = true)
    public long addRect(int x, int y, int width, int height, int color) {
        var state = state();
        if (state != null) {
            return state.addElement(new RectElement(x, y, width, height, color));
        }
        return -1;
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

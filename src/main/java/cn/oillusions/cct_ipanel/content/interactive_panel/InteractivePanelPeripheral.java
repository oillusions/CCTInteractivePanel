package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.content.interactive_panel.element.LabelElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.RectElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TooltipElement;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IPeripheral;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class InteractivePanelPeripheral implements IPeripheral {
    private final InteractivePanelState state;

    public InteractivePanelPeripheral(InteractivePanelState state) {
        this.state = state;
    }

    public InteractivePanelState state() {
        return state;
    }

    @LuaFunction(mainThread = true)
    public long addLabel(String content, int x, int y, int color, boolean shadow) {
        return state.addElement(new LabelElement(content, x, y, color, shadow));
    }

    @LuaFunction(mainThread = true)
    public long addTooltip(String content, int x, int y) {
        return state.addElement(new TooltipElement(content, x, y));
    }

    @LuaFunction(mainThread = true)
    public long addRect(int x, int y, int width, int height, int color) {
        return state.addElement(new RectElement(x, y, width, height, color));
    }


    @Override
    @NotNull
    public String getType() {
        return "ipanel";
    }



    @Override
    public boolean equals(@Nullable IPeripheral other) {
        if (other instanceof InteractivePanelPeripheral peripheral) {
            return peripheral.state == state;
        } else {
            return false;
        }
    }
}

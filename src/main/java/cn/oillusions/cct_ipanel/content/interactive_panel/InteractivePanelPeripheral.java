package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlockEntityRenderer;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlockEntity;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.LabelElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.RectElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TextureElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TooltipElement;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IPeripheral;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class InteractivePanelPeripheral implements IPeripheral {
    protected final InteractivePanelBlockEntity be;
    protected InteractivePanelState state;

    public InteractivePanelPeripheral(@NotNull InteractivePanelBlockEntity be) {
        this.be = be;
        this.state = state();

    }

    @Nullable
    public InteractivePanelState state() {
        if (this.state != null) return this.state;
        var state = be.interactivePanelState();
        if (state == null) {
            CCTInteractivePanel.LOGGER.warn("获取交互面板状态示例异常");
        }
        this.state = state;
        return state;
    }

    @LuaFunction
    public LabelElement createLabel(String ID) {
        var state = state();
        if (state != null) {
            return state.addElement(ID, new LabelElement());
        }
        return null;
    }

    @LuaFunction
    public TooltipElement createTooltip(String ID) {
        var state = state();
        if (state != null) {
            return state.addElement(ID, new TooltipElement());
        }
        return null;
    }

    @LuaFunction
    public RectElement createRect(String ID) {
        var state = state();
        if (state != null) {
            return state.addElement(ID, new RectElement());
        }
        return null;
    }

    @LuaFunction
    public TextureElement createTexture(String ID) {
        var state = state();
        if (state != null) {
            return state.addElement(ID, new TextureElement());
        }
        return null;
    }

    @LuaFunction
    public void enableImmediate() {
        var state = state();
        if (state != null) {
            state.enableImmediate();
        }
    }

    @LuaFunction
    public void disableImmediate() {
        var state = state();
        if (state != null) {
            state.disableImmediate();
        }
    }

    @LuaFunction
    public boolean isImmediate() {
        var state = state();
        if (state != null) {
            return state.isImmediate();
        }
        return false;
    }

    @LuaFunction(mainThread = true)
    public int width() {
        var structure = be.getStructure();
        if (structure != null) {
            return structure.width() * InteractivePanelBlockEntityRenderer.RENDER_RESOLUTION;
        }
        return 0;
    }

    @LuaFunction(mainThread = true)
    public int height() {
        var structure = be.getStructure();
        if (structure != null) {
            return structure.height() * InteractivePanelBlockEntityRenderer.RENDER_RESOLUTION;
        }
        return 0;
    }

    @LuaFunction(mainThread = true)
    public void sync() {}

    @LuaFunction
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

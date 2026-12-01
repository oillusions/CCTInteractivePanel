package cn.oillusions.cct_ipanel.foundation.element;

import cn.oillusions.cct_ipanel.foundation.InteractivePanelGraphics;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import dan200.computercraft.api.lua.LuaFunction;
import org.jetbrains.annotations.NotNull;

public abstract class Element {
    private String ID;
    protected InteractivePanelState state;

    public abstract void render(@NotNull InteractivePanelGraphics graphics);

    public void setState(@NotNull InteractivePanelState state) {
        this.state = state;
    }

    public void setID(String ID) { this.ID = ID; }

    @LuaFunction
    public String getID() { return ID; }

    @LuaFunction
    public boolean isRemove() {
        if (state == null) return true;
        return state.contains(this);
    }

    @LuaFunction
    public void close() {
        setRemove();
    }

    public void setRemove() {
        if (state != null) {
            state.setRemove(this);
        }
    }

    public abstract ElementType<?> getType();
}

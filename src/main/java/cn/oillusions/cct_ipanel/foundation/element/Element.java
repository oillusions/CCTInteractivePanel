package cn.oillusions.cct_ipanel.foundation.element;

import cn.oillusions.cct_ipanel.foundation.InteractivePanelGraphics;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import dan200.computercraft.api.lua.IDynamicLuaObject;
import dan200.computercraft.api.lua.LuaFunction;
import org.jetbrains.annotations.NotNull;

public abstract class Element {
    private String ID;
    protected InteractivePanelState state;

    protected String[] functions;

    public abstract void render(@NotNull InteractivePanelGraphics graphics);

    public void setState(@NotNull InteractivePanelState state) {
        this.state = state;
    }

    public void setID(String ID) { this.ID = ID; }

    @LuaFunction
    public String getID() { return ID; }

    @LuaFunction
    public boolean isDirty() {
        if (state == null) return false;
        return state.isDirty(this);
    }

    @LuaFunction
    public boolean isRemove() {
        if (state == null) return true;
        return state.isRemove(this);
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

    public void setDirty() {
        if (state != null) {
            state.setDirty(this);
        }
    }

    public void clearDirty() {
        if (state != null) {
            state.clearDirty(this);
        }
    }

    public abstract ElementType<?> getType();
}

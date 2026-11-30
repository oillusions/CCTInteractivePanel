package cn.oillusions.cct_ipanel.content.interactive_panel;

import dan200.computercraft.api.lua.IDynamicLuaObject;
import org.jetbrains.annotations.NotNull;

public abstract class Element implements IDynamicLuaObject {
    private long ID;
    protected InteractivePanelState state;

    public abstract void render(@NotNull InteractivePanelGraphics graphics);

    public void setState(@NotNull InteractivePanelState state) {
        this.state = state;
    }

    public void setID(long ID) { this.ID = ID; }
    public long ID() { return ID; }

    public boolean isDirty() {
        if (state == null) return false;
        return state.isDirty(this);
    }

    public boolean isRemove() {
        if (state == null) return true;
        return state.isRemove(this);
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

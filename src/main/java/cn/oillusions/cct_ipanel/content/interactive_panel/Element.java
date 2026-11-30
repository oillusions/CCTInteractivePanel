package cn.oillusions.cct_ipanel.content.interactive_panel;

import org.jetbrains.annotations.NotNull;

public abstract class Element {
    private long ID;
    protected InteractivePanelState state;
    protected boolean isDirty = true;
    protected boolean isRemove = false;

    public abstract void render(@NotNull InteractivePanelGraphics graphics);

    public void setState(@NotNull InteractivePanelState state) {
        this.state = state;
    }

    public void setID(long ID) { this.ID = ID; }
    public long getID() { return ID; }

    public boolean isDirty() {
        return isDirty;
    }

    public boolean isRemove() {
        return isRemove;
    }

    public void setRemove() {
        isRemove = true;
    }

    public void setDirty() {
        isDirty = true;
        if (state != null) {
            state.setDirty();
        }
    }

    public void clearDirty() {
        isDirty = false;
    }

    public abstract ElementType<?> getType();
}

package cn.oillusions.cct_ipanel.foundation;

import dan200.computercraft.api.lua.LuaFunction;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class InteractivePanelStructure {
    private AreaPos origin;
    private AreaPos end;
    private UUID stateID;

    public InteractivePanelStructure(
        @NotNull AreaPos origin,
        @NotNull AreaPos end,
        UUID stateID) {
        this.origin = origin;
        this.end = end;
        this.stateID = stateID;
    }

    public AreaPos origin() {
        return origin;
    }
    public AreaPos end() {
        return end;
    }
    public UUID stateID() {
        return stateID;
    }

    @LuaFunction
    public int width() {
        return (end.x - origin.x) + 1;
    }

    @LuaFunction
    public int height() {
        return (origin.y - end.y) + 1;
    }
}

package cn.oillusions.cct_ipanel.foundation;

import dan200.computercraft.api.lua.LuaFunction;

import java.util.UUID;

public record InteractivePanelStructure(
    AreaPos origin,
    AreaPos end,
    UUID stateID
) {
    @LuaFunction
    public int width() {
        return end.x - origin.x;
    }

    @LuaFunction
    public int height() {
        return end.y - origin.y;
    }
}

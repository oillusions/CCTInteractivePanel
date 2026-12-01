package cn.oillusions.cct_ipanel.foundation;

import java.util.UUID;

public record InteractivePanelStructure(
    AreaPos origin,
    AreaPos end,
    UUID stateID
) {
    public int width() {
        return (end.x - origin.x) + 1;
    }

    public int height() {
        return (origin.y - end.y) + 1;
    }
}

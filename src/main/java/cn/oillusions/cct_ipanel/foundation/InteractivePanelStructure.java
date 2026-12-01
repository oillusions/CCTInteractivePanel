package cn.oillusions.cct_ipanel.foundation;

import java.util.UUID;

public class InteractivePanelStructure {
    public AreaPos origin;
    public AreaPos size;
    public UUID stateID;

    public InteractivePanelStructure(
        AreaPos origin,
        AreaPos size,
        UUID stateID
    ) {
        this.origin = origin;
        this.size = size;
        this.stateID = stateID;
    }
}

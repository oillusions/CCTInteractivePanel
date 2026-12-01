package cn.oillusions.cct_ipanel.foundation;

import java.util.UUID;

public class InteractivePanelStructure {
    public AreaPos origin;
    public UUID stateID;

    public InteractivePanelStructure(
        AreaPos origin,
        UUID stateID
    ) {
        this.origin = origin;
        this.stateID = stateID;
    }
}

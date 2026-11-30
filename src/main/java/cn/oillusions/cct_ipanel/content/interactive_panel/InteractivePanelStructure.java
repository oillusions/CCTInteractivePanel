package cn.oillusions.cct_ipanel.content.interactive_panel;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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

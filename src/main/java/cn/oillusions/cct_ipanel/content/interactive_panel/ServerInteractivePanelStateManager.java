package cn.oillusions.cct_ipanel.content.interactive_panel;

import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class ServerInteractivePanelStateManager extends InteractivePanelStateManager {
    @Nullable
    public InteractivePanelState allocState() {
        UUID newID = UUID.randomUUID();
        return getState(newID);
    }
}

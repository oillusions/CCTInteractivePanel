package cn.oillusions.cct_ipanel.foundation.network;

import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class ServerInteractivePanelStateManager extends InteractivePanelStateManager {
    @Nullable
    public InteractivePanelState allocState() {
        UUID newID = UUID.randomUUID();
        return getState(newID);
    }
}

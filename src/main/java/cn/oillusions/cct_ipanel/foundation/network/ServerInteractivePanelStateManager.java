package cn.oillusions.cct_ipanel.foundation.network;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.ServerPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public class ServerInteractivePanelStateManager extends InteractivePanelStateManager {
    @Nullable
    public InteractivePanelState allocState() {
        UUID newID = UUID.randomUUID();
        InteractivePanelState newState = new InteractivePanelState(newID, this);
        states.put(newID, newState);
        if (states.containsKey(newID)) {
            return newState;
        }
        return null;
    }

    @Override
    @Nullable
    public InteractivePanelState getState(@NonNull UUID stateID) {
        return states.get(stateID);
    }

    @Override
    public void sync(InteractivePanelSyncPacketPayload payload, IPayloadContext context) {
        if (context instanceof ServerPayloadContext) {
            sync(payload.tag());
        }
    }

    protected void sync(@NotNull Tag content) {
        if (content instanceof CompoundTag syncTag) {
            if (syncTag.get("removes") instanceof  ListTag removes) {
                for (Tag tag : removes) {
                    if (tag instanceof CompoundTag contentTag) {
                        if (contentTag.hasUUID("id")) {
                            UUID stateID = contentTag.getUUID("id");
                            states.remove(stateID);
                        }
                    }
                }
            }

            if (syncTag.get("updates") instanceof ListTag updates) {
                for (Tag tag : updates) {
                    if (tag instanceof CompoundTag stateTag) {
                        if (!stateTag.contains("id")) continue;
                        UUID id = stateTag.getUUID("id");
                        InteractivePanelState state = getState(id);
                        if (state == null) {
                            CCTInteractivePanel.LOGGER.warn("获取交互面板状态示例异常");
                        } else {
                            if (!stateTag.contains("content")) continue;
                            Tag contentTag = stateTag.get("content");
                            if (contentTag != null) {
                                state.decode(contentTag);
                            }
                        }
                    }
                }
            }
        }
    }
}

package cn.oillusions.cct_ipanel.foundation.network;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.ClientPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.ServerPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class InteractivePanelStateManager {
    protected final Map<UUID, InteractivePanelState> states = new HashMap<>();
    protected final Set<InteractivePanelState> dirtySet = new HashSet<>();
    protected final Set<InteractivePanelState> removeSet = new HashSet<>();

    public InteractivePanelStateManager() {}

    @Nullable
    public InteractivePanelState getState(UUID stateID) {
        if (stateID == null) return null;
        if (!states.containsKey(stateID)) {
            InteractivePanelState newState = new InteractivePanelState(stateID, this);
            states.put(stateID, newState);
            if (states.containsKey(stateID)) {
                return newState;
            }
            return null;
        }
        return states.get(stateID);
    }

    public void setDirty(@NotNull InteractivePanelState state) {
        if (states.containsKey(state.ID())) {
            dirtySet.add(state);
        }
    }
    public void setDirty(UUID id) {
        if (states.containsKey(id)) {
            dirtySet.add(states.get(id));
        }
    }

    public void clearDirty(@NotNull InteractivePanelState state) {
        dirtySet.remove(state);
    }

    public void clearDirty(UUID ID) {
        if (states.containsKey(ID)) {
            dirtySet.remove(states.get(ID));
        }
    }

    public void remove(@NotNull InteractivePanelState state) {
        if (states.containsKey(state.ID())) {
            removeSet.add(state);
        }
    }

    public void remove(UUID id) {
        if (states.containsKey(id)) {
            removeSet.add(states.get(id));
        }
    }

    public void sync() {
        if (removeSet.isEmpty() && dirtySet.isEmpty()) return;

        CompoundTag syncTag = new CompoundTag();

        if (!removeSet.isEmpty()) {
            ListTag removes = new ListTag();
            for (InteractivePanelState state : removeSet) {
                CompoundTag content = new CompoundTag();
                content.putUUID("id", state.ID());
                removes.add(content);
                states.remove(state.ID());
                dirtySet.remove(state);
            }
            removeSet.clear();
            syncTag.put("removes", removes);
        }

        if (!dirtySet.isEmpty()) {
            ListTag updates = new ListTag();
            for (InteractivePanelState state : dirtySet) {
                CompoundTag stateTag = new CompoundTag();

                stateTag.putUUID("id", state.ID());
                stateTag.put("content", state.sync(false));
                updates.add(stateTag);
                state.clearDirtyAll();
            }
            dirtySet.clear();
            syncTag.put("updates", updates);
        }

        PacketDistributor.sendToAllPlayers(new InteractivePanelSyncPacketPayload(syncTag));
    }

    public void sync(InteractivePanelSyncPacketPayload payload, IPayloadContext context) {
        if (context instanceof ServerPayloadContext) {
            sync(payload.tag());
        } else if (context instanceof ClientPayloadContext) {
            sync(payload.tag());

        }
    }

    protected void sync(@NotNull Tag content) {
        if (content.getType() == CompoundTag.TYPE) {
            CompoundTag syncTag = (CompoundTag) content;

            if (syncTag.contains("removes")) {
                Tag removesTag = syncTag.get("removes");
                if (removesTag != null) {
                    if (removesTag.getType() == ListTag.TYPE) {
                        ListTag removes = (ListTag) removesTag;
                        for (Tag tag : removes) {
                            if (tag.getType() == CompoundTag.TYPE) {
                                CompoundTag contentTag = (CompoundTag) tag;
                                if (contentTag.hasUUID("id")) {
                                    UUID stateID = contentTag.getUUID("id");
                                    states.remove(stateID);
                                }
                            }
                        }
                    }
                }
            }

            if (syncTag.contains("updates")) {
                Tag updatesTag = syncTag.get("updates");
                if (updatesTag != null) {
                    if (updatesTag.getType() == ListTag.TYPE) {
                        ListTag updates = (ListTag) updatesTag;
                        for (Tag tag : updates) {
                            if (tag.getType() == CompoundTag.TYPE) {
                                CompoundTag stateTag = (CompoundTag) tag;

                                if (!stateTag.contains("id")) continue;
                                UUID id = stateTag.getUUID("id");
                                InteractivePanelState state = getState(id);
                                if (state == null) {
                                    CCTInteractivePanel.LOGGER.warn("获取交互面板状态示例异常");
                                } else {
                                    if (!stateTag.contains("content")) continue;
                                    Tag contentTag = stateTag.get("content");
                                    if (contentTag != null) {
                                        state.sync(contentTag);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}



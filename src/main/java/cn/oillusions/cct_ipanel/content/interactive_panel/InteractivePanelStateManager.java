package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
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
    protected final Map<UUID, InteractivePanelState> interactivePanelStates = new HashMap<>();
    protected final Map<InteractivePanelState, UUID> reverses = new HashMap<>();
    protected final Set<InteractivePanelState> dirtyQueue = new HashSet<>();
    protected final Set<InteractivePanelState> removeQueue = new HashSet<>();

    public InteractivePanelStateManager() {}

    @Nullable
    public InteractivePanelState getState(UUID stateID) {
        if (stateID == null) return null;
        if (!interactivePanelStates.containsKey(stateID)) {
            InteractivePanelState newState = new InteractivePanelState(stateID, this);
            interactivePanelStates.put(stateID, newState);
            if (interactivePanelStates.containsKey(stateID)) {
                reverses.put(newState, stateID);
                return newState;
            }
            return null;
        }
        return interactivePanelStates.get(stateID);
    }

    public void setDirty(InteractivePanelState state) {
        dirtyQueue.add(state);
    }
    public void setDirty(UUID id) {
        if (interactivePanelStates.containsKey(id)) {
            dirtyQueue.add(interactivePanelStates.get(id));
        }
    }

    public void remove(InteractivePanelState state) {
        if (interactivePanelStates.containsValue(state)) {
            removeQueue.add(state);
        }
    }

    public void remove(UUID id) {
        if (interactivePanelStates.containsKey(id)) {
            removeQueue.add(interactivePanelStates.get(id));
        }
    }

    public void sync() {
        if (removeQueue.isEmpty() && dirtyQueue.isEmpty()) return;

        CompoundTag syncTag = new CompoundTag();
        ListTag removes = new ListTag();
        for (InteractivePanelState state : removeQueue) {
            CompoundTag content = new CompoundTag();
            content.putUUID("id", reverses.get(state));
            removes.add(content);
            dirtyQueue.remove(state);
            removeQueue.remove(state);
            interactivePanelStates.remove(reverses.get(state));
            reverses.remove(state);
        }
        if (!removes.isEmpty()) {
            syncTag.put("removes", removes);
        }

        ListTag updates = new ListTag();
        for (InteractivePanelState state : dirtyQueue) {
            CompoundTag stateTag = new CompoundTag();

            stateTag.putUUID("id", state.ID());
            stateTag.put("content", state.sync(false));
            updates.add(stateTag);
            state.clearDirty();
            dirtyQueue.remove(state);
        }
        if (!updates.isEmpty()) {
            syncTag.put("updates", updates);
        }

        PacketDistributor.sendToAllPlayers(new InteractivePanelSyncPacketPayload(syncTag));
    }

    public void sync(InteractivePanelSyncPacketPayload payload, IPayloadContext context) {
        if (context instanceof ServerPayloadContext) {
            CCTInteractivePanel.LOGGER.debug("接收到来自客户端的同步包: {}", payload.tag().getAsString());
            sync(payload.tag());
        } else if (context instanceof ClientPayloadContext) {
            CCTInteractivePanel.LOGGER.debug("接收到来自服务端的同步包: {}", payload.tag().getAsString());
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
                                    reverses.remove(interactivePanelStates.remove(stateID));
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



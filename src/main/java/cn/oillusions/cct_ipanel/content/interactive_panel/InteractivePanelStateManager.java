package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.neoforged.fml.util.thread.EffectiveSide;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.ClientPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.ServerPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class InteractivePanelStateManager {
    private static InteractivePanelStateManager client;
    private static InteractivePanelStateManager server;

    private final Map<Long, InteractivePanelState> interactivePanelStates = new HashMap<>();
    private final Map<InteractivePanelState, Long> reverses = new HashMap<>();
    private long counter = 0;
    private final Set<InteractivePanelState> dirtyQueue = new HashSet<>();
    private final Set<InteractivePanelState> removeQueue = new HashSet<>();

    public static InteractivePanelStateManager getInstance() {
        if (EffectiveSide.get().isClient()) {
            if (client == null) {
                client = new InteractivePanelStateManager();
            }
            return client;
        } else {
            if (server == null) {
                server = new InteractivePanelStateManager();
            }
            return server;
        }
    }

    public InteractivePanelStateManager() {}

    @Nullable
    public InteractivePanelState allocState() {
        long newID = counter++;
        return addState(newID);
    }

    @Nullable
    protected InteractivePanelState addState(long ID) {
        InteractivePanelState newState = new InteractivePanelState(ID);
        interactivePanelStates.put(ID, newState);
        if (interactivePanelStates.containsKey(ID)) {
            reverses.put(newState, ID);
            return newState;
        }
        return null;
    }

    public void setDirty(InteractivePanelState state) {
        dirtyQueue.add(state);
    }
    public void setDirty(long id) {
        if (interactivePanelStates.containsKey(id)) {
            dirtyQueue.add(interactivePanelStates.get(id));
        }
    }

    public void remove(InteractivePanelState state) {
        if (interactivePanelStates.containsValue(state)) {
            removeQueue.add(state);
        }
    }

    public void remove(long id) {
        if (interactivePanelStates.containsKey(id)) {
            removeQueue.add(interactivePanelStates.get(id));
        }
    }

    public void sync() {
        if (removeQueue.isEmpty() && dirtyQueue.isEmpty()) return;
        for (InteractivePanelState state : removeQueue) {
            dirtyQueue.remove(state);
            removeQueue.remove(state);
            interactivePanelStates.remove(reverses.get(state));
            reverses.remove(state);
        }

        ListTag stateTags = new ListTag();
        for (InteractivePanelState state : dirtyQueue) {
            CompoundTag stateTag = new CompoundTag();

            stateTag.putLong("id", state.ID());
            stateTag.put("content", state.sync());
            stateTags.add(stateTag);
            state.clearDirty();
            dirtyQueue.remove(state);
        }

        PacketDistributor.sendToAllPlayers(new InteractivePanelSyncPacketPayload(stateTags));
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
        if (content.getType() == ListTag.TYPE) {
            ListTag stateTags = (ListTag) content;

            for (Tag tag : stateTags) {
                if (tag.getType() == CompoundTag.TYPE) {
                    CompoundTag stateTag = (CompoundTag) tag;

                    if (!stateTag.contains("id")) continue;
                    if (!stateTag.contains("content")) continue;
                    long id = stateTag.getLong("id");
                    if (!interactivePanelStates.containsKey(id)) {
                        if (addState(id) == null) {
                            CCTInteractivePanel.LOGGER.warn("添加交互面板状态异常");
                            continue;
                        }
                    }
                    InteractivePanelState state = interactivePanelStates.get(id);
                    state.sync(stateTag.get("content"));
                }
            }
        }
    }
}



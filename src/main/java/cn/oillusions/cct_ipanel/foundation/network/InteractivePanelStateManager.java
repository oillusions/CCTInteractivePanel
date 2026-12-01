package cn.oillusions.cct_ipanel.foundation.network;

import cn.oillusions.cct_ipanel.foundation.InteractivePanelState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class InteractivePanelStateManager {
    protected final Map<UUID, InteractivePanelState> states = new HashMap<>();
    protected final Set<InteractivePanelState> dirtySet = new HashSet<>();
    protected final Set<InteractivePanelState> removeSet = new HashSet<>();

    public InteractivePanelStateManager() {}

    @Nullable
    public InteractivePanelState getState(@NotNull UUID stateID) { return null; };

    public void clearDirty(@NotNull UUID ID) {
        if (states.containsKey(ID)) {
            dirtySet.remove(states.get(ID));
        }
    }

    public void remove(@NotNull InteractivePanelState state) {
        if (states.containsKey(state.getID())) {
            removeSet.add(state);
        }
    }

    public void remove(@NotNull UUID id) {
        if (states.containsKey(id)) {
            removeSet.add(states.get(id));
        }
    }

    public void sync(@NotNull InteractivePanelState state) {
        if (states.containsKey(state.getID())) {
            dirtySet.add(state);
        }
        sync(false);
    }

    public void sync(InteractivePanelSyncPacketPayload payload, IPayloadContext context) {};

    public void sync(boolean full) {
        if (removeSet.isEmpty() && dirtySet.isEmpty()) return;

        CompoundTag syncTag = new CompoundTag();

        if (!full && !removeSet.isEmpty()) {
            ListTag removes = new ListTag();
            for (InteractivePanelState state : removeSet) {
                CompoundTag content = new CompoundTag();
                content.putUUID("id", state.getID());
                removes.add(content);
                states.remove(state.getID());
                dirtySet.remove(state);
            }
            removeSet.clear();
            syncTag.put("removes", removes);
        }

        if (!dirtySet.isEmpty()) {
            ListTag updates = new ListTag();
            for (InteractivePanelState state : dirtySet) {
                CompoundTag stateTag = new CompoundTag();

                stateTag.putUUID("id", state.getID());
                stateTag.put("content", state.encode(false));
                updates.add(stateTag);
                state.markSynced();
            }
            dirtySet.clear();
            syncTag.put("updates", updates);
        }

        PacketDistributor.sendToAllPlayers(new InteractivePanelSyncPacketPayload(syncTag));
    }
}



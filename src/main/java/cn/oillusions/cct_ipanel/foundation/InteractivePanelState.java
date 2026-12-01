package cn.oillusions.cct_ipanel.foundation;

import cn.oillusions.cct_ipanel.AllCodecs;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.element.Element;
import cn.oillusions.cct_ipanel.foundation.network.InteractivePanelStateManager;
import cn.oillusions.cct_ipanel.util.Cycle;
import net.minecraft.nbt.*;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class InteractivePanelState {
    public static final int FRAME_COUNT = 2;

    private final UUID ID;
    private final InteractivePanelStateManager manager;
    private final Cycle<Map<String, Element>> frames = new Cycle<>();
    private final Set<Element> dirtySet = new HashSet<>();
    private final Set<Element> removeSet = new HashSet<>();
    private Map<String, Element> prevFrame;
    private Map<String, Element> frame;
    private boolean isImmediate = false;

    public InteractivePanelState(UUID ID, InteractivePanelStateManager manager) {
        this.ID = ID;
        this.manager = manager;
        initFrames();
        frame = frames.next();
    }

    @SuppressWarnings("unchecked")
    public <E extends Element> E addElement(@NotNull String ID, @NotNull E element) {
        if (frame.containsKey(ID)) {
            var oldElement = frame.get(ID);
            if (element.getClass().isInstance(oldElement.getClass())) {
                return (E) oldElement;
            }
        }
        frame.put(ID, element);
        if (!frame.containsKey(ID)) {
            return null;
        }
        element.setState(this);
        element.setID(ID);
        return element;
    }

    public void setRemove(@NotNull Element element) {
        if (frame.containsKey(element.getID())) {
            removeSet.add(element);
        }
        frame.remove(element.getID());
    }

    public void setRemove(@NotNull String ID) {
        if (frame.containsKey(ID)) {
            removeSet.add(frame.get(ID));
        }
        frame.remove(ID);
    }

    public boolean contains(@NotNull Element element) {
        return !frame.containsKey(element.getID());
    }

    public boolean contains(@NotNull String ID) {
        return !frame.containsKey(ID);
    }

    public boolean isImmediate() {
        return isImmediate;
    }

    protected void initFrames() {
        while (frames.container.size() < FRAME_COUNT) {
            frames.container.add(new HashMap<>());
        }
    }

    public void enableImmediate() {
        isImmediate = true;
    }

    public void disableImmediate() {
        isImmediate = false;
    }

    public void flush() {
        var prev = prevFrame;
        var curr = frame;
        if (prev == null) {
            dirtySet.addAll(curr.values());
        } else {
            for (var element : curr.values()) {
                var oldElement = prev.get(element.getID());
                if (oldElement != null) {
                    if (oldElement.equals(element)) {
                        continue;
                    }
                }
                dirtySet.add(element);
            }
            if (isImmediate) {
                for (var element : prev.values()) {
                    if (!curr.containsKey(element.getID())) {
                        removeSet.add(element);
                    }
                }
            }
        }

        prevFrame = frame;
        frame = frames.next();
        frame.clear();
        if (!isImmediate) {
            frame.putAll(prevFrame);
        }

        manager.sync(this);
    }

    public CompoundTag encode(boolean full) {
        CompoundTag syncTag = new CompoundTag();

        ListTag removesTag = new ListTag();
        if (!full && !removeSet.isEmpty()) {
            for (Element element : removeSet) {
                CompoundTag content = new CompoundTag();
                content.putString("id", element.getID());
                removesTag.add(content);
            }
            syncTag.put("removes", removesTag);
        }

        ListTag updatesTag = new ListTag();
        for (Element element : full ? frame.values() : dirtySet) {
            AllCodecs.ELEMENT_CODEC.encodeStart(NbtOps.INSTANCE, element)
                .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                .ifPresent(t -> {
                    CompoundTag elementTag = new CompoundTag();
                    elementTag.putString("id", element.getID());
                    elementTag.put("content", t);
                    updatesTag.add(elementTag);
                });
        }
        if (!updatesTag.isEmpty()) {
            syncTag.put("updates", updatesTag);
        }

        return syncTag;
    }

    public void markSynced() {
        removeSet.clear();

        if (isImmediate) {
            frame.values().removeIf(element -> !dirtySet.contains(element));
        }
        dirtySet.clear();
    }

    public void decode(@NotNull Tag content) {
        if (content instanceof CompoundTag syncTag) {
            if (syncTag.get("removes") instanceof ListTag removes) {
                for (Tag tag : removes) {
                    if (tag instanceof CompoundTag memberTag) {
                        if (memberTag.contains("id")) {
                            String id = memberTag.getString("id");
                            frame.remove(id);
                        }
                    }
                }
            }

            if (syncTag.get("updates") instanceof ListTag updates) {
                for (Tag tag : updates) {
                    if (tag instanceof CompoundTag elementTag) {
                        if (!elementTag.contains("id")) continue;
                        if (!elementTag.contains("content")) continue;
                        String id = elementTag.getString("id");

                        AllCodecs.ELEMENT_CODEC.decode(NbtOps.INSTANCE, elementTag.get("content"))
                            .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                            .ifPresent(element -> frame.put(id, element.getFirst()));
                    }
                }
            }
        }
    }

    public Map<String, Element> elements() {
        return new HashMap<>(frame);
    }

    public UUID getID() {
        return ID;
    }
}

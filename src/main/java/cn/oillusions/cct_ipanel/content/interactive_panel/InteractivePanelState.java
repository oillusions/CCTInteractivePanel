package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.AllCodecs;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import net.minecraft.nbt.*;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class InteractivePanelState {
    private final UUID ID;
    private final InteractivePanelStateManager manager;
    private final Map<Long, Element> elements = new HashMap<>();
    private long counter = 0;
    private final Set<Element> dirtySet = new HashSet<>();
    private final Set<Element> removeSet = new HashSet<>();
    private boolean isImmediate = false;

    public InteractivePanelState(UUID ID, InteractivePanelStateManager manager) {
        this.ID = ID;
        this.manager = manager;
    }

    public boolean isImmediate() {
        return isImmediate;
    }

    public void enableImmediate() {
        isImmediate = true;
    }

    public void disableImmediate() {
        isImmediate = false;
    }

    public void flush() {
        if (isImmediate) {
            counter = 0;
        }
    }

    public <E extends Element> Element addElement(@NotNull E element) {
        long newID = counter++;
        if (!isImmediate) {
            elements.put(newID, element);
            if (!elements.containsKey(newID)) {
                return null;
            }
        } else {
            if (elements.containsKey(newID)) {
                if (elements.get(newID).equals(element)) {
                    return elements.get(newID);
                }
            }
            elements.put(newID, element);
            if (!elements.containsKey(newID)) {
                return null;
            }
        }
        element.setState(this);
        element.setID(newID);
        element.setDirty();
        return element;
    }

    public void setRemove(@NotNull Element element) {
        if (elements.containsKey(element.ID())) {
            removeSet.add(element);
        }
    }

    public void setRemove(long ID) {
        if (elements.containsKey(ID)) {
            removeSet.add(elements.get(ID));
        }
    }

    public boolean isRemove(@NotNull Element element) {
        return removeSet.contains(element) || !elements.containsKey(element.ID());
    }

    public boolean isRemove(long ID) {
        if (elements.containsKey(ID)) {
            return removeSet.contains(elements.get(ID));
        }
        return true;
    }

    public void setDirty(@NotNull Element element) {
        if (elements.containsKey(element.ID())) {
            dirtySet.add(element);
        }
        manager.setDirty(this);
    }

    public void setDirty(long ID) {
        if (elements.containsKey(ID)) {
            dirtySet.add(elements.get(ID));
        }
        manager.setDirty(this);
    }

    public void clearDirty(@NotNull Element element) {
        dirtySet.remove(element);
        if (dirtySet.isEmpty()) {
            manager.clearDirty(this);
        }
    }

    public void clearDirty(long ID) {
        if (elements.containsKey(ID)) {
            dirtySet.remove(elements.get(ID));
            if (dirtySet.isEmpty()) {
                manager.clearDirty(this);
            }
        }
    }

    public boolean isDirty(@NotNull Element element) {
        return dirtySet.contains(element);
    }

    public boolean isDirty(long ID) {
        if (elements.containsKey(ID)) {
            return dirtySet.contains(elements.get(ID));
        }
        return false;
    }

    public boolean isDirtyAll() {
        return !dirtySet.isEmpty();
    }

    public void clearDirtyAll() {
        dirtySet.clear();
    }

    public Tag sync(boolean fullUpdate) {
        CompoundTag syncTag = new CompoundTag();

        if (isImmediate) {
            elements.values().removeIf(element -> !dirtySet.contains(element));
        }
        if (!removeSet.isEmpty()) {
            ListTag removesTag = new ListTag();
            for (Element element : removeSet) {
                CompoundTag content = new CompoundTag();
                long ID = element.ID();
                content.putLong("id", ID);
                removesTag.add(content);
                elements.remove(ID);
                dirtySet.remove(element);
            }
            removeSet.clear();
            syncTag.put("removes", removesTag);
        }

        ListTag updatesTag = new ListTag();
        if (fullUpdate) {
            for (Element element : elements.values()) {
                AllCodecs.ELEMENT_CODEC.encodeStart(NbtOps.INSTANCE, element)
                    .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                    .ifPresent(t -> {
                        CompoundTag elementTag = new CompoundTag();

                        elementTag.putLong("id", element.ID());
                        elementTag.put("content", t);

                        updatesTag.add(elementTag);
                    });
            }
        } else {
            for (var element : dirtySet) {
                AllCodecs.ELEMENT_CODEC.encodeStart(NbtOps.INSTANCE, element)
                    .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                    .ifPresent(t -> {
                        CompoundTag elementTag = new CompoundTag();

                        elementTag.putLong("id", element.ID());
                        elementTag.put("content", t);

                        updatesTag.add(elementTag);
                    });
            }
            dirtySet.clear();
        }
        if (!updatesTag.isEmpty()) {
            syncTag.put("updates", updatesTag);
        }

        return syncTag;
    }

    public void sync(@NotNull Tag content) {
        if (content.getType() == CompoundTag.TYPE) {
            CompoundTag syncTag = (CompoundTag) content;

            if (syncTag.contains("removes")) {
                Tag removesTag = syncTag.get("removes");
                if (removesTag != null) {
                    if (removesTag.getType() == ListTag.TYPE) {
                        ListTag removes = (ListTag) removesTag;
                        for (Tag tag : removes) {
                            if (tag.getType() == CompoundTag.TYPE) {
                                CompoundTag memberTag = (CompoundTag) tag;
                                if (memberTag.contains("id")) {
                                    long id = memberTag.getLong("id");
                                    elements.remove(id);
                                }
                            }
                        }
                    }
                }
            }

            if (syncTag.contains("updates")) {
                Tag updatesTag = syncTag.get("updates");
                if (updatesTag != null) {
                    ListTag updates = (ListTag) updatesTag;
                    for (Tag tag : updates) {
                        if (tag.getType() == CompoundTag.TYPE) {
                            CompoundTag elementTag = (CompoundTag) tag;

                            if (!elementTag.contains("id")) continue;
                            if (!elementTag.contains("content")) continue;
                            long id = elementTag.getLong("id");

                            AllCodecs.ELEMENT_CODEC.decode(NbtOps.INSTANCE, elementTag.get("content"))
                                .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                                .ifPresent(element -> elements.put(id, element.getFirst()));
                        }
                    }
                }
            }
        }
    }

    public Map<Long, Element> elements() {
        return new HashMap<>(elements);
    }

    public UUID ID() {
        return ID;
    }
}

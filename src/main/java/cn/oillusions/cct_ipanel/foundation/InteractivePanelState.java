package cn.oillusions.cct_ipanel.foundation;

import cn.oillusions.cct_ipanel.AllCodecs;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.element.Element;
import cn.oillusions.cct_ipanel.foundation.network.InteractivePanelStateManager;
import net.minecraft.nbt.*;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class InteractivePanelState {
    private final UUID ID;
    private final InteractivePanelStateManager manager;
    private final Map<String, Element> elements = new HashMap<>();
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
    }

    @SuppressWarnings("unchecked")
    public <E extends Element> E addElement(@NotNull String ID, @NotNull E element) {
        if (!isImmediate) {
            elements.put(ID, element);
            if (!elements.containsKey(ID)) {
                return null;
            }
        } else {
            if (elements.containsKey(ID)) {
                var oldElement = elements.get(ID);
                if (oldElement != null) {
                    if (oldElement.getClass().isInstance(element)) {
                        if (oldElement.equals(element)) {
                            return (E) element.getClass().cast(oldElement);
                        }
                    }
                }
            }
            elements.put(ID, element);
            if (!elements.containsKey(ID)) {
                return null;
            }
        }
        element.setState(this);
        element.setID(ID);
        element.setDirty();
        return element;
    }

    public void setRemove(@NotNull Element element) {
        if (elements.containsKey(element.getID())) {
            removeSet.add(element);
        }
    }

    public void setRemove(@NotNull String ID) {
        if (elements.containsKey(ID)) {
            removeSet.add(elements.get(ID));
        }
    }

    public boolean isRemove(@NotNull Element element) {
        return removeSet.contains(element) || !elements.containsKey(element.getID());
    }

    public boolean isRemove(@NotNull String ID) {
        if (elements.containsKey(ID)) {
            return removeSet.contains(elements.get(ID));
        }
        return true;
    }

    public void setDirty(@NotNull Element element) {
        if (elements.containsKey(element.getID())) {
            dirtySet.add(element);
        }
        manager.setDirty(this);
    }

    public void setDirty(@NotNull String ID) {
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

    public void clearDirty(@NotNull String ID) {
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

    public boolean isDirty(@NotNull String ID) {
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
                String ID = element.getID();
                content.putString("id", ID);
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

                        elementTag.putString("id", element.getID());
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

                        elementTag.putString("id", element.getID());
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
                                    String id = memberTag.getString("id");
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
                            String id = elementTag.getString("id");

                            AllCodecs.ELEMENT_CODEC.decode(NbtOps.INSTANCE, elementTag.get("content"))
                                .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                                .ifPresent(element -> elements.put(id, element.getFirst()));
                        }
                    }
                }
            }
        }
    }

    public Map<String, Element> elements() {
        return new HashMap<>(elements);
    }

    public UUID ID() {
        return ID;
    }
}

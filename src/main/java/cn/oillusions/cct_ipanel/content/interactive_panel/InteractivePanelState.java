package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.AllCodecs;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import net.minecraft.nbt.*;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InteractivePanelState {
    private final UUID ID;
    private final InteractivePanelStateManager manager;
    private final Map<Long, Element> elements = new HashMap<>();
    private long counter = 0;

    public InteractivePanelState(UUID ID, InteractivePanelStateManager manager) {
        this.ID = ID;
        this.manager = manager;
    }

    public <E extends Element> Element addElement(@NotNull E element) {
        long newID = counter++;
        elements.put(newID, element);
        if (!elements.containsKey(newID)) {
            return null;
        }
        element.setState(this);
        element.setID(newID);
        CCTInteractivePanel.getStateManager().setDirty(this);
        return element;
    }

    public void setDirty() {
        manager.setDirty(this);
    }

    public void clearDirty() {
        for (Element element : elements.values()) {
            element.clearDirty();
        }
    }

    public Tag sync(boolean fullUpdate) {
        ListTag elementTags = new ListTag();
        for (var entry : elements.entrySet()) {
            if (entry.getValue().isDirty || fullUpdate) {
                AllCodecs.ELEMENT_CODEC.encodeStart(NbtOps.INSTANCE, entry.getValue())
                    .resultOrPartial(CCTInteractivePanel.LOGGER::warn)
                    .ifPresent(t -> {
                        CompoundTag elementTag = new CompoundTag();

                        elementTag.putLong("id", entry.getKey());
                        elementTag.put("content", t);

                        elementTags.add(elementTag);
                    });
            }
        }
        return elementTags;
    }

    public void sync(@NotNull Tag content) {
        if (content.getType() == ListTag.TYPE) {
            ListTag elementTags = (ListTag) content;
            for (Tag tag : elementTags) {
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

    public Map<Long, Element> elements() {
        return new HashMap<>(elements);
    }

    public UUID ID() {
        return ID;
    }
}

package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class AllTypes {
    public static final ResourceKey<Registry<ElementType<?>>> ELEMENT_TYPE_KEY = ResourceKey.createRegistryKey(
        CCTInteractivePanel.modLoc("element_type")
    );

}

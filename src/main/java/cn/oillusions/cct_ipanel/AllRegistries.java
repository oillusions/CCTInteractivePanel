package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import net.minecraft.core.Registry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

@EventBusSubscriber(modid = CCTInteractivePanel.ID)
public class AllRegistries {
    public static final Registry<ElementType<?>> ELEMENTS = new RegistryBuilder<>(AllTypes.ELEMENT_TYPE_KEY)
        .sync(false)
        .create();

    @SubscribeEvent
    public static void onRegisterRegistry(NewRegistryEvent event) {
        event.register(ELEMENTS);
    }
}

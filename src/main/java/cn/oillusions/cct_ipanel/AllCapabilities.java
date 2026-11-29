package cn.oillusions.cct_ipanel;

import dan200.computercraft.api.peripheral.PeripheralCapability;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = CCTInteractivePanel.ID)
public class AllCapabilities {
    @SubscribeEvent
    public static void onCapacityRegister(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
            PeripheralCapability.get(),
            AllBlockEntities.INTERACTIVE_PANEL_BLOCK_ENTITY.get(),
            (be, d) -> be.setupPeripheral()
        );
    }
}

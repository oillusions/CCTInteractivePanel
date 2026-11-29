package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelStateManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = CCTInteractivePanel.ID)
public class ServerEvents {

    @SubscribeEvent
    public static void onTickEvent(ServerTickEvent.Pre event) {
        InteractivePanelStateManager.getInstance().sync();
    }
}

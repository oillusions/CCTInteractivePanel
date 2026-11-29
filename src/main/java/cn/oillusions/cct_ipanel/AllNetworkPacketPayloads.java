package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelStateManager;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelSyncPacketPayload;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.ClientPayloadContext;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.handling.ServerPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber
public class AllNetworkPacketPayloads {

    @SubscribeEvent
    public static void onRegisterNetWorkPacketPayload(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playBidirectional(
            InteractivePanelSyncPacketPayload.TYPE,
            InteractivePanelSyncPacketPayload.CODEC,
            new DirectionalPayloadHandler<>(
                InteractivePanelStateManager.getInstance()::sync,
                InteractivePanelStateManager.getInstance()::sync
            )
        );
    }
}

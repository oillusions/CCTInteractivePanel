package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.foundation.network.ClientInteractivePanelStateManager;
import cn.oillusions.cct_ipanel.foundation.network.InteractivePanelStateManager;
import cn.oillusions.cct_ipanel.foundation.network.ServerInteractivePanelStateManager;
import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.util.thread.EffectiveSide;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

@Mod(CCTInteractivePanel.ID)
public class CCTInteractivePanel {
    public static final String ID = "cct_ipanel";
    public static final Component NAME = Component.translatable(ID + ".name");
    public static final Logger LOGGER = LogUtils.getLogger();

    private static ServerInteractivePanelStateManager serverManager;
    private static ClientInteractivePanelStateManager clientManager;

    @NotNull
    public static InteractivePanelStateManager getStateManager() {
        if (EffectiveSide.get().isServer()) {
            if (serverManager == null) {
                serverManager = new ServerInteractivePanelStateManager();
            }
            return serverManager;
        } else {
            if (clientManager == null) {
                clientManager = new ClientInteractivePanelStateManager();
            }
            return clientManager;
        }
    }

    @NotNull
    public static InteractivePanelStateManager getStateManager(Level level) {
        if (level instanceof ServerLevel) {
            if (serverManager == null) {
                serverManager = new ServerInteractivePanelStateManager();
            }
            return serverManager;
        } else {
            if (clientManager == null) {
                clientManager = new ClientInteractivePanelStateManager();
            }
            return clientManager;
        }
    }

    @NotNull
    public static ResourceLocation modLoc(@NotNull String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    public CCTInteractivePanel(IEventBus modEventBus, ModContainer modContainer) {
        AllBlocks.register(modEventBus);
        AllBlockEntities.register(modEventBus);
        AllItems.register(modEventBus);
        AllCreativeModeTabs.register(modEventBus);
        AllElements.register(modEventBus);
    }
}

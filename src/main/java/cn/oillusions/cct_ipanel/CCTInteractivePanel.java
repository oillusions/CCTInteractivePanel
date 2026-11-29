package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelStateManager;
import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.util.thread.EffectiveSide;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Mod(CCTInteractivePanel.ID)
public class CCTInteractivePanel {
    public static final String ID = "cct_ipanel";
    public static final Component NAME = Component.translatable(ID + ".name");
    public static final Logger LOGGER = LogUtils.getLogger();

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

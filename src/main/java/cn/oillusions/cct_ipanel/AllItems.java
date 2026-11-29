package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.item.InteractiveTabletItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public class AllItems {
    private static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(CCTInteractivePanel.ID);

    public static final DeferredHolder<Item, BlockItem> INTERACTIVE_PANEL_BLOCK_ITEM = REGISTER.register(
        "interactive_panel_block", () -> new BlockItem(AllBlocks.INTERACTIVE_PANEL_BLOCK.get(), new Item.Properties())
    );

    public static final DeferredHolder<Item, InteractiveTabletItem> INTERACTIVE_TABLET_ITEM = REGISTER.register(
        "interactive_tablet", () -> new InteractiveTabletItem(new Item.Properties())
    );


    private AllItems() {};

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
        registerDisplayItems();
    }

    private static void registerDisplayItem(@NotNull DeferredHolder<Item, ?> item) {
        AllCreativeModeTabs.put(item::get);
    }

    private static void registerDisplayItems() {
        registerDisplayItem(INTERACTIVE_PANEL_BLOCK_ITEM);
        registerDisplayItem(INTERACTIVE_TABLET_ITEM);
    }
}

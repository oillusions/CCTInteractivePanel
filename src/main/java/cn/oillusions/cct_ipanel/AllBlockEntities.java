package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllBlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(
        Registries.BLOCK_ENTITY_TYPE, CCTInteractivePanel.ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<InteractivePanelBlockEntity>> INTERACTIVE_PANEL_BLOCK_ENTITY = REGISTER.register(
        "interactive_panel_block", () -> BlockEntityType.Builder
            .of(InteractivePanelBlockEntity::new, AllBlocks.INTERACTIVE_PANEL_BLOCK.get())
            .build(null)
    );


    private AllBlockEntities() {}

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}

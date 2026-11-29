package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.block.InteractivePanelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllBlocks {
    private static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(CCTInteractivePanel.ID);


    public static final DeferredHolder<Block, InteractivePanelBlock> INTERACTIVE_PANEL_BLOCK = REGISTER.register(
        "interactive_panel_block", () -> new InteractivePanelBlock(BlockBehaviour.Properties.of()
            .strength(2.0f)
            .noOcclusion())
    );


    private AllBlocks() {};

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
    
}

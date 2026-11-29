package cn.oillusions.cct_ipanel.content.interactive_panel.block;

import cn.oillusions.cct_ipanel.AllBlockEntities;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelPeripheral;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelState;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelStateManager;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class InteractivePanelBlockEntity extends BlockEntity {
    private int indexX;
    private int indexY;
    private InteractivePanelPeripheral peripheral;

    public InteractivePanelBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(AllBlockEntities.INTERACTIVE_PANEL_BLOCK_ENTITY.get(), blockPos, blockState);
        indexX = 0;
        indexY = 0;
    }

    @Override
    public void setRemoved() {
        if (peripheral != null) {
            InteractivePanelStateManager.getInstance().remove(peripheral.state());
        }
        super.setRemoved();
    }

    public int indexX() {
        return indexX;
    }
    public int indexY() {
        return indexY;
    }

    public InteractivePanelPeripheral setupPeripheral() {
        if (peripheral == null) {
            InteractivePanelState state = InteractivePanelStateManager.getInstance().allocState();
            if (state == null) {
                CCTInteractivePanel.LOGGER.error("分配交互面板状态异常");
                throw new NullPointerException("分配交互面板状态异常");
            }
            peripheral = new InteractivePanelPeripheral(state);
        }
        return peripheral;
    }

    public InteractivePanelState interactivePanelState() {
        return setupPeripheral().state();
    }

}

package cn.oillusions.cct_ipanel.content.interactive_panel.block;

import cn.oillusions.cct_ipanel.AllBlockEntities;
import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import cn.oillusions.cct_ipanel.foundation.*;
import cn.oillusions.cct_ipanel.content.interactive_panel.InteractivePanelPeripheral;
import cn.oillusions.cct_ipanel.foundation.network.ServerInteractivePanelStateManager;
import cn.oillusions.cct_ipanel.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class InteractivePanelBlockEntity extends BlockEntity {
    private InteractivePanelStructure structure;
    private UUID stateID;

    private boolean isUnloaded = false;


    public InteractivePanelBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(AllBlockEntities.INTERACTIVE_PANEL_BLOCK_ENTITY.get(), blockPos, blockState);
    }

    @NotNull
    public static List<InteractivePanelBlockEntity> discover(@NotNull InteractivePanelBlockEntity be) {
        List<InteractivePanelBlockEntity> origins = new ArrayList<>();

        Queue<InteractivePanelBlockEntity> queue = new ArrayDeque<>();
        queue.add(be);

        while ((be = queue.poll()) != null) {
            var level = be.level;
            if (level == null) continue;
            if (origins.contains(be)) continue;
            origins.add(be);

            BlockPos blockPos = be.getBlockPos();
            BlockState blockState = be.getBlockState();
            Direction facing = blockState.getValue(InteractivePanelBlock.FACING);

            BlockPos leftBlockPos = blockPos.offset(Utils.leftVec3i(facing));
            BlockPos rightBlockPos = blockPos.offset(Utils.rightVec3i(facing));
            BlockPos upBlockPos = blockPos.offset(Utils.upVec3i(facing));
            BlockPos downBlockPos = blockPos.offset(Utils.downVec3i(facing));
            if (level.getBlockEntity(leftBlockPos) instanceof InteractivePanelBlockEntity nBe) {
                if (!origins.contains(nBe) && nBe.getBlockState() == blockState) {
                    queue.add(nBe);
                }
            }
            if (level.getBlockEntity(rightBlockPos) instanceof InteractivePanelBlockEntity nBe) {
                if (!origins.contains(nBe) && nBe.getBlockState() == blockState) {
                    queue.add(nBe);
                }
            }
            if (level.getBlockEntity(upBlockPos) instanceof InteractivePanelBlockEntity nBe) {
                if (!origins.contains(nBe) && nBe.getBlockState() == blockState) {
                    queue.add(nBe);
                }
            }
            if (level.getBlockEntity(downBlockPos) instanceof InteractivePanelBlockEntity nBe) {
                if (!origins.contains(nBe) && nBe.getBlockState() == blockState) {
                    queue.add(nBe);
                }
            }
        }
        return origins;
    }

    public void resize(boolean isRemove) {
        if (level == null) return;

        Queue<InteractivePanelBlockEntity> members = new ArrayDeque<>(discover(this));

        if (isRemove) { members.remove(this); }
        if (members.isEmpty()) {
            if (stateID == null) return;
            if (CCTInteractivePanel.getStateManager(level) instanceof ServerInteractivePanelStateManager manager) {
                manager.remove(stateID);
            }
            return;
        }

        Direction facing = getBlockState().getValue(InteractivePanelBlock.FACING);

        AreaPos origin = null;
        AreaPos end = null;
        for (var member : members) {
            AreaPos uv = Utils.uv(member.getBlockPos(), facing);
            origin = origin == null ? uv : origin.min(uv);
            end = end == null ? uv : end.max(uv);
        }

        UUID ID = null;
        for (var member : members) {
            if (member.stateID != null) {
                ID = member.stateID;
                break;
            }
        }
        if (ID == null) {
            if (CCTInteractivePanel.getStateManager(level) instanceof ServerInteractivePanelStateManager manager) {
                var state = manager.allocState();
                if (state == null) return;
                ID = state.getID();
            }
        }

        var structure = new InteractivePanelStructure(origin, end, ID);

        if (level instanceof ServerLevel serverLevel) {
            for (var member : members) {
                member.structure = structure;
                member.stateID = structure.stateID();
                serverLevel.sendBlockUpdated(member.getBlockPos(), member.getBlockState(), member.getBlockState(), Block.UPDATE_CLIENTS);
            }
        } else {
            for (var member : members) {
                member.structure = structure;
                member.stateID = structure.stateID();
            }
        }
    }

    @Override
    public void onLoad() {
        super.onLoad();
        resize(false);
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        isUnloaded = true;
    }

    @Override
    public void setRemoved() {
        if (!isUnloaded) {
            resize(true);
        }
        super.setRemoved();
    }

    @Override
    @NotNull
    public CompoundTag getUpdateTag(@NotNull HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        if (stateID != null) {
            tag.putUUID("id", stateID);
        }

        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    protected void loadAdditional(
        @NotNull CompoundTag tag,
        @NotNull HolderLookup.Provider provider
    ) {
        super.loadAdditional(tag, provider);
        if (tag.hasUUID("id")) {
            stateID = tag.getUUID("id");
        }
    }

    @Nullable
    public InteractivePanelStructure getStructure() {
        if (structure == null) {
            resize(false);
        }
        return structure;
    }

    @NotNull
    public AreaPos LogicalUV() {
        BlockPos blockPos = getBlockPos();
        BlockState blockState = getBlockState();
        Direction facing = blockState.getValue(InteractivePanelBlock.FACING);
        AreaPos uv = Utils.uv(blockPos, facing);

        var structure = getStructure();
        if (structure == null) return uv;
        return uv.sub(structure.origin()).abs();
    }

    @Nullable
    public InteractivePanelPeripheral newPeripheral() {
        return new InteractivePanelPeripheral(this);
    }

    @Nullable
    public InteractivePanelState interactivePanelState() {
        getStructure();
        return CCTInteractivePanel.getStateManager().getState(stateID);
    }
}

package cn.oillusions.cct_ipanel.content.interactive_panel;

import cn.oillusions.cct_ipanel.CCTInteractivePanel;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public record InteractivePanelSyncPacketPayload(
    @NotNull Tag tag
) implements CustomPacketPayload {

    public static final StreamCodec<RegistryFriendlyByteBuf, InteractivePanelSyncPacketPayload> CODEC = StreamCodec.composite(
        ByteBufCodecs.TAG, InteractivePanelSyncPacketPayload::tag,
        InteractivePanelSyncPacketPayload::new
    );

    public static final Type<InteractivePanelSyncPacketPayload> TYPE = new Type<>(CCTInteractivePanel.modLoc("interactive_panel_state_sync"));

    @Override
    @NonNull
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

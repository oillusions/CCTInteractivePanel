package cn.oillusions.cct_ipanel.content.interactive_panel;

import com.mojang.serialization.MapCodec;
import net.minecraft.resources.ResourceLocation;

public record ElementType<E extends Element>(
    ResourceLocation key,
    MapCodec<E> codec
) {
}

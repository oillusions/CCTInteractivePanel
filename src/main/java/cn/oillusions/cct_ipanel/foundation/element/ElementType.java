package cn.oillusions.cct_ipanel.foundation.element;

import com.mojang.serialization.MapCodec;
import net.minecraft.resources.ResourceLocation;

public record ElementType<E extends Element>(
    ResourceLocation key,
    MapCodec<E> codec
) {
}

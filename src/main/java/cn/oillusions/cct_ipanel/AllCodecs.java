package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.Element;
import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import com.mojang.serialization.Codec;

public class AllCodecs {
    public static final Codec<Element> ELEMENT_CODEC = Codec.lazyInitialized(() ->
        AllRegistries.ELEMENTS.byNameCodec().dispatch(
            "type", Element::getType, ElementType::codec
        )
    );


}

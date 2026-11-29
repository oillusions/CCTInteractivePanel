package cn.oillusions.cct_ipanel;

import cn.oillusions.cct_ipanel.content.interactive_panel.ElementType;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.LabelElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.RectElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TextureElement;
import cn.oillusions.cct_ipanel.content.interactive_panel.element.TooltipElement;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllElements {
    private static final DeferredRegister<ElementType<?>> REGISTER = DeferredRegister.create(
        AllRegistries.ELEMENTS, CCTInteractivePanel.ID
    );

    public static final DeferredHolder<ElementType<?>, ElementType<LabelElement>> LABEL_ELEMENT = REGISTER.register(
        "label", () -> LabelElement.TYPE
    );

    public static final DeferredHolder<ElementType<?>, ElementType<TooltipElement>> TOOLTIP_ELEMENT = REGISTER.register(
        "tooltip", () -> TooltipElement.TYPE
    );

    public static final DeferredHolder<ElementType<?>, ElementType<RectElement>> RECT_ELEMENT = REGISTER.register(
        "rect", () -> RectElement.TYPE
    );

    public static final DeferredHolder<ElementType<?>, ElementType<TextureElement>> TEXTURE_ELEMENT = REGISTER.register(
        "texture", () -> TextureElement.TYPE
    );

    private AllElements() {}

    public static void register(IEventBus modEventBus) {
        REGISTER.register(modEventBus);
    }
}

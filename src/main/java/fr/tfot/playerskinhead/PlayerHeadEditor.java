package fr.tfot.playerskinhead;

import de.keksuccino.fancymenu.customization.element.editor.AbstractEditorElement;
import de.keksuccino.fancymenu.customization.layout.editor.LayoutEditorScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

public final class PlayerHeadEditor extends AbstractEditorElement<PlayerHeadEditor, PlayerHeadElement> {
    public PlayerHeadEditor(PlayerHeadElement head, LayoutEditorScreen editor) {
        super(head, editor);
    }

    @Override
    public void init() {
        super.init();
        rightClickMenu.addClickableEntry("tfot_skin_overlay_mode", Component.empty(), (menu, entry) -> {
            saveSnapshot();
            element.overlayMode = element.overlayMode.next();
            onSettingsChanged();
        }).setLabelSupplier((menu, entry) -> Component.translatable("playerskinhead.element.overlay_mode")
                .append(": ")
                .append(Component.translatable(element.overlayMode.translationKey())
                        .withStyle(switch (element.overlayMode) {
                            case FORCE_ON -> ChatFormatting.GREEN;
                            case FORCE_OFF -> ChatFormatting.RED;
                            case FOLLOW_MINECRAFT -> ChatFormatting.YELLOW;
                        })));
    }
}

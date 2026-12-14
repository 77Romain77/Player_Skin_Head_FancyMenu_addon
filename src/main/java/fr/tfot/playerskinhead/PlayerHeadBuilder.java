package fr.tfot.playerskinhead;

import de.keksuccino.fancymenu.customization.element.AbstractElement;
import de.keksuccino.fancymenu.customization.element.ElementBuilder;
import de.keksuccino.fancymenu.customization.element.SerializedElement;
import de.keksuccino.fancymenu.customization.layout.editor.LayoutEditorScreen;
import net.minecraft.network.chat.Component;

public final class PlayerHeadBuilder extends ElementBuilder<PlayerHeadElement, PlayerHeadEditor> {
    public PlayerHeadBuilder() {
        super("tfot_player_skin_head");
    }

    @Override
    public PlayerHeadElement buildDefaultInstance() {
        var head = new PlayerHeadElement(this);
        head.baseWidth = 32;
        head.baseHeight = 32;
        return head;
    }

    @Override
    public PlayerHeadElement deserializeElement(SerializedElement data) {
        PlayerHeadElement head = buildDefaultInstance();
        head.overlayMode = SkinOverlayMode.fromSaved(
                data.getValue("tfot_skin_overlay_mode"), data.getValue("tfot_show_skin_overlay"));
        return head;
    }

    @Override
    protected SerializedElement serializeElement(PlayerHeadElement head, SerializedElement data) {
        // Keep a stable serialized mode and migrate legacy boolean layouts when loading.
        data.putProperty("tfot_skin_overlay_mode", head.overlayMode.name());
        return data;
    }

    @Override
    public PlayerHeadEditor wrapIntoEditorElement(PlayerHeadElement head, LayoutEditorScreen editor) {
        return new PlayerHeadEditor(head, editor);
    }

    @Override
    public Component getDisplayName(AbstractElement element) {
        return Component.translatable("playerskinhead.element.name");
    }

    @Override
    public Component[] getDescription(AbstractElement element) {
        return new Component[] { Component.translatable("playerskinhead.element.description") };
    }
}

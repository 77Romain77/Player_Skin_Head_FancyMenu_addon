package fr.tfot.playerskinhead;

import de.keksuccino.fancymenu.customization.element.editor.AbstractEditorElement;
import de.keksuccino.fancymenu.customization.layout.editor.LayoutEditorScreen;

public final class PlayerHeadEditor extends AbstractEditorElement<PlayerHeadEditor, PlayerHeadElement> {
    public PlayerHeadEditor(PlayerHeadElement head, LayoutEditorScreen editor) {
        super(head, editor);
    }

    @Override
    public void init() {
        super.init();
        element.overlay.buildContextMenuEntryAndAddTo(rightClickMenu, this);
    }
}

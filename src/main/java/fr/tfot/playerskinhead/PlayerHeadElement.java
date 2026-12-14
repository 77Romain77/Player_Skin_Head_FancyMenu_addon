package fr.tfot.playerskinhead;

import com.mojang.blaze3d.systems.RenderSystem;
import de.keksuccino.fancymenu.customization.element.AbstractElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class PlayerHeadElement extends AbstractElement {
    public SkinOverlayMode overlayMode = SkinOverlayMode.FOLLOW_MINECRAFT;

    public PlayerHeadElement(PlayerHeadBuilder builder) {
        super(builder);
        this.allowDepthTestManipulation = true;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!shouldRender()) return;
        int w = getAbsoluteWidth(), h = getAbsoluteHeight();
        float alpha = Math.max(0.0f, Math.min(1.0f, opacity));
        if (w <= 0 || h <= 0 || alpha <= 0.0f) return;

        ResourceLocation skin = ClientSkinCache.getSkin();
        int x = getAbsoluteX(), y = getAbsoluteY();

        graphics.flush();
        float[] previous = RenderSystem.getShaderColor();
        float red = previous[0], green = previous[1], blue = previous[2], oldAlpha = previous[3];
        boolean blendWasEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        try {
            RenderSystem.enableBlend();
            graphics.setColor(1.0f, 1.0f, 1.0f, alpha);
            // Standard Minecraft skin atlas: face at (8,8), outer head at (40,8).
            graphics.blit(skin, x, y, w, h, 8.0f, 8.0f, 8, 8, 64, 64);
            // The local Hat preference is refreshed once per client tick.
            if (overlayMode.isVisible(ClientSkinCache.isHatEnabled())) {
                graphics.blit(skin, x, y, w, h, 40.0f, 8.0f, 8, 8, 64, 64);
            }
        } finally {
            graphics.setColor(red, green, blue, oldAlpha);
            if (blendWasEnabled) RenderSystem.enableBlend();
            else RenderSystem.disableBlend();
        }
    }
}

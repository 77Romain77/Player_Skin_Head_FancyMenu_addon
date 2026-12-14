package fr.tfot.playerskinhead;

import com.mojang.blaze3d.systems.RenderSystem;
import de.keksuccino.fancymenu.customization.element.AbstractElement;
import de.keksuccino.fancymenu.util.properties.Property;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.lwjgl.opengl.GL11;

public final class PlayerHeadElement extends AbstractElement {
    public final Property.BooleanProperty overlay = putProperty(Property.booleanProperty(
            "tfot_show_skin_overlay", true, "playerskinhead.element.overlay"));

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

        Minecraft mc = Minecraft.getInstance();
        // Always resolve the actual local player texture, not the launcher username.
        // Before joining a world use a harmless default; do not make a skin request.
        ResourceLocation skin = mc.player != null
                ? mc.player.getSkinTextureLocation()
                : DefaultPlayerSkin.getDefaultSkin();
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
            // Read the local option every render, including while the skin settings screen is open.
            if (overlay.getBoolean() && mc.options.isModelPartEnabled(PlayerModelPart.HAT)) {
                graphics.blit(skin, x, y, w, h, 40.0f, 8.0f, 8, 8, 64, 64);
            }
        } finally {
            graphics.setColor(red, green, blue, oldAlpha);
            if (blendWasEnabled) RenderSystem.enableBlend();
            else RenderSystem.disableBlend();
        }
    }
}

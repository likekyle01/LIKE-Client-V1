package com.likekyle.client.ui;

import com.likekyle.client.LIKEClientMod;
import com.likekyle.client.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.font.TextRenderer;
import java.util.List;

public class CategoryPanel {
    private String category;
    private float x, y;
    private float width = 280.0f;
    private float height = 25.0f;
    private boolean expanded = false;
    private boolean dragging = false;
    private float dragOffsetX = 0, dragOffsetY = 0;
    private static final int BACKGROUND_COLOR = 0xff1a1a2e;
    private static final int HEADER_COLOR = 0xff0f3460;
    private static final int ACCENT_COLOR = 0xff00d4ff;
    private static final int TEXT_COLOR = 0xffffffff;
    private static final int MODULE_HEIGHT = 20;
    private static final int PADDING = 5;

    public CategoryPanel(String category, float x, float y) {
        this.category = category;
        this.x = x;
        this.y = y;
    }

    public void render(DrawContext context, int mouseX, int mouseY, float alpha) {
        // Draw header
        int headerColor = (int) ((HEADER_COLOR & 0x00ffffff) | ((int) (((HEADER_COLOR >> 24) & 0xff) * alpha) << 24));
        context.fill((int) x, (int) y, (int) (x + width), (int) (y + height), headerColor);

        // Draw title
        TextRenderer textRenderer = net.minecraft.client.MinecraftClient.getInstance().textRenderer;
        context.drawTextWithShadow(textRenderer, category, (int) (x + PADDING), (int) (y + 8),
                TEXT_COLOR);

        // Draw expand/collapse arrow
        String arrow = expanded ? "▼" : "▶";
        context.drawTextWithShadow(textRenderer, arrow, (int) (x + width - 15), (int) (y + 8),
                ACCENT_COLOR);

        if (expanded) {
            renderModules(context, mouseX, mouseY, alpha, textRenderer);
        }
    }

    private void renderModules(DrawContext context, int mouseX, int mouseY, float alpha, TextRenderer textRenderer) {
        List<Module> modules = LIKEClientMod.getInstance().getModuleManager()
                .getModulesByCategory(category);

        float offsetY = height;
        for (Module module : modules) {
            float moduleY = y + offsetY;
            int moduleColor = module.isEnabled() ? ACCENT_COLOR : 0xff444444;
            int panelColor = (int) ((BACKGROUND_COLOR & 0x00ffffff) | ((int) (((BACKGROUND_COLOR >> 24) & 0xff) * alpha) << 24));

            context.fill((int) x, (int) moduleY, (int) (x + width), (int) (moduleY + MODULE_HEIGHT),
                    panelColor);
            context.drawTextWithShadow(textRenderer, module.getName(), (int) (x + PADDING),
                    (int) (moduleY + 6), moduleColor);

            offsetY += MODULE_HEIGHT;
        }
    }

    public void mouseClicked(int button, int x, int y) {
        if (x >= this.x && x <= this.x + width && y >= this.y && y <= this.y + height) {
            if (button == 0) { // Left click
                expanded = !expanded;
                dragging = true;
                dragOffsetX = x - this.x;
                dragOffsetY = y - this.y;
            }
        }
    }

    public void mouseDragged(int x, int y, int button, double dragX, double dragY) {
        if (dragging && button == 0) {
            this.x = x - dragOffsetX;
            this.y = y - dragOffsetY;
        }
    }

    public void mouseReleased(int button, int x, int y) {
        if (button == 0) {
            dragging = false;
        }
    }
}

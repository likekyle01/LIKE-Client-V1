package com.likekyle.client.ui;

import net.minecraft.client.gui.DrawContext;
import java.util.*;

public class ClickGUI {
    private final List<CategoryPanel> panels = new ArrayList<>();
    private boolean visible = false;
    private float alpha = 0.0f;
    private static final float ANIMATION_SPEED = 0.1f;

    public ClickGUI() {
        initializePanels();
    }

    private void initializePanels() {
        panels.add(new CategoryPanel("Combat", 10, 10));
        panels.add(new CategoryPanel("Movement", 310, 10));
        panels.add(new CategoryPanel("Render", 610, 10));
        panels.add(new CategoryPanel("Utility", 910, 10));
        panels.add(new CategoryPanel("Player", 10, 350));
        panels.add(new CategoryPanel("Misc", 310, 350));
    }

    public void render(DrawContext context, int mouseX, int mouseY, float tickDelta) {
        if (!visible) return;

        // Smooth animation
        alpha = Math.min(alpha + ANIMATION_SPEED, 1.0f);

        // Draw background
        context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                (int) (0x1a1a2e * alpha));

        // Render panels
        for (CategoryPanel panel : panels) {
            panel.render(context, mouseX, mouseY, alpha);
        }
    }

    public void mouseClicked(int button, int x, int y) {
        if (!visible) return;
        for (CategoryPanel panel : panels) {
            panel.mouseClicked(button, x, y);
        }
    }

    public void mouseDragged(int x, int y, int button, double dragX, double dragY) {
        if (!visible) return;
        for (CategoryPanel panel : panels) {
            panel.mouseDragged(x, y, button, dragX, dragY);
        }
    }

    public void toggleVisibility() {
        visible = !visible;
        if (!visible) {
            alpha = 0.0f;
        }
    }

    public boolean isVisible() {
        return visible;
    }
}

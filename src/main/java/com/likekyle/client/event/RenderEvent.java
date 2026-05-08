package com.likekyle.client.event;

import net.minecraft.client.render.GameRenderer;

public class RenderEvent extends Event {
    private final GameRenderer gameRenderer;
    private final float tickDelta;

    public RenderEvent(GameRenderer gameRenderer, float tickDelta) {
        this.gameRenderer = gameRenderer;
        this.tickDelta = tickDelta;
    }

    public GameRenderer getGameRenderer() {
        return gameRenderer;
    }

    public float getTickDelta() {
        return tickDelta;
    }
}

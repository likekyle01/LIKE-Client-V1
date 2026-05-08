package com.likekyle.client.module.render;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Tracers extends Module {
    private Setting<Integer> lineWidth = new Setting<>("Line Width", 2, 1, 5, "Tracer line width");
    private Setting<Boolean> rainbow = new Setting<>("Rainbow", false, "Rainbow colors");

    public Tracers() {
        super("Tracers", "Render", "Draws lines to nearby players");
        addSetting(lineWidth);
        addSetting(rainbow);
    }
}

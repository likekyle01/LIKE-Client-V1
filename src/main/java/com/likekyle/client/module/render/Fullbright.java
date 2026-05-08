package com.likekyle.client.module.render;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Fullbright extends Module {
    private Setting<Double> brightness = new Setting<>("Brightness", 1.0, 0.5, 2.0, "Brightness level");

    public Fullbright() {
        super("Fullbright", "Render", "Increases world brightness");
        addSetting(brightness);
    }
}

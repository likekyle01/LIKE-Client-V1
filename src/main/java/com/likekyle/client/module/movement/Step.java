package com.likekyle.client.module.movement;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Step extends Module {
    private Setting<Double> height = new Setting<>("Height", 1.0, 0.5, 2.5, "Step height");

    public Step() {
        super("Step", "Movement", "Step up blocks automatically");
        addSetting(height);
    }
}

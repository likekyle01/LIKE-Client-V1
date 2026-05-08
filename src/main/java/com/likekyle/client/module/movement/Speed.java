package com.likekyle.client.module.movement;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Speed extends Module {
    private Setting<Double> speedMultiplier = new Setting<>("Multiplier", 1.5, 1.0, 3.0, "Speed multiplier");

    public Speed() {
        super("Speed", "Movement", "Increases movement speed");
        addSetting(speedMultiplier);
    }
}

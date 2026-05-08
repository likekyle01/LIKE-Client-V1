package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class AimAssist extends Module {
    private Setting<Double> smoothness = new Setting<>("Smoothness", 0.5, 0.0, 1.0, "Aim smoothness");
    private Setting<Double> range = new Setting<>("Range", 5.0, 1.0, 10.0, "Detection range");

    public AimAssist() {
        super("Aim Assist", "Combat", "Assists aiming at targets");
        addSetting(smoothness);
        addSetting(range);
    }
}

package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Velocity extends Module {
    private Setting<Double> horizontal = new Setting<>("Horizontal", 0.0, 0.0, 1.0, "Horizontal velocity reduction");
    private Setting<Double> vertical = new Setting<>("Vertical", 0.0, 0.0, 1.0, "Vertical velocity reduction");

    public Velocity() {
        super("Velocity", "Combat", "Reduces knockback velocity");
        addSetting(horizontal);
        addSetting(vertical);
    }
}

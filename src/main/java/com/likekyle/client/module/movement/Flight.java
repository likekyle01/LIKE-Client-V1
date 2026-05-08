package com.likekyle.client.module.movement;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Flight extends Module {
    private Setting<Double> speed = new Setting<>("Speed", 1.0, 0.1, 5.0, "Flight speed");
    private Setting<Boolean> hover = new Setting<>("Hover", false, "Stay in place");

    public Flight() {
        super("Flight", "Movement", "Allows flying");
        addSetting(speed);
        addSetting(hover);
    }
}

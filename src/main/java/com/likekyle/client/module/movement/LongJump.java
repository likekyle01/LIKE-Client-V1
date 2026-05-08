package com.likekyle.client.module.movement;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class LongJump extends Module {
    private Setting<Double> distance = new Setting<>("Distance", 5.0, 1.0, 20.0, "Jump distance");

    public LongJump() {
        super("LongJump", "Movement", "Increases jump distance");
        addSetting(distance);
    }
}

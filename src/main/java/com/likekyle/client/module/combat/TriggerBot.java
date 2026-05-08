package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class TriggerBot extends Module {
    private Setting<Integer> delay = new Setting<>("Delay", 0, 0, 20, "Delay between clicks (ticks)");
    private Setting<Double> range = new Setting<>("Range", 5.0, 1.0, 10.0, "Detection range");

    public TriggerBot() {
        super("TriggerBot", "Combat", "Automatically clicks when aiming at targets");
        addSetting(delay);
        addSetting(range);
    }
}

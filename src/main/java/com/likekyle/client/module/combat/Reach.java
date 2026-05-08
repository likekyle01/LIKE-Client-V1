package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Reach extends Module {
    private Setting<Double> reachDistance = new Setting<>("Reach", 4.5, 3.0, 6.0, "Attack reach distance");

    public Reach() {
        super("Reach", "Combat", "Increases attack reach safely");
        addSetting(reachDistance);
    }
}

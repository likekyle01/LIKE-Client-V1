package com.likekyle.client.module.player;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Scaffold extends Module {
    private Setting<Boolean> downwards = new Setting<>("Downwards", false, "Build downwards");
    private Setting<Double> range = new Setting<>("Range", 5.0, 1.0, 10.0, "Building range");

    public Scaffold() {
        super("Scaffold", "Player", "Automatically builds blocks");
        addSetting(downwards);
        addSetting(range);
    }
}

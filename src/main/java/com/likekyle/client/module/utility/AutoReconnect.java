package com.likekyle.client.module.utility;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class AutoReconnect extends Module {
    private Setting<Integer> delay = new Setting<>("Delay", 5, 1, 30, "Reconnect delay (seconds)");

    public AutoReconnect() {
        super("AutoReconnect", "Utility", "Automatically reconnects to server");
        addSetting(delay);
    }
}

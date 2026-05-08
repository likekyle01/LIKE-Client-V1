package com.likekyle.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import com.likekyle.client.manager.ModuleManager;
import com.likekyle.client.manager.EventManager;
import com.likekyle.client.manager.ConfigManager;
import com.likekyle.client.ui.ClickGUI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LIKEClientMod implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("LIKE Client");
	public static final String MOD_VERSION = "1.0.0";
	public static final String MOD_ID = "likeclient";

	private static LIKEClientMod INSTANCE;
	private ModuleManager moduleManager;
	private EventManager eventManager;
	private ConfigManager configManager;
	private ClickGUI clickGUI;

	@Override
	public void onInitializeClient() {
		INSTANCE = this;
		LOGGER.info("[LIKE Client] Initializing v{}", MOD_VERSION);

		// Initialize core systems
		this.eventManager = new EventManager();
		this.configManager = new ConfigManager();
		this.moduleManager = new ModuleManager(eventManager);
		this.clickGUI = new ClickGUI();

		// Load configuration
		configManager.loadConfig();

		// Register tick event
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player != null) {
				eventManager.dispatch(new com.likekyle.client.event.TickEvent());
			}
		});

		LOGGER.info("[LIKE Client] Loaded {} modules", moduleManager.getModules().size());
	}

	public static LIKEClientMod getInstance() {
		return INSTANCE;
	}

	public ModuleManager getModuleManager() {
		return moduleManager;
	}

	public EventManager getEventManager() {
		return eventManager;
	}

	public ConfigManager getConfigManager() {
		return configManager;
	}

	public ClickGUI getClickGUI() {
		return clickGUI;
	}
}

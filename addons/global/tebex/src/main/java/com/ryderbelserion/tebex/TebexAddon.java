package com.ryderbelserion.tebex;

import com.ryderbelserion.tebex.config.ConfigManager;
import com.ryderbelserion.tinker.addons.api.Extension;

public class TebexAddon extends Extension {

    private ConfigManager configManager;

    @Override
    public void onEnable() {
        this.configManager = new ConfigManager(getDataDirectory());
        this.configManager.init();
    }

    @Override
    public void onDisable() {

    }

    @Override
    public void onReload() {
        this.configManager.reload();
    }
}
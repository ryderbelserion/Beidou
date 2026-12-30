package com.ryderbelserion.discord.bot.storage;

import com.ryderbelserion.discord.bot.Beidou;
import com.ryderbelserion.discord.bot.configs.ConfigManager;
import com.ryderbelserion.discord.bot.configs.types.StorageConfig;
import com.ryderbelserion.discord.bot.storage.impl.file.SqliteFactory;
import com.ryderbelserion.discord.bot.storage.impl.hikari.PostgresFactory;
import com.ryderbelserion.discord.bot.storage.holder.StorageHolder;
import com.ryderbelserion.scribe.objects.ScribeLogger;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;

@NullMarked
public class StorageManager {

    private final ConfigManager configManager;
    private final ScribeLogger logger;
    private final Path path;

    public StorageManager(final Beidou instance) {
        this.configManager = instance.getConfigManager();
        this.logger = instance.getLogger();
        this.path = instance.getDirectory();
    }

    public StorageHolder init() throws Exception {
        final StorageConfig config = this.configManager.getConfig().getStorageConfig();

        final StorageCredentials credentials = config.getCredentials();

        final String type = config.getType();

        // table #1 which contains guild ids
        // table #2 with the guild id which contains user data

        return switch (type.toLowerCase()) {
            case "postgres" -> new StorageHolder(new PostgresFactory(credentials, this.logger)).initialize();
            case "sqlite" -> new StorageHolder(new SqliteFactory(this.path.resolve("beidou.db"), this.logger)).initialize();
            default -> throw new IllegalStateException("Unknown Database Type: %s".formatted(type));
        };
    }
}
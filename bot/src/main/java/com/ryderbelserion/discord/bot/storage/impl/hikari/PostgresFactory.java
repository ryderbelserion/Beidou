package com.ryderbelserion.discord.bot.storage.impl.hikari;

import com.ryderbelserion.discord.bot.storage.StorageCredentials;
import com.ryderbelserion.scribe.objects.ScribeLogger;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class PostgresFactory extends HikariFactory {

    public PostgresFactory(final StorageCredentials credentials, final ScribeLogger logger) {
        super(credentials, "PostgresSQL", logger);
    }

    @Override
    public String getDriverIdentifier() {
        return "org.postgresql.Driver";
    }

    @Override
    public String getJDBCIdentifier() {
        return "postgresql";
    }

    @Override
    public int getDefaultPort() {
        return 5432;
    }

    @Override
    public String url() {
        return "";
    }
}
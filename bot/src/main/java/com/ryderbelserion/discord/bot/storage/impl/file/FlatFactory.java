package com.ryderbelserion.discord.bot.storage.impl.file;

import com.ryderbelserion.discord.bot.storage.impl.ConnectionFactory;
import com.ryderbelserion.scribe.objects.ScribeLogger;
import com.zaxxer.hikari.HikariDataSource;
import org.jetbrains.annotations.Nullable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public abstract class FlatFactory extends ConnectionFactory {

    protected final ScribeLogger logger;
    protected final String impl;

    public FlatFactory(final String impl, final ScribeLogger logger) {
        this.logger = logger;
        this.impl = impl;
    }

    public abstract String url();

    protected HikariDataSource source;

    @Override
    public @Nullable Connection getConnection() throws SQLException {
        if (this.source == null) {
            throw new IllegalStateException("Failed to get connection from pool. (Source returned null)");
        }

        if (this.source.isClosed()) {
            throw new IllegalStateException("Failed to get connection from pool. (Source returned closed)");
        }

        final Connection connection = this.source.getConnection();

        if (connection == null) {
            throw new IllegalStateException("Failed to get connection from pool. (getConnection returned null)");
        }

        return connection;
    }

    @Override
    public void init() {
        CompletableFuture.runAsync(() -> {
            try (final Connection connection = getConnection()) {
                if (connection == null) return;

                try (final Statement statement = connection.createStatement()) {
                    statement.addBatch(this.create_guilds_table);

                    try (final PreparedStatement index = connection.prepareStatement("insert into guilds(guild_id) values (?) on conflict (guild_id) do nothing")) {
                        for (final String line : List.of(
                                "1142362341095251998", // CoreCraft
                                "1064050561747529868", // MostWanted
                                "1190524968048529558", // Yuri Academy
                                "182615261403283459", // Badbones Live Chat
                                "931330926653358090" // Ryder's Tavern
                        )) {
                            index.setString(1, line);

                            index.addBatch();
                        }

                        index.executeBatch();
                    }

                    statement.executeBatch();
                } catch (final SQLException exception) {
                    this.logger.error("Failed to initialize database! (Reason: {0})", exception.getMessage());

                    System.exit(1);
                }
            } catch (final SQLException exception) {
                this.logger.error("Failed to fetch connection from pool! (Reason: {0})", exception.getMessage());

                System.exit(1);
            }
        });
    }

    @Override
    public void stop() {
        if (this.source != null) {
            this.source.close();
        }
    }

    @Override
    public boolean isRunning() {
        return this.source != null && this.source.isRunning();
    }

    @Override
    public String getImpl() {
        return this.impl;
    }
}
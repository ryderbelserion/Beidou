package com.ryderbelserion.discord.bot.guilds.features.traffic;

import com.ryderbelserion.discord.bot.Beidou;
import com.ryderbelserion.discord.bot.guilds.GuildManager;
import com.ryderbelserion.discord.bot.guilds.features.traffic.config.TrafficConfig;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.guild.member.GuildMemberJoinEvent;
import net.dv8tion.jda.api.events.guild.member.GuildMemberRemoveEvent;
import net.dv8tion.jda.api.events.guild.member.GuildMemberUpdateEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class TrafficListener extends ListenerAdapter {

    private final GuildManager guildManager;

    public TrafficListener(final Beidou beidou) {
        this.guildManager = beidou.getGuildManager();
    }

    @Override
    public void onGuildMemberJoin(GuildMemberJoinEvent event) {
        final Guild guild = event.getGuild();

        final String id = guild.getId();

        this.guildManager.getGuild(id).ifPresent(action -> {
            final TrafficConfig config = action.getConfig().getTrafficConfig();

            config.send(id, "entry", event.getMember(), guild);
        });
    }

    @Override
    public void onGuildMemberRemove(GuildMemberRemoveEvent event) {
        final Guild guild = event.getGuild();

        final String id = guild.getId();

        this.guildManager.getGuild(id).ifPresent(action -> {
            final TrafficConfig config = action.getConfig().getTrafficConfig();

            final Member member = event.getMember();

            if (member == null) {
                return;
            }

            config.send(id, "exit", member, guild);
        });
    }

    @Override
    public void onGuildMemberUpdate(GuildMemberUpdateEvent event) {
        final Member member = event.getMember();

        if (!member.isPending()) {
            final Guild guild = event.getGuild();
            final String id = guild.getId();

            this.guildManager.getGuild(id).ifPresent(action -> {
                final TrafficConfig config = action.getConfig().getTrafficConfig();

                config.send(id, "entry", member, guild);
            });
        }
    }
}
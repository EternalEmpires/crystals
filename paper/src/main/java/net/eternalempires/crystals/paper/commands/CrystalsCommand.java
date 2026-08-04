/*
 * ETERNAL EMPIRES SOURCE-AVAILABLE LICENSE v1.0
 *
 * Copyright (c) 2026 Jonas Schnell, holder of the "Eternal Empires" trademark.
 * All rights reserved.
 *
 * "Software" means the code, assets, and documentation in this repository.
 * "Contribution" means anything You submit to this or a related Eternal
 * Empires repository. "Official Project" means the Eternal Empires
 * Minecraft server and anything it or its trademark holder officially
 * operates or authorizes in writing.
 *
 * You may view, use, copy, and modify the Software only for private,
 * non-commercial purposes on closed test/development systems not accessible
 * to the public. Any other use, including public servers, commercial use,
 * paid or ad-monetized services, or running a Minecraft server other than
 * the Official Project, is not permitted. Commercial use is reserved
 * exclusively for the Official Project.
 *
 * By submitting a Contribution, You grant the trademark holder an exclusive,
 * worldwide, perpetual, irrevocable, transferable, and sub-licensable right
 * to use, modify, distribute, and commercially exploit the Contribution, to
 * the fullest extent permitted by law, and confirm You hold the rights to
 * grant this. The Contribution becomes part of the Software and is governed
 * by these same terms; no part of the Software may be used, extracted, or
 * licensed on different terms merely because it originates from a
 * Contribution rather than from the trademark holder.
 *
 * "Eternal Empires" and its branding remain the trademark holder's property;
 * this license grants no right to use them beyond describing the Software's
 * origin.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND. TO THE
 * MAXIMUM EXTENT PERMITTED BY LAW, THE TRADEMARK HOLDER AND CONTRIBUTORS
 * ARE NOT LIABLE FOR DAMAGES ARISING FROM THE SOFTWARE, EXCEPT WHERE CAUSED
 * BY INTENT, GROSS NEGLIGENCE, OR RESULTING IN PERSONAL INJURY.
 *
 * This license terminates automatically upon breach; You must then stop
 * using the Software and destroy all copies. Governed by German law,
 * excluding conflict-of-law rules.
 */

package net.eternalempires.crystals.paper.commands;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.eternalempires.crystals.api.player.CrystalsPlayer;
import net.eternalempires.crystals.api.player.CrystalsPlayerProvider;
import net.eternalempires.multilanguage.api.paper.PaperTranslation;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import lombok.RequiredArgsConstructor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotation.specifier.Range;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;
import org.jetbrains.annotations.NotNull;

@Singleton
@RequiredArgsConstructor(onConstructor_ = @Inject)
public class CrystalsCommand {

    private final CrystalsPlayerProvider crystalsPlayerProvider;

    @Permission("crystals.command.crystals.set")
    @Command("crystals set <player> <amount>")
    public void crystalsSet(
            CommandSourceStack stack,
            @Argument("player") @NotNull Player target,
            @Argument("amount") @Range(min = "0") long amount
    ) {
        final CommandSender sender = stack.getSender();

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command only by player!");

            return;
        }

        final CrystalsPlayer crystalsPlayer = crystalsPlayerProvider.getPlayerByUUID(target.getUniqueId());

        crystalsPlayer.setCrystals(amount);

        player.sendMessage(
                PaperTranslation.of(player, "eternalempires.message.crystals.player.set")
                        .replace("{player}", target.getName())
                        .replace("{amount}", String.valueOf(amount)));
    }

    @Permission("crystals.command.crystals.take")
    @Command("crystals take <player> <amount>")
    public void crystalsTake(
            CommandSourceStack stack,
            @Argument("player") @NotNull Player target,
            @Argument("amount") @Range(min = "1") long amount
    ) {
        final CommandSender sender = stack.getSender();

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command only by player!");

            return;
        }

        final CrystalsPlayer crystalsPlayer = crystalsPlayerProvider.getPlayerByUUID(target.getUniqueId());

        if (crystalsPlayer.getCrystals() < amount) {
            player.sendMessage(
                    PaperTranslation.of(player, "eternalempires.message.crystals.player.not-enough")
                            .replace("{amount}", String.valueOf(amount))
                            .replace("{player}", target.getName()));

            return;
        }

        crystalsPlayer.setCrystals(crystalsPlayer.getCrystals() - amount);

        player.sendMessage(
                PaperTranslation.of(player, "eternalempires.message.crystals.player.take")
                        .replace("{player}", target.getName())
                        .replace("{amount}", String.valueOf(amount)));
    }

    @Permission("crystals.command.crystals.add")
    @Command("crystals add <player> <amount>")
    public void crystalsAdd(
            CommandSourceStack stack,
            @Argument("player") @NotNull Player target,
            @Argument("amount") @Range(min = "1") long amount
    ) {
        final CommandSender sender = stack.getSender();

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command only by player!");

            return;
        }

        final CrystalsPlayer crystalsPlayer = crystalsPlayerProvider.getPlayerByUUID(target.getUniqueId());

        crystalsPlayer.addCrystals(amount);

        player.sendMessage(PaperTranslation.of(player, "eternalempires.message.crystals.player.add")
                .replace("{amount}", String.valueOf(amount))
                .replace("{player}", target.getName()));
    }

    @Permission("crystals.command.crystals.lookup")
    @Command("crystals lookup <player>")
    public void crystalsLookup(
            CommandSourceStack stack,
            @Argument("player") @NotNull Player target
    ) {
        final CommandSender sender = stack.getSender();

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command only by player!");

            return;
        }

        final CrystalsPlayer crystalsPlayer = crystalsPlayerProvider.getPlayerByUUID(target.getUniqueId());

        player.sendMessage(PaperTranslation.of(player, "eternalempires.message.crystals.player.lookup")
                .replace("{player}", target.getName())
                .replace("{amount}", String.valueOf(crystalsPlayer.getCrystals()))
                .asComponent());
    }
}
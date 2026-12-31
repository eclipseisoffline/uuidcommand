package xyz.eclipseisoffline.uuidcommand;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;

public interface ClientCommandUtil {

    static void sendFeedback(SuggestionContext context, Component message) {
        getPlayer(context).sendSystemMessage(message);
    }

    static LocalPlayer getPlayer(SuggestionContext context) {
        return (LocalPlayer) context.entity();
    }

    static ClientLevel getLevel(SuggestionContext context) {
        return (ClientLevel) context.level();
    }

    static ClientPacketListener getConnection(SuggestionContext context) {
        return getPlayer(context).connection;
    }
}

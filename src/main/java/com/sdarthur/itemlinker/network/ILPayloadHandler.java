package com.sdarthur.itemlinker.network;

import com.sdarthur.itemlinker.network.messages.MessageLinkItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ILPayloadHandler {
    public void handleLinkItem(final MessageLinkItem data, final IPayloadContext context) {
        ItemStack stack = data.stack();
        Player player = context.player();

        if(!stack.isEmpty()) {
            Component message = Component.literal("<")
                    .append(player.getName())
                    .append(Component.literal("> "))
                    .append(stack.getDisplayName());

            player.getServer().getPlayerList().broadcastSystemMessage(message, false);
        }
    }
}

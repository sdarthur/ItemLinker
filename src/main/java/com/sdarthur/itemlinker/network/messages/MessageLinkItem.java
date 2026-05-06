package com.sdarthur.itemlinker.network.messages;

import com.sdarthur.itemlinker.ItemLinker;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record MessageLinkItem(ItemStack stack) implements CustomPacketPayload {

    public static final Type<MessageLinkItem> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ItemLinker.MODID, "link_item"));

    public static final StreamCodec<RegistryFriendlyByteBuf, MessageLinkItem> CODEC = StreamCodec.composite(
            ItemStack.OPTIONAL_STREAM_CODEC,
            MessageLinkItem::stack,
            MessageLinkItem::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

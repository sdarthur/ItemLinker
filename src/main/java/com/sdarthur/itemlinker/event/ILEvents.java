package com.sdarthur.itemlinker.event;

import com.sdarthur.itemlinker.ItemLinker;
import com.sdarthur.itemlinker.network.ILPayloadHandler;
import com.sdarthur.itemlinker.network.messages.MessageLinkItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = ItemLinker.MODID)
public class ILEvents {

    @SubscribeEvent
    public static void registerNetwork(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                MessageLinkItem.TYPE,
                MessageLinkItem.CODEC,
                new ILPayloadHandler()::handleLinkItem
        );
    }
}

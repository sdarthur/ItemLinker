package com.sdarthur.itemlinker.event;

import com.sdarthur.itemlinker.ItemLinker;
import com.sdarthur.itemlinker.network.messages.MessageLinkItem;
import com.sdarthur.itemlinker.utils.KeyHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = ItemLinker.MODID, value = Dist.CLIENT)
public class ILClientEvents {

    @SubscribeEvent
    private static void linkItem(ScreenEvent.KeyPressed.Pre event) {
        if (KeyHelper.isItemLinkKeyPressed(event.getKeyCode(), event.getScanCode())) {
            if (Minecraft.getInstance().screen instanceof AbstractContainerScreen<?> screen) {
                if (screen.getSlotUnderMouse() != null && screen.getSlotUnderMouse().hasItem()) {
                    ItemStack stack = screen.getSlotUnderMouse().getItem();

                    PacketDistributor.sendToServer(new MessageLinkItem(stack));
                }
            }
        }
    }
}

package com.sdarthur.itemlinker.utils;

import com.mojang.blaze3d.platform.InputConstants;
import com.sdarthur.itemlinker.keymapping.ILKeyMappings;
import net.minecraft.client.KeyMapping;

public class KeyHelper {
    public static boolean isItemLinkKeyPressed(int keyCode, int scanCode) {
        KeyMapping mapping = ILKeyMappings.ITEM_LINKING.get();
        return mapping.isActiveAndMatches(InputConstants.getKey(keyCode, scanCode));
    }
}

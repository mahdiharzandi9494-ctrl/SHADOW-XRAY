package com.shadowxray;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(
    modid = ExampleMod.MODID,
    bus = EventBusSubscriber.Bus.MOD,
    value = Dist.CLIENT
)
public class ExampleModClient {

    public static final KeyMapping XRAY_KEY = new KeyMapping(
        "key.shadowxray.toggle",
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_X,
        "key.categories.misc"
    );

    public static boolean enabled = false;

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(XRAY_KEY);
    }
}

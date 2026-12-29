package com.shadowxray;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(
    modid = ExampleMod.MODID,
    bus = EventBusSubscriber.Bus.GAME,
    value = Dist.CLIENT
)
public class XrayTickHandler {

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (ExampleModClient.XRAY_KEY.consumeClick()) {
            ExampleModClient.enabled = !ExampleModClient.enabled;
        }
    }
}

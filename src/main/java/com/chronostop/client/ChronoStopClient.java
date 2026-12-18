package com.chronostop.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;

import java.util.Arrays;

public class ChronoStopClient implements ClientModInitializer {
    private static final SoundSource[] ALL_EXCEPT_MUSIC = Arrays.stream(SoundSource.values())
            .filter(source -> source != SoundSource.MUSIC)
            .toArray(SoundSource[]::new);

    private boolean musicPausedByChronoStop = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
    }

    private void onClientTick(Minecraft client) {
        if (client.level == null) {
            if (musicPausedByChronoStop) {
                musicPausedByChronoStop = false;
                if (!client.isPaused()) {
                    client.getSoundManager().resume();
                }
            }
            return;
        }

        boolean frozen = client.level.tickRateManager().isFrozen();

        if (frozen && !musicPausedByChronoStop) {
            musicPausedByChronoStop = true;
            client.getSoundManager().pauseAllExcept(ALL_EXCEPT_MUSIC);
        } else if (!frozen && musicPausedByChronoStop) {
            musicPausedByChronoStop = false;
            if (!client.isPaused()) {
                client.getSoundManager().resume();
            }
        }
    }
}

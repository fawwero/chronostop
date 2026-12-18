package com.chronostop.item;

import com.chronostop.ChronoStopMod;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerTickRateManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TimeStopClockItem extends Item {
    private static final int COOLDOWN_TICKS = 20;

    public TimeStopClockItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            MinecraftServer server = serverLevel.getServer();
            ServerTickRateManager tickManager = server.tickRateManager();
            boolean freeze = !tickManager.isFrozen();

            tickManager.setFrozen(freeze);
            player.getCooldowns().addCooldown(stack, COOLDOWN_TICKS);

            if (freeze) {
                serverLevel.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        ChronoStopMod.TIME_FREEZE_SOUND,
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                spawnTimeRing(serverLevel, player, true);
                player.sendOverlayMessage(Component.translatable("message.chronostop.frozen"));
            } else {
                serverLevel.playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        ChronoStopMod.TIME_RESUME_SOUND,
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                spawnTimeRing(serverLevel, player, false);
                player.sendOverlayMessage(Component.translatable("message.chronostop.resumed"));
            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.SUCCESS;
    }

    private static void spawnTimeRing(ServerLevel level, Player player, boolean freezing) {
        double cx = player.getX();
        double cy = player.getY() + 1.0;
        double cz = player.getZ();
        int count = 28;
        double radius = 1.65;
        var particle = freezing ? ParticleTypes.REVERSE_PORTAL : ParticleTypes.END_ROD;

        for (int i = 0; i < count; i++) {
            double angle = (2.0 * Math.PI * i) / count;
            double px = cx + Math.cos(angle) * radius;
            double pz = cz + Math.sin(angle) * radius;
            level.sendParticles(particle, px, cy, pz, 1, 0.0, 0.08, 0.0, 0.02);
        }
    }
}

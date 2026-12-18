package com.chronostop;

import com.chronostop.item.TimeStopClockItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChronoStopMod implements ModInitializer {
    public static final String MOD_ID = "chronostop";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Identifier TIME_FREEZE_ID = id("time_freeze");
    public static final Identifier TIME_RESUME_ID = id("time_resume");

    public static final SoundEvent TIME_FREEZE_SOUND = Registry.register(
            BuiltInRegistries.SOUND_EVENT,
            TIME_FREEZE_ID,
            SoundEvent.createVariableRangeEvent(TIME_FREEZE_ID)
    );

    public static final SoundEvent TIME_RESUME_SOUND = Registry.register(
            BuiltInRegistries.SOUND_EVENT,
            TIME_RESUME_ID,
            SoundEvent.createVariableRangeEvent(TIME_RESUME_ID)
    );

    public static final ResourceKey<Item> TIME_STOP_CLOCK_KEY = ResourceKey.create(
            Registries.ITEM,
            id("time_stop_clock")
    );

    public static final ResourceKey<CreativeModeTab> TOOLS_AND_UTILITIES_TAB = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            Identifier.withDefaultNamespace("tools_and_utilities")
    );

    public static final Item TIME_STOP_CLOCK = Registry.register(
            BuiltInRegistries.ITEM,
            TIME_STOP_CLOCK_KEY,
            new TimeStopClockItem(
                    new Item.Properties()
                            .setId(TIME_STOP_CLOCK_KEY)
                            .stacksTo(1)
                            .rarity(Rarity.EPIC)
            )
    );

    @Override
    public void onInitialize() {
        CreativeModeTabEvents.modifyOutputEvent(TOOLS_AND_UTILITIES_TAB)
                .register(output -> output.accept(TIME_STOP_CLOCK));

        LOGGER.info("ChronoStop 1.1.0 initialized! Registered item: {}", TIME_STOP_CLOCK_KEY.identifier());
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}

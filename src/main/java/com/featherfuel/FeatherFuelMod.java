package com.featherfuel;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FeatherFuelMod implements ModInitializer {

    public static final String MOD_ID = "featherfuel";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Bamboo burns for 300 ticks (15 secondes) = 0.25 items smeltés
    // On donne aux plumes la même valeur que le bamboo : 300 ticks
    public static final int FEATHER_BURN_TIME = 300;

    @Override
    public void onInitialize() {
        LOGGER.info("[FeatherFuel] Initialisation du mod - Les plumes peuvent maintenant servir de carburant !");

        // Enregistrement du carburant via l'API Fabric
        // FuelRegistryEvents.BUILD est l'événement correct pour 26.1 (Mojang mappings)
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(Items.FEATHER, FEATHER_BURN_TIME);
        });

        LOGGER.info("[FeatherFuel] Plume enregistrée comme carburant ({} ticks)", FEATHER_BURN_TIME);
    }
}

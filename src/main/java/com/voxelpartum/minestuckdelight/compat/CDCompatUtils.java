package com.voxelpartum.minestuckdelight.compat;

import net.neoforged.fml.ModList;

import java.util.HashMap;
import java.util.Map;

public class CDCompatUtils {

    private static final Map<String, Boolean> MODS_LOADED = new HashMap<>();

    public static boolean isLoaded(String modid) {
        if (!MODS_LOADED.containsKey(modid)) {
            MODS_LOADED.put(modid, ModList.get().isLoaded(modid));
        }

        return MODS_LOADED.get(modid);
    }

}

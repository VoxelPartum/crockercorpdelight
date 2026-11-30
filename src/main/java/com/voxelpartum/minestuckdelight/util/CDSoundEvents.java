package com.voxelpartum.minestuckdelight.util;

import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CDSoundEvents {

    public static final DeferredRegister<SoundEvent> REGISTER = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, CrockercorpDelight.MOD_ID);

    public static final Supplier<SoundEvent> CHESS_CRUNCH = register("inventory.chess_crunch");

    public static DeferredHolder<SoundEvent, SoundEvent> register(String name){
        return REGISTER.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(CrockercorpDelight.MOD_ID, name)));
    }

}

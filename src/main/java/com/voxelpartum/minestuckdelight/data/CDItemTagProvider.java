package com.voxelpartum.minestuckdelight.data;

import com.mraof.minestuck.item.MSItems;
import com.mraof.minestuck.util.MSTags;
import com.voxelpartum.minestuckdelight.CrockercorpDelight;
import com.voxelpartum.minestuckdelight.item.CDItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class CDItemTagProvider extends ItemTagsProvider {

    public CDItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper fileHelper) {
        super(output, lookupProvider, blockTags, CrockercorpDelight.MOD_ID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(MSTags.Items.UNREADABLE)
                .add(CDItems.CONTINUE.get())
        ;

        tag(CommonTags.Items.CROPS_ONION).add(MSItems.ONION.get());

        tag(CommonTags.Items.TOOLS_KNIFE)
                .add(MSItems.DAGGER.get())
                .add(MSItems.DIAMOND_DAGGER.get())
                .add(MSItems.PIGLINS_PRIDE.get())
                .add(MSItems.BASILISK_BREATH_DRAGONSLAYER.get())
                .add(MSItems.HALLOWED_SKEWER.get())
                .add(MSItems.GENESIS_GODSTABBER.get())
                .add(MSItems.LIGHT_OF_MY_KNIFE.get())
                .add(MSItems.THOUSAND_DEGREE_KNIFE.get())
                .add(MSItems.STARSHARD_TRI_BLADE.get())
                .add(MSItems.TOOTHRIPPER.get())
                .add(MSItems.SHADOWRAZOR.get())
                .add(MSItems.PRINCESS_PERIL.get());

        tag(ModTags.Items.MEALS).add(
                CDItems.GRASSHOPPER_SALSA.get(),
                CDItems.BILESLAW.get()
        );

        tag(ModTags.Items.DRINKS).add(
                MSItems.APPLE_JUICE.get(),
                CDItems.STRAWBERRY_MILKSHAKE.get(),
                CDItems.SOPOR_ELIXIR.get(),
                CDItems.WICKED_ELIXIR.get()
        );

        tag(ModTags.Items.SWEETS).add(
                MSItems.BUILD_GUSHERS.get(),
                MSItems.AMBER_GUMMY_WORM.get(),
                MSItems.CAULK_PRETZEL.get(),
                MSItems.CHALK_CANDY_CIGARETTE.get(),
                MSItems.IODINE_LICORICE.get(),
                MSItems.SHALE_PEEP.get(),
                MSItems.TAR_LICORICE.get(),
                MSItems.COBALT_GUM.get(),
                MSItems.MARBLE_JAWBREAKER.get(),
                MSItems.MERCURY_SIXLETS.get(),
                MSItems.QUARTZ_JELLY_BEAN.get(),
                MSItems.SULFUR_CANDY_APPLE.get(),
                MSItems.AMETHYST_HARD_CANDY.get(),
                MSItems.GARNET_TWIX.get(),
                MSItems.RUBY_LOLLIPOP.get(),
                MSItems.RUST_GUMMY_EYE.get(),
                MSItems.DIAMOND_MINT.get(),
                MSItems.GOLD_CANDY_RIBBON.get(),
                MSItems.URANIUM_GUMMY_BEAR.get(),
                MSItems.ARTIFACT_WARHEAD.get(),
                MSItems.ZILLIUM_SKITTLES.get(),

                CDItems.MIND_HONEY.get(),
                CDItems.CONTINUE.get()
        );

        tag(ModTags.Items.CABINETS)
                .add(CDItems.BREATH_CABINET.get())
                .add(CDItems.LIFE_CABINET.get())
                .add(CDItems.LIGHT_CABINET.get())
                .add(CDItems.TIME_CABINET.get())
                .add(CDItems.HEART_CABINET.get())
                .add(CDItems.RAGE_CABINET.get())
                .add(CDItems.BLOOD_CABINET.get())
                .add(CDItems.DOOM_CABINET.get())
                .add(CDItems.VOID_CABINET.get())
                .add(CDItems.SPACE_CABINET.get())
                .add(CDItems.MIND_CABINET.get())
                .add(CDItems.HOPE_CABINET.get())
                .add(CDItems.CARVED_CABINET.get())
                .add(CDItems.TREATED_CABINET.get())
                .add(CDItems.LACQUERED_CABINET.get())
                .add(CDItems.GLOWING_CABINET.get())
                .add(CDItems.FROST_CABINET.get())
                .add(CDItems.RAINBOW_CABINET.get())
                .add(CDItems.END_CABINET.get())
                .add(CDItems.DEAD_CABINET.get())
                .add(CDItems.CINDERED_CABINET.get())
                .add(CDItems.SHADEWOOD_CABINET.get());

    }
}

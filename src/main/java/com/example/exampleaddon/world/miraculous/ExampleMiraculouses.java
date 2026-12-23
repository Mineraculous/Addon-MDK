package com.example.exampleaddon.world.miraculous;

import com.example.exampleaddon.ExampleAddon;
import com.example.exampleaddon.world.item.ExampleItems;
import dev.thomasglasser.mineraculous.api.core.customization.setting.CustomizationSettingKeys;
import dev.thomasglasser.mineraculous.api.core.customization.setting.CustomizationSettings;
import dev.thomasglasser.mineraculous.api.core.registries.MineraculousRegistries;
import dev.thomasglasser.mineraculous.api.data.curios.MineraculousCuriosProvider;
import dev.thomasglasser.mineraculous.api.sounds.MineraculousSoundEvents;
import dev.thomasglasser.mineraculous.api.util.ColorPalette;
import dev.thomasglasser.mineraculous.api.world.ability.Abilities;
import dev.thomasglasser.mineraculous.api.world.ability.Ability;
import dev.thomasglasser.mineraculous.api.world.ability.AbilityInstance;
import dev.thomasglasser.mineraculous.api.world.inventory.slot.source.InventorySlotSource;
import dev.thomasglasser.mineraculous.api.world.miraculous.Miraculous;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

/**
 * Demonstrates how to define and register a custom {@link Miraculous} via data generation.
 *
 * <p>In Mineraculous, Miraculouses are data-driven registry objects defined in datapacks.
 * We define their {@link ResourceKey}s here and generate the corresponding JSON resources
 * during data generation (see {@code ExampleDataGenerators}).
 */
public class ExampleMiraculouses {
    /// ResourceKey representing our custom Example Miraculous.
    public static final ResourceKey<Miraculous> EXAMPLE = create("example");

    private static ResourceKey<Miraculous> create(String name) {
        return ResourceKey.create(MineraculousRegistries.MIRACULOUS, ExampleAddon.modLoc(name));
    }

    /**
     * Bootstraps our custom Miraculous definitions for the datapack registry generator.
     *
     * @param context The bootstrap context provided by data generation.
     */
    public static void bootstrap(BootstrapContext<Miraculous> context) {
        HolderGetter<Ability> abilities = context.lookup(MineraculousRegistries.ABILITY);

        context.register(
                EXAMPLE,
                Miraculous.builder(
                        // 1. ColorPalette: Theme colors used for UI/names (primary), essence/effects (secondary), and flash visuals (tertiary)
                        ColorPalette.of(0x00ffcc, 0x00b38f, 0x33ffd6),
                        // 2. Curios slot source: Which Curio accessory slot this Miraculous occupies (e.g., brooch, ring, necklace)
                        InventorySlotSource.curio(MineraculousCuriosProvider.SLOT_BROOCH),
                        // 3. Tool/Weapon ItemStack: The item granted to the player when transformed
                        ExampleItems.EXAMPLE_JEWEL.toStack(),
                        // 4. Active Superpower Ability: The main ability triggered by the hero (e.g., Kamikotization, Cataclysm)
                        AbilityInstance.of(abilities.getOrThrow(Abilities.KAMIKOTIZATION)))
                        // 5. CustomizationSettings: Configures general settings like sound events
                        .customizationSettings(CustomizationSettings.builder()
                                .add(CustomizationSettingKeys.TRANSFORM_SOUND, MineraculousSoundEvents.BUTTERFLY_TRANSFORM)
                                .build())
                        // 6. Passive Abilities: Constant buffs or powers active while transformed
                        .passiveAbility(AbilityInstance.of(abilities.getOrThrow(Abilities.KAMIKO_CONTROL)))
                        .passiveAbility(AbilityInstance.of(abilities.getOrThrow(Abilities.KAMIKOTIZED_COMMUNICATION)))
                        .build());
    }
}

package de.murmel.industryworks.registry.creative_tab;

import de.murmel.industryworks.IndustryWorks;
import de.murmel.industryworks.registry.IndustryItemLike;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CreativeTabRegister {
    private static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IndustryWorks.MOD_ID);

    public static void register(IEventBus eventBus) {
        for (IndustryCreativeTab creativeTab : IndustryCreativeTab.values()) {
            Supplier<CreativeModeTab> supplier = CREATIVE_TABS.register(creativeTab.name, () -> {
                CreativeModeTab.Builder builder = CreativeModeTab.builder();

                builder.icon(() -> new ItemStack(creativeTab.displayItem.asItem()));
                builder.title(creativeTab.title);

                List<ResourceLocation> tabsBefore = new ArrayList<>();
                for (IndustryCreativeTab tabBefore : creativeTab.tabsBefore)
                    tabsBefore.add(ResourceLocation.fromNamespaceAndPath(IndustryWorks.MOD_ID, tabBefore.name));
                builder.withTabsBefore(tabsBefore.toArray(new ResourceLocation[]{}));

                builder.displayItems((parameters, output) -> {
                    for (IndustryItemLike itemLike : creativeTab.items)
                        output.accept(itemLike.asItem());
                });

                creativeTab.options.accept(builder);

                return builder.build();
            });

            creativeTab.setSupplier(supplier);
        }

        CREATIVE_TABS.register(eventBus);
    }
}

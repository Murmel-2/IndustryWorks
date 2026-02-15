package de.murmel.industryworks.registry.item;

import de.murmel.industryworks.IndustryWorks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ItemRegister {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IndustryWorks.MOD_ID);

    public static DeferredItem<BlockItem> createBlockItem(@NotNull String name, Supplier<BlockItem> supplier) {
        return ITEMS.register(name, supplier);
    }

    public static void register(IEventBus eventBus) {
        for (IndustryItem industryItem : IndustryItem.values()) {
            DeferredItem<Item> deferredItem = ITEMS.register(industryItem.name, industryItem.supplier);
            industryItem.setDeferredItem(deferredItem);
        }

        ITEMS.register(eventBus);
    }
}

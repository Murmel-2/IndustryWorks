package de.murmel.industryworks.registry.item;

import de.murmel.industryworks.registry.IndustryItemLike;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public enum IndustryItem implements IndustryItemLike {
    TEST_ITEM("test_item", () -> new Item(new Item.Properties())),
    ;

    public final String name;
    final Supplier<Item> supplier;
    private DeferredItem<Item> deferredItem;

    IndustryItem(@NotNull String name, @NotNull Supplier<Item> supplier) {
        this.name = name;
        this.supplier = supplier;
    }

    void setDeferredItem(DeferredItem<Item> deferredItem) {
        if (this.deferredItem != null) return;
        this.deferredItem = deferredItem;
    }

    @Override
    public Item asItem() {
        if (deferredItem == null) return supplier.get();
        return deferredItem.get();
    }
}

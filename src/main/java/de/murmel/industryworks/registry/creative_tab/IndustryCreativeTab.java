package de.murmel.industryworks.registry.creative_tab;

import de.murmel.industryworks.registry.IndustryItemLike;
import de.murmel.industryworks.registry.block.IndustryBlock;
import de.murmel.industryworks.registry.item.IndustryItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public enum IndustryCreativeTab {
    TEST_TAB("test_tab", IndustryItem.TEST_ITEM, Component.translatable("creativetab.industryworks.test_tab"), new ArrayList<>(), List.of(
            IndustryItem.TEST_ITEM,
            IndustryBlock.TEST_BLOCK,
            IndustryBlock.SECOND_TEST_BLOCK
    ), builder -> {})
    ;

    public final String name;
    final IndustryItemLike displayItem;
    final Component title;
    final List<IndustryCreativeTab> tabsBefore;
    final List<IndustryItemLike> items;
    final Consumer<CreativeModeTab.Builder> options;

    private Supplier<CreativeModeTab> supplier;

    IndustryCreativeTab(String name, IndustryItemLike displayItem, Component title, List<IndustryCreativeTab> tabsBefore, List<IndustryItemLike> items, Consumer<CreativeModeTab.Builder> options) {
        this.name = name;
        this.displayItem = displayItem;
        this.title = title;
        this.tabsBefore = tabsBefore;
        this.items = items;
        this.options = options;
    }

    public CreativeModeTab creativeTab() {
        return supplier.get();
    }

    void setSupplier(Supplier<CreativeModeTab> supplier) {
        if (this.supplier != null) return;
        this.supplier = supplier;
    }
}

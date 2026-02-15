package de.murmel.industryworks.registry.block;

import de.murmel.industryworks.registry.IndustryItemLike;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.util.function.Function;
import java.util.function.Supplier;

public enum IndustryBlock implements IndustryItemLike {
    TEST_BLOCK("test_block", () -> new Block(BlockBehaviour.Properties.of()), "test_block_lol"),
    SECOND_TEST_BLOCK("second_test_block", Block.class, BlockBehaviour.Properties.of(), "second_test_block_lol"),
    ;

    public final String name;
    final Supplier<Block> supplier;
    final Function<BlockBehaviour.Properties, ? extends Block> function;
    final BlockBehaviour.Properties properties;
    final String blockItemName;
    private DeferredBlock<Block> deferredBlock;
    private DeferredItem<BlockItem> deferredBlockItem;

    IndustryBlock(@NotNull String name, @NotNull Supplier<Block> supplier) {
        this(name, supplier, null);
    }

    IndustryBlock(@NotNull String name, @NotNull Supplier<Block> supplier, @Nullable String blockItemName) {
        this.name = name;
        this.supplier = supplier;
        this.function = null;
        this.properties = null;
        this.blockItemName = blockItemName;
    }

    <T extends Block> IndustryBlock(@NotNull String name, Class<T> blockClass, BlockBehaviour.Properties properties, @Nullable String blockItemName) {
        this.name = name;
        this.supplier = null;
        this.function = blockProperties -> {
            try {
                return blockClass.getDeclaredConstructor(BlockBehaviour.Properties.class).newInstance(blockProperties);
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException |
                     NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        };
        this.properties = properties;
        this.blockItemName = blockItemName;
    }

    public Block block() {
        if (deferredBlock == null) return supplier.get();
        return deferredBlock.get();
    }

    @SuppressWarnings("unchecked")
    public <T extends Block> T block(Class<T> ignored) {
        return (T) block();
    }

    public @Nullable BlockItem blockItem() {
        if (deferredBlockItem == null) return null;
        return deferredBlockItem.get();
    }

    void setDeferredBlock(DeferredBlock<Block> deferredBlock) {
        if (this.deferredBlock != null) return;
        this.deferredBlock = deferredBlock;
    }

    void setDeferredBlockItem(DeferredItem<BlockItem> deferredBlockItem) {
        if (this.deferredBlockItem != null) return;
        this.deferredBlockItem = deferredBlockItem;
    }

    @Override
    public Item asItem() {
        BlockItem blockItem = blockItem();
        if (blockItem == null) return Items.AIR;
        return blockItem;
    }
}

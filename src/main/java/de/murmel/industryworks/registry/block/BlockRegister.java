package de.murmel.industryworks.registry.block;

import de.murmel.industryworks.IndustryWorks;
import de.murmel.industryworks.registry.item.ItemRegister;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegister {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IndustryWorks.MOD_ID);

    public static void register(IEventBus eventBus) {
        for (IndustryBlock industryBlock : IndustryBlock.values()) {
            DeferredBlock<Block> deferredBlock;

            if (industryBlock.supplier != null) deferredBlock = BLOCKS.register(industryBlock.name, industryBlock.supplier);
            else if (industryBlock.function != null) deferredBlock = BLOCKS.registerBlock(industryBlock.name, industryBlock.function, industryBlock.properties);
            else continue;

            industryBlock.setDeferredBlock(deferredBlock);

            if (industryBlock.blockItemName == null) continue;
            DeferredItem<BlockItem> deferredBlockItem = ItemRegister.createBlockItem(industryBlock.blockItemName, () -> new BlockItem(industryBlock.block(), new Item.Properties()));
            industryBlock.setDeferredBlockItem(deferredBlockItem);
        }

        BLOCKS.register(eventBus);
    }
}

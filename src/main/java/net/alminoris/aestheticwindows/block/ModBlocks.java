package net.alminoris.aestheticwindows.block;

import net.alminoris.aestheticwindows.AestheticWindows;
import net.alminoris.aestheticwindows.block.custom.*;
import net.alminoris.aestheticwindows.item.ModItems;
import net.alminoris.aestheticwindows.util.helper.BlockSetsHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AestheticWindows.MOD_ID);

    public static final Dictionary<String, DeferredBlock<Block>> WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoodsNStones())
        {
            put(name, registerBlock("window_"+name, () -> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> VERTICAL_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoodsNStones())
        {
            put(name, registerBlock("vertical_window_"+name, () -> new WindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> FOURPANE_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoodsNStones())
        {
            put(name, registerBlock("fourpane_window_"+name, () -> new FourpaneWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> VERTICAL_FOURPANE_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoodsNStones())
        {
            put(name, registerBlock("vertical_fourpane_window_"+name, () -> new FourpaneWindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> EMPTY_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("empty_window_"+name, () -> new EmptyWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD))));
        }

        for(String name : BlockSetsHelper.getStones())
        {
            put(name, registerBlock("empty_window_"+name, () -> new EmptyWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> VERTICAL_EMPTY_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("vertical_empty_window_"+name, () -> new EmptyWindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD))));
        }

        for(String name : BlockSetsHelper.getStones())
        {
            put(name, registerBlock("vertical_empty_window_"+name, () -> new EmptyWindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> FOURPANE_EMPTY_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("fourpane_empty_window_"+name, () -> new FourpaneEmptyWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD))));
        }

        for(String name : BlockSetsHelper.getStones())
        {
            put(name, registerBlock("fourpane_empty_window_"+name, () -> new FourpaneEmptyWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> VERTICAL_FOURPANE_EMPTY_WINDOWS = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("vertical_fourpane_empty_window_"+name, () -> new FourpaneEmptyWindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD))));
        }

        for(String name : BlockSetsHelper.getStones())
        {
            put(name, registerBlock("vertical_fourpane_empty_window_"+name, () -> new FourpaneEmptyWindowVerticalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE))));
        }
    }};

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
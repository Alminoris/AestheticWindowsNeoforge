package net.alminoris.aestheticwindows;

import net.alminoris.aestheticwindows.block.ModBlocks;
import net.alminoris.aestheticwindows.util.helper.BlockSetsHelper;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AestheticWindows.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AestheticWindows.MOD_ID, value = Dist.CLIENT)
public class AestheticWindowsClient
{
    public AestheticWindowsClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
        for (String name : BlockSetsHelper.getWoodsNStones())
        {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.WINDOWS.get(name).get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.VERTICAL_WINDOWS.get(name).get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FOURPANE_WINDOWS.get(name).get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.VERTICAL_FOURPANE_WINDOWS.get(name).get(), RenderType.translucent());
        }
    }
}
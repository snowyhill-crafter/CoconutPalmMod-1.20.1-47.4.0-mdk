package com.snowyhill.coconutpalmmod.setup;


import com.snowyhill.coconutpalmmod.registry.ModItems;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonSetup {


    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // 30%: 葉・ヤシの葉・小さな植物素材（元のココナッツの確率も維持）
            ComposterBlock.COMPOSTABLES.put(ModItems.GREEN_COCONUT.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MATURE_COCONUT.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.GREEN_COCONUT_BLOCK_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.MATURE_COCONUT_BLOCK_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_LEAF.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_LEAVES_ITEM.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_SHELL.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_FIBER.get(), 0.30F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_FIBER_CARPET_ITEM.get(), 0.30F);

            // 50%: 果肉・花の付いた葉・加工した植物素材
            ComposterBlock.COMPOSTABLES.put(ModItems.SLICED_COCONUT.get(), 0.50F);
            ComposterBlock.COMPOSTABLES.put(ModItems.FLOWERING_HIBISCUS_MAGENTA_LEAVES_ITEM.get(), 0.50F);
            ComposterBlock.COMPOSTABLES.put(ModItems.FLOWERING_HIBISCUS_PINK_LEAVES_ITEM.get(), 0.50F);
            ComposterBlock.COMPOSTABLES.put(ModItems.FLOWERING_HIBISCUS_ORANGE_LEAVES_ITEM.get(), 0.50F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_FIBER_BLOCK_ITEM.get(), 0.50F);

            // 65%: 花（バニラの一般的な花と同じ）
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_FLOWER_ITEM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_MAGENTA_ITEM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_PINK_ITEM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_ORANGE_ITEM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_MAGENTA_FLOWER.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_PINK_FLOWER.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModItems.HIBISCUS_ORANGE_FLOWER.get(), 0.65F);

            // ココヤシの葉葺ブロック
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_THATCH_ITEM.get(), 0.85F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_THATCH_ROOF_ITEM.get(), 0.85F);
            ComposterBlock.COMPOSTABLES.put(ModItems.COCONUT_PALM_THATCH_SLAB_ITEM.get(), 0.30F);
        });
    }
}

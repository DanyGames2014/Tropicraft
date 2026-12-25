package net.danygames2014.tropicraft.init;

import net.danygames2014.tropicraft.Tropicraft;
import net.danygames2014.tropicraft.world.biome.TropicraftBiome;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.client.color.world.FoliageColors;
import net.minecraft.item.DyeItem;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;
import net.modificationstation.stationapi.api.client.event.color.block.BlockColorsRegisterEvent;
import net.modificationstation.stationapi.api.client.event.color.item.ItemColorsRegisterEvent;

public class ColorizerListener {
    @EventListener
    public void registerColorizers(ItemColorsRegisterEvent event){
        event.itemColors.register((itemStack, layer) -> {
            return layer == 1 ? (itemStack.getStationNbt().contains("color") ? itemStack.getStationNbt().getInt("color") : 16777215) : 16777215;
        }, Tropicraft.colorCloner);

        event.itemColors.register((itemStack, layer) -> {
            if(itemStack.getDamage() == 16){
                return 16777215;
            }

            return layer == 1 ? DyeItem.colors[Math.min(itemStack.getDamage(), DyeItem.colors.length-1)] : 16777215;
        }, Tropicraft.beachChair);
    }
    
    @EventListener
    public void registerBlockColorizer(BlockColorsRegisterEvent event) {
        event.blockColors.registerColorProvider((state, world, pos, tintIndex) -> {
            if (tintIndex != 0 || world == null || pos == null) {
                return 0xFFFFFFFF;
            }

            BiomeSource biomeSource = world.method_1781();
            if (biomeSource == null) {
                return 0xFFFFFFFF;
            }

            Biome biome = biomeSource.getBiomesInArea(pos.x, pos.z, 1, 1)[0];
            if (biome instanceof TropicraftBiome) {
                return biome.foliageColor;
            }

            double temperature = world.method_1781().temperatureMap[0];
            double humidity = world.method_1781().downfallMap[0];
            return FoliageColors.getColor(temperature, humidity);

        },Tropicraft.fruitTreeLeaves, Tropicraft.grapefruitTreeLeaves, Tropicraft.lemonTreeLeaves, Tropicraft.limeTreeLeaves, Tropicraft.orangeTreeLeaves);
    }
}

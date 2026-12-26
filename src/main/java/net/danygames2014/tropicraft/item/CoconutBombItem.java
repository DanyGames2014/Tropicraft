package net.danygames2014.tropicraft.item;

import net.danygames2014.tropicraft.entity.CoconutBombEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.template.item.TemplateItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class CoconutBombItem extends TemplateItem {
    public CoconutBombItem(Identifier identifier) {
        super(identifier);
    }

    @Override
    public ItemStack use(ItemStack stack, World world, PlayerEntity player) {
        stack.count--;
        world.playSound(player, "random.bow", 0.5F, 0.4F / (random.nextFloat() * 0.4F + 0.8F));
        if (!world.isRemote) {
            CoconutBombEntity bomb = new CoconutBombEntity(world, player);
            world.spawnEntity(bomb);
        }
        
        return stack;
    }
}

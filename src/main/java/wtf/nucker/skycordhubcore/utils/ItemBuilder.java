package wtf.nucker.skycordhubcore.utils;


import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.material.MaterialData;

import java.util.Arrays;
import java.util.List;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class ItemBuilder {

    private ItemStack item;
    private final ItemMeta meta;

    public ItemBuilder() {
        this.item = new ItemStack(Material.PAPER, 1);
        this.meta = item.getItemMeta();
    }

    public ItemBuilder setType(Material mat) {
        this.item.setType(mat);
        return this;
    }

    public ItemBuilder setName(String name) {
        meta.setDisplayName(ChatUtils.translate(name));
        return this;
    }

    public ItemBuilder setLore(String... lore) {
        meta.setLore(ChatUtils.translate(Arrays.asList(lore)));
        return this;
    }

    public ItemBuilder setLore(List<String> lore) {
        meta.setLore(ChatUtils.translate(lore));
        return this;
    }

    public ItemBuilder setAmount(int amount) {
        item.setAmount(amount);
        return this;
    }

    public ItemBuilder setData(short data) {
        item.setDurability(data);
        return this;
    }

    public ItemStack build() {
        item.setItemMeta(meta);
        return this.item;
    }

}

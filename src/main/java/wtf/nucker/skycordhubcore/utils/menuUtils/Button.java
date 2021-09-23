package wtf.nucker.skycordhubcore.utils.menuUtils;

import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import wtf.nucker.skycordhubcore.HubCore;

import java.util.UUID;

/**
 * @author Nucker
 * @project KitPvpCore
 * @date 01/07/2021
 */
public abstract class Button {

    private final ItemStack item;
    private final UUID id;
    private int slot = -1; // -1 is the default slot unless set. Only used when set

    /**
     * Creates item
     * @param item the item the button being created for
     */
    public Button(ItemStack item) {
        this.id = UUID.randomUUID();
        net.minecraft.server.v1_8_R3.ItemStack craftItem = CraftItemStack.asNMSCopy(item);
        NBTTagCompound comp = craftItem.getTag();
        if(comp == null) comp = new NBTTagCompound();
        comp.setString("button", id.toString());
        craftItem.setTag(comp);
        item = CraftItemStack.asBukkitCopy(craftItem);
        this.item = item;

        HubCore.getInstance().getMenuManager().registerButton(this);
    }

    public void setSlot(int slot) {
        this.slot = slot;
    }

    public int getSlot() {
        return slot;
    }

    public abstract void onClick(InventoryClickEvent event);

    public ItemStack getItem() {
        return item;
    }

    public UUID getId() {
        return id;
    }

    public static boolean isButton(ItemStack item) {
        if (item == null || item.getType().equals(Material.AIR)) return false;
        return CraftItemStack.asNMSCopy(item).getTag().hasKey("button");
    }

    public static Button getButtonById(UUID id) {
        return HubCore.getInstance().getMenuManager().getButtons().get(id);
    }
}

package wtf.nucker.skycordhubcore.utils.menuUtils;

import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.utils.ChatUtils;
import wtf.nucker.skycordhubcore.utils.ItemBuilder;

import java.util.List;

/**
 * @author Nucker
 * @project KitPvpCore
 * @date 01/07/2021
 */
public abstract class PaginatedMenu extends Menu {

    private final int spaces;
    private List<ItemStack> items;
    private final int totalPages;
    private int page = 0;

    public PaginatedMenu(int rows, String title, List<ItemStack> items, int spaces) {
        super(rows, title);
        this.spaces = spaces;
        this.items = items;
        this.totalPages = (int) Math.ceil((double) items.size() / spaces);
    }

    public void openPage(Player player, int page) {
        if(page <= 0) {
            player.sendMessage(ChatUtils.translate("&cNo last page"));
            return;
        }
        if(page > this.totalPages) {
            player.sendMessage(ChatUtils.translate("&cNo next page"));
            return;
        }
        this.page = page;
        for (int i = 0; i < this.getInventory().getSize(); i++) {
            this.getInventory().setItem(i, null);
        }
        int upperIndex = page * this.spaces;
        int lowerIndex = upperIndex - spaces;
        this.addFiller(new Button(new ItemBuilder().setType(Material.PAPER).setName("&aPrevious page").setLore("&7Click to go to the last page").build()) {
            @Override
            public void onClick(InventoryClickEvent event) {
                PaginatedMenu.this.openPage(player, PaginatedMenu.this.page - 1);
            }
        }, new Button(new ItemBuilder().setType(Material.PAPER).setName("&aNext page").setLore("&7Click to go to the next page").build()) {
            @Override
            public void onClick(InventoryClickEvent event) {
                PaginatedMenu.this.openPage(player, PaginatedMenu.this.page +1);
            }
        }, new Button(new ItemBuilder().setType(Material.BARRIER).setName("&cClose menu").setLore("&7Click to close the menu").build()) {
            @Override
            public void onClick(InventoryClickEvent event) {
                event.getWhoClicked().closeInventory();
            }
        }, new ItemBuilder().setType(Material.STAINED_GLASS_PANE).setData(DyeColor.BLACK.getData()).setName("").build());

        if(items.size() > spaces) {
            for (int i = lowerIndex; i < upperIndex; i++) {
                if(i > (items.size()-1)) return;
                this.setButton(new Button(items.get(i)) {
                    @Override
                    public void onClick(InventoryClickEvent event) {
                        PaginatedMenu.this.onClick(event);
                    }
                }, this.getInventory().firstEmpty());
            }
        }else {
            for (ItemStack item : items) {
                this.setButton(new Button(item) {
                    @Override
                    public void onClick(InventoryClickEvent event) {
                        PaginatedMenu.this.onClick(event);
                    }
                }, this.getInventory().firstEmpty());
            }
        }

        player.openInventory(this.getInventory());
        HubCore.getInstance().getMenuManager().getOpenMenus().put(player, this);
    }

    public void setItems(List<ItemStack> items) {
        this.items = items;
    }

    @Override
    public void open(Player p) {
        this.openPage(p, 1);
    }

    public abstract void onClick(InventoryClickEvent e);
    public abstract void addFiller(Button previousPageButton, Button nextPageButton, Button closeInvButton, ItemStack filler);


    public List<ItemStack> getItems() {
        return items;
    }

    public int getSpaces() {
        return spaces;
    }
}

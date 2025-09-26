package ru.welldev.storage.item;

import ru.welldev.module.enums.ItemGiveType;

public class ItemConfig {
    private ItemGiveType giveType;
    private String material;
    private int amount;
    private String name;
    private boolean enabled;

    public ItemConfig() {
        this.giveType = ItemGiveType.FIRST_JOIN;
        this.material = "STONE";
        this.amount = 1;
        this.name = "";
        this.enabled = false;
    }

    public ItemGiveType getGiveType() { return giveType; }
    public void setGiveType(ItemGiveType giveType) { this.giveType = giveType; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public boolean shouldGiveItem(boolean isFirstJoin) {
        if (!enabled) return false;

        switch (giveType) {
            case ALWAYS:
                return true;
            case FIRST_JOIN:
                return isFirstJoin;
            case NEVER:
            default:
                return false;
        }
    }
}
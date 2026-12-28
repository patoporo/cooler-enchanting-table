package patoporo.patoporo.cet.client.config;

import java.awt.*;

public class CETConfigs {
    private Color                   glowingEffectColor            = DefaultConfig.glowingEffectColor;
    private boolean                 enchantedGlow                 = DefaultConfig.enchantedGlow;
    private boolean                 glowHaveColor                 = DefaultConfig.glowHaveColor;
    private boolean                 isPlayerModelWorkerActive     = DefaultConfig.isPlayerModelWorkerActive;
    private boolean                 isItemWorkerActive            = DefaultConfig.isItemWorkerActive;
    private boolean                 renderBookByDefault           = DefaultConfig.renderBookByDefault;
    private boolean                 renderBookAsModel             = DefaultConfig.renderBookAsModel;
    private boolean                 renderCurrency                = DefaultConfig.renderCurrency;
    private ItemRotationMode        itemRotationOption            = DefaultConfig.itemRotationOption;
    private ItemRotationMode        playerModelRotationOption     = DefaultConfig.playerModelRotationOption;


    private static final CETConfigs INSTANCE = new CETConfigs();

    private CETConfigs(){
    }

    public static CETConfigs getInstance() {
        return INSTANCE;
    }

    public Color getGlowingEffectColor() {
        return glowingEffectColor;
    }

    public void setGlowingEffectColor(Color glowingEffectColor) {
        this.glowingEffectColor = glowingEffectColor;
    }

    public boolean doEnchantedGlow() {
        return enchantedGlow;
    }

    public void setEnchantedGlow(boolean enchantedGlow) {
        this.enchantedGlow = enchantedGlow;
    }

    public boolean isGlowHaveColor() {
        return glowHaveColor;
    }

    public void setGlowHaveColor(boolean glowHaveColor) {
        this.glowHaveColor = glowHaveColor;
    }

    public boolean isPlayerModelWorkerActive() {
        return isPlayerModelWorkerActive;
    }

    public void setIsPlayerModelWorkerActive(boolean isPlayerModelWorkerActive) {
        this.isPlayerModelWorkerActive = isPlayerModelWorkerActive;
    }

    public boolean isItemWorkerActive() {
        return isItemWorkerActive;
    }

    public void setIsItemWorkerActive(boolean isItemWorkerActive) {
        this.isItemWorkerActive = isItemWorkerActive;
    }

    public boolean renderBookByDefault() {
        return renderBookByDefault;
    }

    public void setRenderBookByDefault(boolean renderBookByDefault) {
        this.renderBookByDefault = renderBookByDefault;
    }

    public ItemRotationMode getItemRotationOption() {
        return itemRotationOption;
    }

    public void setItemRotationOption(ItemRotationMode itemRotationOption) {
        this.itemRotationOption = itemRotationOption;
    }

    public ItemRotationMode getPlayerModelRotationOption() {
        return playerModelRotationOption;
    }

    public void setPlayerModelRotationOption(ItemRotationMode playerModelRotationOption) {
        this.playerModelRotationOption = playerModelRotationOption;
    }

    public boolean renderBookAsModel() {
        return renderBookAsModel;
    }

    public void setRenderBookAsModel(boolean renderBookAsModel) {
        this.renderBookAsModel = renderBookAsModel;
    }

    public boolean isRenderCurrency() {
        return renderCurrency;
    }

    public void setRenderCurrency(boolean renderCurrency) {
        this.renderCurrency = renderCurrency;
    }
}


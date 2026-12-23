package com.ultramega.universalgrid.neoforge;

import com.ultramega.universalgrid.common.Config;
import com.ultramega.universalgrid.common.DefaultEnergyUsage;
import com.ultramega.universalgrid.common.gui.view.GridTypes;

import net.neoforged.neoforge.common.ModConfigSpec;

import static com.ultramega.universalgrid.common.UniversalGridIdentifierUtil.createUniversalGridTranslationKey;

public class ConfigImpl implements Config {
    private final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
    private final ModConfigSpec.Builder clientBuilder = new ModConfigSpec.Builder();
    private final ModConfigSpec spec;
    private final ModConfigSpec clientSpec;
    private final WirelessUniversalGridEntry wirelessUniversalGrid;

    public ConfigImpl() {
        this.wirelessUniversalGrid = new WirelessUniversalGridEntryImpl();
        this.spec = this.builder.build();
        this.clientSpec = this.clientBuilder.build();
    }

    public ModConfigSpec getSpec() {
        return this.spec;
    }

    public ModConfigSpec getClientSpec() {
        return this.clientSpec;
    }

    @Override
    public WirelessUniversalGridEntry getWirelessUniversalGrid() {
        return this.wirelessUniversalGrid;
    }

    private static String translationKey(final String value) {
        return createUniversalGridTranslationKey("text.autoconfig", "option." + value);
    }

    private class WirelessUniversalGridEntryImpl implements WirelessUniversalGridEntry {
        private final ModConfigSpec.LongValue energyCapacity;
        private final ModConfigSpec.EnumValue<GridTypes> gridType;
        private final ModConfigSpec.BooleanValue keepSearchText;

        WirelessUniversalGridEntryImpl() {
            ConfigImpl.this.builder.translation(translationKey("wirelessUniversalGrid")).push("wirelessUniversalGrid");
            this.energyCapacity = ConfigImpl.this.builder
                .translation(translationKey("wirelessUniversalGrid.energyCapacity"))
                .defineInRange("energyCapacity", DefaultEnergyUsage.WIRELESS_UNIVERSAL_GRID_CAPACITY, 0, Long.MAX_VALUE);
            this.gridType = ConfigImpl.this.builder
                .translation(translationKey("wirelessUniversalGrid.gridType"))
                .defineEnum("gridType", GridTypes.WIRELESS_GRID);
            ConfigImpl.this.builder.pop();

            ConfigImpl.this.clientBuilder.translation(translationKey("wirelessUniversalGrid")).push("wirelessUniversalGrid");
            this.keepSearchText = ConfigImpl.this.clientBuilder
                .translation(translationKey("wirelessUniversalGrid.keepSearchText"))
                .define("keepSearchText", true);
            ConfigImpl.this.clientBuilder.pop();
        }

        @Override
        public long getEnergyCapacity() {
            return this.energyCapacity.get();
        }

        @Override
        public GridTypes getGridType() {
            return this.gridType.get();
        }

        @Override
        public void setGridType(final GridTypes gridType) {
            if (gridType != this.gridType.get()) {
                this.gridType.set(gridType);
                ConfigImpl.this.spec.save();
            }
        }

        @Override
        public boolean isKeepSearchText() {
            return this.keepSearchText.get();
        }
    }
}

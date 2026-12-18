package net.meinlogan.mod;

import java.util.EnumMap;
import java.util.Map;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(MeinSmpMod.MODID)
public class MeinSmpMod {
    public static final String MODID = "meinsmpmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    /** One item per card, e.g. meinsmpmod:ember_card. */
    public static final Map<Card, DeferredItem<CardItem>> CARDS = new EnumMap<>(Card.class);

    static {
        for (Card card : Card.values()) {
            CARDS.put(card, ITEMS.registerItem(card.id() + "_card",
                    props -> new CardItem(card, props), new Item.Properties().rarity(Rarity.RARE)));
        }
    }

    public static final DeferredItem<UpgradeCardItem> UPGRADE_CARD = ITEMS.registerItem("upgrade_card",
            UpgradeCardItem::new, new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));

    public MeinSmpMod(IEventBus modBus, ModContainer container) {
        ITEMS.register(modBus);
        CardData.ATTACHMENTS.register(modBus);

        modBus.addListener(Network::register);
        modBus.addListener(this::addCreative);
        NeoForge.EVENT_BUS.register(GameEvents.class);
        NeoForge.EVENT_BUS.addListener(CardCommands::register);

        container.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            CARDS.values().forEach(card -> event.accept(card.get()));
            event.accept(UPGRADE_CARD.get());
        }
    }
}

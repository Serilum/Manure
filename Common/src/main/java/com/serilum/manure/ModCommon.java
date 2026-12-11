package com.serilum.manure;

import com.serilum.collective.functions.CreativeModeTabFunctions;
import com.serilum.collective.services.Services;
import com.serilum.collective.translations.ServerTranslationPack;
import com.serilum.manure.config.ConfigHandler;
import com.serilum.manure.items.ManureItems;
import com.serilum.manure.util.Reference;
import com.serilum.manure.util.Util;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.Item;

public class ModCommon {

	public static void init() {
		ServerTranslationPack.requireClientTranslations(Reference.NAME);
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		Util.moveBlacklistFileIntoConfig();
	}

	public static void registerAssets(Object modEventBusObject) {
		Services.REGISTERITEM.registerItem(modEventBusObject, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "manure"), (properties) -> new BoneMealItem(properties), new Item.Properties().dispensed(DispenseBehaviorIds.BONE_MEAL), CreativeModeTabFunctions.getCreativeModeTabResourceKey("tools_and_utilities"), true);
	}

	public static void setAssets() {
		ManureItems.MANURE = Services.REGISTERITEM.getRegisteredItem(Identifier.fromNamespaceAndPath(Reference.MOD_ID, "manure"));
	}
}
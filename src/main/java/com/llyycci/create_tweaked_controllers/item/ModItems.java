package com.llyycci.create_tweaked_controllers.item;

import com.llyycci.create_tweaked_controllers.Create_Tweaked_Controllers;
import com.llyycci.create_tweaked_controllers.tabs.CTC_CreativeTabs;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.util.entry.ItemEntry;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.network.chat.Component;

public class ModItems {
	private static final CreateRegistrate REGISTRATE = Create_Tweaked_Controllers.registrate();

	static {
		REGISTRATE.setCreativeTab(CTC_CreativeTabs.BASE.key());
	}
	//参考内容：Create:LinkedControllerItem & CreateTweakedControllers:TweakedLinkedControllerItem
	public static final ItemEntry<TweakedLinkedControllerItem> TWEAKED_LINKED_CONTROLLER =
			REGISTRATE.item("tweaked_linked_controller", TweakedLinkedControllerItem::new)
					.properties(p -> p.stacksTo(1))//设置最大堆叠数
					.transform(CreateRegistrate.customRenderedItem(() -> TweakedLinkedControllerItemRenderer::new))//设置渲染器
					.model(AssetLookup.itemModelWithPartials())//设置模型
					.register();

//	static{//向创造物品栏中添加物品
//		ItemGroupEvents.modifyEntriesEvent(CTC_CreativeTabs.BASE.key()).register(content -> content.accept(TWEAKED_LINKED_CONTROLLER));
//	}
	public static void register(){}
}

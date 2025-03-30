package com.llyycci.create_tweaked_controllers.config;

import com.simibubi.create.foundation.config.ConfigBase;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModClientConfig extends ConfigBase {
	//添加静态实例
	//public static final ModClientConfig INSTANCE = new ModClientConfig();
	//public static final ForgeConfigSpec SPEC;

	public final ConfigGroup client = group(0, "client", Comments.client);
	public final ConfigBool USE_CUSTOM_MAPPINGS = b(false, "use_custom_mappings", Comments.use_custom_mappings);
	public final ConfigBool TOGGLE_MOUSE_FOCUS = b(false, "toggle_mouse_focus", Comments.toggle_mouse_focus);
	public final ConfigBool AUTO_RESET_MOUSE_FOCUS = b(true, "auto_reset_mouse_focus", Comments.auto_reset_mouse_focus);
	//public final ConfigBool AUTO_DETECT_INPUT_TYPE;
	public final ConfigInt CONFIG_BUTTON_MAIN_MENU_ROW = i(2,0,4, "config_button_main_menu_row", Comments.config_button_main_menu_row);
	public final ConfigInt CONFIG_BUTTON_MAIN_MENU_OFFSET = i(4,Integer.MIN_VALUE,Integer.MAX_VALUE, "config_button_main_menu_offset", Comments.config_button_main_menu_offset);
	public final ConfigInt CONFIG_BUTTON_INGAME_MENU_ROW = i(2,0,5, "config_button_ingame_menu_row", Comments.config_button_ingame_menu_row);
	public final ConfigInt CONFIG_BUTTON_INGAME_MENU_OFFSET = i(-4,Integer.MIN_VALUE,Integer.MAX_VALUE, "config_button_ingame_menu_offset", Comments.config_button_ingame_menu_offset);
	public final ConfigEnum<ControllerLayoutType> CONTROLLER_LAYOUT_TYPE = e(ControllerLayoutType.XBOX, "controller_layout_type", Comments.controller_layout_type);

//	public ModClientConfig(){
//		this.client = this.group(0, "client", new String[]{ModClientConfig.Comments.client});
//		this.USE_CUSTOM_MAPPINGS = this.b(false, "use_custom_mappings", new String[]{ModClientConfig.Comments.use_custom_mappings});
//		this.TOGGLE_MOUSE_FOCUS = this.b(false, "toggle_mouse_focus", new String[]{ModClientConfig.Comments.toggle_mouse_focus});
//		this.AUTO_RESET_MOUSE_FOCUS = this.b(true, "auto_reset_mouse_focus", new String[]{ModClientConfig.Comments.auto_reset_mouse_focus});
//		this.CONFIG_BUTTON_MAIN_MENU_ROW = this.i(2,0,4, "config_button_main_menu_row", new String[]{ModClientConfig.Comments.config_button_main_menu_row});
//		this.CONFIG_BUTTON_MAIN_MENU_OFFSET = this.i(4,Integer.MIN_VALUE,Integer.MAX_VALUE, "config_button_main_menu_offset", new String[]{ModClientConfig.Comments.config_button_main_menu_offset});
//		this.CONFIG_BUTTON_INGAME_MENU_ROW = this.i(3,0,5, "config_button_ingame_menu_row",new String[]{ModClientConfig.Comments.config_button_ingame_menu_offset});
//		this.CONFIG_BUTTON_INGAME_MENU_OFFSET = this.i(4,Integer.MIN_VALUE,Integer.MAX_VALUE, "config_button_ingame_menu_offset", new String[]{ModClientConfig.Comments.config_button_ingame_menu_offset});
//		this.CONTROLLER_LAYOUT_TYPE = this.e(ControllerLayoutType.XBOX, "controller_layout_type", new String[]{ModClientConfig.Comments.controller_layout_type});
//
//	}
	@Override
	public void registerAll(ForgeConfigSpec.Builder builder) {
		super.registerAll(builder);
	}
	public String getName() {
		return "client";
	}

	private static class Comments {// 集中设置注释
		static String client = "Client settings for Create: Tweaked Controller";
		static String use_custom_mappings = "Wether or not to use custom axis/button mappings, default is false";
		static String toggle_mouse_focus = "Does the mouse cursor focus key acts as toggle instead of hold, default is false";
		static String auto_reset_mouse_focus = "Does the mouse cursor inputs are automatically reset when the controller item is put down, default is true";
		//static String auto_detect_input_type = "";
		static String config_button_main_menu_row = "Row of the Controller Settings button in the main menu, default is 2";
		static String config_button_main_menu_offset = "X Offset of the Controller Settings button in the main menu, default is 4";
		static String config_button_ingame_menu_row = "Row of the Controller Settings button in the ingame pause menu, default is 3";
		static String config_button_ingame_menu_offset = "X Offset of the Controller Settings button in the ingame pause menu, default is 4";
		static String controller_layout_type = "What is the layout used for the display controller in the config menus, default is XBOX";
	}
	public enum ControllerLayoutType
	{
		XBOX,
		NINTENDO,
		PLAYSTATION;
	}
}


package be.ggames.massivecoreupdate;

import be.ggames.massivecoreupdate.adapter.AdapterBackstringSet;
import be.ggames.massivecoreupdate.adapter.AdapterBannerPatterns;
import be.ggames.massivecoreupdate.adapter.AdapterEntry;
import be.ggames.massivecoreupdate.adapter.AdapterEntityInternalMap;
import be.ggames.massivecoreupdate.adapter.AdapterInventory;
import be.ggames.massivecoreupdate.adapter.AdapterItemStack;
import be.ggames.massivecoreupdate.adapter.AdapterJsonElement;
import be.ggames.massivecoreupdate.adapter.AdapterMassiveList;
import be.ggames.massivecoreupdate.adapter.AdapterMassiveMap;
import be.ggames.massivecoreupdate.adapter.AdapterMassiveSet;
import be.ggames.massivecoreupdate.adapter.AdapterMassiveTreeMap;
import be.ggames.massivecoreupdate.adapter.AdapterMassiveTreeSet;
import be.ggames.massivecoreupdate.adapter.AdapterModdedEnumType;
import be.ggames.massivecoreupdate.adapter.AdapterMson;
import be.ggames.massivecoreupdate.adapter.AdapterMsonEvent;
import be.ggames.massivecoreupdate.adapter.AdapterPlayerInventory;
import be.ggames.massivecoreupdate.adapter.AdapterSound;
import be.ggames.massivecoreupdate.adapter.AdapterUUID;
import be.ggames.massivecoreupdate.collections.BackstringSet;
import be.ggames.massivecoreupdate.collections.MassiveList;
import be.ggames.massivecoreupdate.collections.MassiveListDef;
import be.ggames.massivecoreupdate.collections.MassiveMap;
import be.ggames.massivecoreupdate.collections.MassiveMapDef;
import be.ggames.massivecoreupdate.collections.MassiveSet;
import be.ggames.massivecoreupdate.collections.MassiveSetDef;
import be.ggames.massivecoreupdate.collections.MassiveTreeMap;
import be.ggames.massivecoreupdate.collections.MassiveTreeMapDef;
import be.ggames.massivecoreupdate.collections.MassiveTreeSet;
import be.ggames.massivecoreupdate.collections.MassiveTreeSetDef;
import be.ggames.massivecoreupdate.command.type.RegistryType;
import be.ggames.massivecoreupdate.item.DataBannerPattern;
import be.ggames.massivecoreupdate.item.DataItemStack;
import be.ggames.massivecoreupdate.item.WriterItemStack;
import be.ggames.massivecoreupdate.mixin.MixinEvent;
import be.ggames.massivecoreupdate.mson.Mson;
import be.ggames.massivecoreupdate.mson.MsonEvent;
import be.ggames.massivecoreupdate.nms.NmsBasics;
import be.ggames.massivecoreupdate.nms.NmsItemStackCreate17R4P;
import be.ggames.massivecoreupdate.ps.PS;
import be.ggames.massivecoreupdate.ps.PSAdapter;
import be.ggames.massivecoreupdate.store.Coll;
import be.ggames.massivecoreupdate.store.EntityInternalMap;
import be.ggames.massivecoreupdate.store.ModificationPollerLocal;
import be.ggames.massivecoreupdate.store.ModificationPollerRemote;
import be.ggames.massivecoreupdate.store.migrator.MigratorUtil;
import be.ggames.massivecoreupdate.util.BoardUtil;
import be.ggames.massivecoreupdate.util.ContainerUtil;
import be.ggames.massivecoreupdate.util.EventUtil;
import be.ggames.massivecoreupdate.util.IdUtil;
import be.ggames.massivecoreupdate.util.IntervalUtil;
import be.ggames.massivecoreupdate.util.InventoryUtil;
import be.ggames.massivecoreupdate.util.MUtil;
import be.ggames.massivecoreupdate.util.PeriodUtil;
import be.ggames.massivecoreupdate.util.PlayerUtil;
import be.ggames.massivecoreupdate.util.RecipeUtil;
import be.ggames.massivecoreupdate.util.ReflectionUtil;
import be.ggames.massivecoreupdate.util.SignUtil;
import be.ggames.massivecoreupdate.util.SmokeUtil;
import be.ggames.massivecoreupdate.util.TimeDiffUtil;
import be.ggames.massivecoreupdate.util.TimeUnit;
import be.ggames.massivecoreupdate.util.Txt;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

public class MassiveCore extends MassivePlugin
{
	// -------------------------------------------- //
	// COMMON CONSTANTS
	// -------------------------------------------- //
	
	public final static String INSTANCE = "instance";
	public final static String DEFAULT = "default";
	public static final String NONE = Txt.parse("<silver>none");
	
	public final static Set<String> NOTHING = MUtil.treeset("", "none", "null", "nothing");
	public final static Set<String> REMOVE = MUtil.treeset("clear", "c", "delete", "del", "d", "erase", "e", "remove", "rem", "r", "reset", "res");
	public final static Set<String> NOTHING_REMOVE = MUtil.treeset("", "none", "null", "nothing", "clear", "c", "delete", "del", "d", "erase", "e", "remove", "rem", "r", "reset", "res");
	
	
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static MassiveCore i;
	public static MassiveCore get() { return i; }
	public MassiveCore() { i = this; }
	
	// -------------------------------------------- //
	// STATIC
	// -------------------------------------------- //
	
	public static Random random = new Random();
	public static Gson gson = getMassiveCoreGsonBuilder().create();
	
	public static GsonBuilder getMassiveCoreGsonBuilder()
	{
		// Create
		GsonBuilder ret = new GsonBuilder();
		
		// Basic Behavior
		ret.setPrettyPrinting();
		ret.disableHtmlEscaping();
		ret.excludeFieldsWithModifiers(Modifier.TRANSIENT);
		
		// Raw Adapters
		ret.registerTypeAdapter(JsonNull.class, AdapterJsonElement.get());
		ret.registerTypeAdapter(JsonPrimitive.class, AdapterJsonElement.get());
		ret.registerTypeAdapter(JsonArray.class, AdapterJsonElement.get());
		ret.registerTypeAdapter(JsonObject.class, AdapterJsonElement.get());
		
		// Enumeration Annotation Dodge
		ret.registerTypeAdapterFactory(AdapterModdedEnumType.ENUM_FACTORY);
		
		// Massive Containers
		ret.registerTypeAdapter(MassiveList.class, AdapterMassiveList.get());
		ret.registerTypeAdapter(MassiveListDef.class, AdapterMassiveList.get());
		ret.registerTypeAdapter(MassiveMap.class, AdapterMassiveMap.get());
		ret.registerTypeAdapter(MassiveMapDef.class, AdapterMassiveMap.get());
		ret.registerTypeAdapter(MassiveSet.class, AdapterMassiveSet.get());
		ret.registerTypeAdapter(MassiveSetDef.class, AdapterMassiveSet.get());
		ret.registerTypeAdapter(MassiveTreeMap.class, AdapterMassiveTreeMap.get());
		ret.registerTypeAdapter(MassiveTreeMapDef.class, AdapterMassiveTreeMap.get());
		ret.registerTypeAdapter(MassiveTreeSet.class, AdapterMassiveTreeSet.get());
		ret.registerTypeAdapter(MassiveTreeSetDef.class, AdapterMassiveTreeSet.get());
		
		// Entries (Is this still needed?)
		ret.registerTypeAdapter(Entry.class, AdapterEntry.get());
		
		// Assorted Custom
		ret.registerTypeAdapter(BackstringSet.class, AdapterBackstringSet.get());
		ret.registerTypeAdapter(PS.class, PSAdapter.get());
		ret.registerTypeAdapter(Sound.class, AdapterSound.get());
		ret.registerTypeAdapter(UUID.class, AdapterUUID.get());

		// Mson
		ret.registerTypeAdapter(Mson.class, AdapterMson.get());
		ret.registerTypeAdapter(MsonEvent.class, AdapterMsonEvent.get());
		
		// Banner Patterns Upgrade Adapter
		// NOTE: Must come after the "MassiveContainers" section for priority.
		Type typeBannerPatterns = new TypeToken<MassiveListDef<DataBannerPattern>>(){}.getType();
		ret.registerTypeAdapter(typeBannerPatterns, AdapterBannerPatterns.get());
		
		// ItemStack
		ret.registerTypeAdapter(ItemStack.class, AdapterItemStack.get());
		Class<?> classCraftItemStack = NmsItemStackCreate17R4P.getClassCraftItemStackCatch();
		if (classCraftItemStack != null) ret.registerTypeAdapter(classCraftItemStack, AdapterItemStack.get());
		
		// Inventory
		ret.registerTypeAdapter(Inventory.class, AdapterInventory.get());
		ret.registerTypeAdapter(PlayerInventory.class, AdapterPlayerInventory.get());
		
		// Storage
		ret.registerTypeAdapter(EntityInternalMap.class, AdapterEntityInternalMap.get());
		
		// Return
		return ret;
	}
	
	public static String getServerId() { return ConfServer.serverid; }
	public static String getTaskServerId() { return MassiveCoreMConf.get().taskServerId; }
	public static boolean isTaskServer()
	{
		String taskServerId = getTaskServerId();
		if (taskServerId == null) return true;
		if (getServerId().equals(taskServerId)) return true;
		return false;
	}
	
	// -------------------------------------------- //
	// LOAD
	// -------------------------------------------- //
	
	@Override
	public void onLoadInner()
	{
		// These util classes are not automatically loaded/resolved when MassiveCore is being loaded.
		// However they need to be loaded to ensure async safety.
		// This fixes a race condition within the asynchronous class loader (LinkageError).
		ReflectionUtil.forceLoadClasses(
			ContainerUtil.class,
			EventUtil.class,
			IntervalUtil.class,
			InventoryUtil.class,
			PeriodUtil.class,
			RecipeUtil.class,
			SignUtil.class,
			SmokeUtil.class,
			TimeUnit.class,
			TimeDiffUtil.class
		);
	}
	
	// -------------------------------------------- //
	// ENABLE
	// -------------------------------------------- //
	
	@Override
	public void onEnableInner()
	{
		// This is safe since all plugins using Persist should bukkit-depend this plugin.
		// Note this one must be before preEnable. dooh.
		// TODO: Create something like "deinit all" (perhaps a forloop) to readd this.
		// TODO: Test and ensure reload compat.
		// Coll.instances.clear();
		
		// Load Server Config
		ConfServer.get().load();
		
		// Setup IdUtil
		IdUtil.setup();
		
		// Setup RegistryType
		RegistryType.registerAll();
		
		MigratorUtil.addJsonRepresentation(ItemStack.class, DataItemStack.class);
		MigratorUtil.addJsonRepresentation(Inventory.class, null);
		MigratorUtil.setTargetVersion(Inventory.class, MigratorUtil.getTargetVersion(DataItemStack.class));
		
		// Activate
		this.activateAuto();

		// These must be activated after nms
		this.activate(

			// Writer,
			WriterItemStack.class,
			
			// Util
			PlayerUtil.class,
			BoardUtil.class
		);

		// Start the examine threads
		// Start AFTER initializing the MConf, because they rely on the MConf.
		if (ConfServer.localPollingEnabled) ModificationPollerLocal.get().start();
		ModificationPollerRemote.get().start();
		
		// Delete Files (at once and additionally after all plugins loaded)
		MassiveCoreTaskDeleteFiles.get().run();
		Bukkit.getScheduler().scheduleSyncDelayedTask(this, MassiveCoreTaskDeleteFiles.get());
	}

	@Override
	public List<Class<?>> getClassesActiveColls()
	{
		List<Class<?>> ret = this.getClassesActive(null, Coll.class);

		return ret;
	}
	
	@Override
	public List<Class<?>> getClassesActiveNms()
	{
		List<Class<?>> ret = super.getClassesActiveNms();
		
		ret.remove(NmsBasics.class);
		ret.add(0, NmsBasics.class);
		
		return ret;
	}
	
	@Override
	public List<Class<?>> getClassesActiveMixins()
	{
		List<Class<?>> ret = super.getClassesActiveMixins();

		ret.remove(MixinEvent.class);
		ret.add(0, MixinEvent.class);

		return ret;
	}
	
	// -------------------------------------------- //
	// DISABLE
	// -------------------------------------------- //
	
	@Override
	public void onDisable()
	{
		super.onDisable();
		ModificationPollerLocal.get().interrupt();
		ModificationPollerRemote.get().interrupt();
		
		MassiveCoreTaskDeleteFiles.get().run();
		IdUtil.saveCachefileDatas();
	}

}

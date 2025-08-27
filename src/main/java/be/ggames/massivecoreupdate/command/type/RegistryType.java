package be.ggames.massivecoreupdate.command.type;

import be.ggames.massivecoreupdate.collections.BackstringSet;
import be.ggames.massivecoreupdate.collections.ExceptionSet;
import be.ggames.massivecoreupdate.collections.MassiveList;
import be.ggames.massivecoreupdate.collections.MassiveMap;
import be.ggames.massivecoreupdate.collections.WorldExceptionSet;
import be.ggames.massivecoreupdate.command.editor.annotation.EditorType;
import be.ggames.massivecoreupdate.command.editor.annotation.EditorTypeInner;
import be.ggames.massivecoreupdate.command.type.combined.TypeDataBannerPattern;
import be.ggames.massivecoreupdate.command.type.combined.TypeDataPotionEffect;
import be.ggames.massivecoreupdate.command.type.combined.TypeEntry;
import be.ggames.massivecoreupdate.command.type.combined.TypePotionEffectWrap;
import be.ggames.massivecoreupdate.command.type.combined.TypeSoundEffect;
import be.ggames.massivecoreupdate.command.type.container.TypeBackstringSet;
import be.ggames.massivecoreupdate.command.type.container.TypeExceptionSet;
import be.ggames.massivecoreupdate.command.type.container.TypeList;
import be.ggames.massivecoreupdate.command.type.container.TypeMap;
import be.ggames.massivecoreupdate.command.type.container.TypeSet;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeBiome;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeChatColor;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeDamageModifier;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeDifficulty;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeDyeColor;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeEntityType;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeEnvironment;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeEventPriority;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeFireworkEffectType;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeGameMode;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeHorseColor;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeHorseStyle;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeHorseVariant;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeLlamaColor;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeMaterial;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeOcelotType;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeParticleEffect;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeRabbitType;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeSkeletonType;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeSound;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeSpawnReason;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeParrotVariant;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeVillagerProfession;
import be.ggames.massivecoreupdate.command.type.enumeration.TypeWorldType;
import be.ggames.massivecoreupdate.command.type.primitive.TypeBooleanTrue;
import be.ggames.massivecoreupdate.command.type.primitive.TypeByte;
import be.ggames.massivecoreupdate.command.type.primitive.TypeDouble;
import be.ggames.massivecoreupdate.command.type.primitive.TypeFloat;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.command.type.primitive.TypeLong;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.command.type.sender.TypePlayer;
import be.ggames.massivecoreupdate.command.type.sender.TypeSender;
import be.ggames.massivecoreupdate.command.type.store.TypeAspect;
import be.ggames.massivecoreupdate.command.type.store.TypeMultiverse;
import be.ggames.massivecoreupdate.util.ReflectionUtil;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class RegistryType
{
	// -------------------------------------------- //
	// REGISTRY
	// -------------------------------------------- //
	
	private static final Map<Class<?>, Type<?>> registry = new MassiveMap<>();
	
	public static <T> void register(Class<T> clazz, Type<? super T> type)
	{
		if (clazz == null) throw new NullPointerException("clazz");
		if (type == null) throw new NullPointerException("type");
		registry.put(clazz, type);
	}
	
	public static <T> void register(Type<T> type)
	{
		if (type == null) throw new NullPointerException("type");
		register(type.getClazz(), type);
	}
	
	@SuppressWarnings("unchecked")
	public static <T> Type<? super T> unregister(Class<T> clazz)
	{
		if (clazz == null) throw new NullPointerException("clazz");
		return (Type<T>) registry.remove(clazz);
	}
	
	public static boolean isRegistered(Class<?> clazz)
	{
		if (clazz == null) throw new NullPointerException("clazz");
		return registry.containsKey(clazz);
	}
	
	// -------------------------------------------- //
	// GET TYPE
	// -------------------------------------------- //
	
	public static Type<?> getType(Field field, java.lang.reflect.Type fieldType, boolean strictThrow)
	{
		if (field != null)
		{
			try
			{
				EditorType annotationType = ReflectionUtil.getAnnotation(field, EditorType.class);
				if (annotationType != null)
				{
					Class<?> typeClass = annotationType.value();
					Type<?> type = ReflectionUtil.getSingletonInstance(typeClass);
					return type;
				}
			}
			catch (Throwable t)
			{
				// This has to do with backwards compatibility (Usually 1.7).
				// The annotations may trigger creation of type class instances.
				// Those type classes may refer to Bukkit classes not present.
				// This issue was first encountered for TypeDataItemStack. 
			}
			
			if (fieldType == null)
			{
				fieldType = field.getGenericType();
			}
		}
		
		if (fieldType != null)
		{
			if (fieldType instanceof ParameterizedType)
			{
				Class<?> fieldClass = field == null ? null : field.getType();
				List<Type<?>> innerTypes;
				
				if (ReflectionUtil.isRawTypeAssignableFromAny(BackstringSet.class, fieldType, fieldClass))
				{
					innerTypes = getInnerTypes(field, fieldType, 1);
					return TypeBackstringSet.get((Type<? extends Enum>)innerTypes.get(0));
				}
				
				if (ReflectionUtil.isRawTypeAssignableFromAny(List.class, fieldType, fieldClass))
				{
					innerTypes = getInnerTypes(field, fieldType, 1);
					return TypeList.get(innerTypes.get(0));
				}
				
				if (ReflectionUtil.isRawTypeAssignableFromAny(Set.class, fieldType, fieldClass))
				{
					innerTypes = getInnerTypes(field, fieldType, 1);
					return TypeSet.get(innerTypes.get(0));
				}
				
				if (ReflectionUtil.isRawTypeAssignableFromAny(Map.Entry.class, fieldType, fieldClass))
				{
					innerTypes = getInnerTypes(field, fieldType, 2);
					return TypeEntry.get(innerTypes.get(0), innerTypes.get(1));
				}
				
				if (ReflectionUtil.isRawTypeAssignableFromAny(Map.class, fieldType, fieldClass))
				{
					innerTypes = getInnerTypes(field, fieldType, 2);
					return TypeMap.get(innerTypes.get(0), innerTypes.get(1));
				}
				
				if (strictThrow) throw new IllegalArgumentException("Unhandled ParameterizedType: " + fieldType);
				return null;
			}
			
			if (fieldType instanceof Class)
			{
				Type<?> type = registry.get(fieldType);
				if (strictThrow && type == null) throw new IllegalStateException(fieldType + " is not registered.");
				return type;
			}
			
			throw new IllegalArgumentException("Neither ParameterizedType nor Class: " + fieldType);
		}
		
		throw new IllegalArgumentException("No Information Supplied");
	}
	
	public static Type<?> getType(Field field, boolean strictThrow)
	{
		return getType(field, null, strictThrow);
	}
	
	public static Type<?> getType(java.lang.reflect.Type fieldType, boolean strictThrow)
	{
		return getType(null, fieldType, strictThrow);
	}
	
	public static Type<?> getType(Field field)
	{
		return getType(field, true);
	}
	
	public static Type<?> getType(java.lang.reflect.Type fieldType)
	{
		return getType(fieldType, true);
	}
	
	// -------------------------------------------- //
	// GET INNER TYPES
	// -------------------------------------------- //
	
	public static List<Type<?>> getInnerTypes(Field field, java.lang.reflect.Type fieldType, int amountRequired)
	{
		// Annotation
		if (field != null)
		{
			try
			{
				EditorTypeInner annotation = ReflectionUtil.getAnnotation(field, EditorTypeInner.class);
				if (annotation != null)
				{
					// Create
					List<Type<?>> ret = new MassiveList<>();
					
					// Fill
					Class<?>[] innerTypeClasses = annotation.value();
					for (Class<?> innerTypeClass : innerTypeClasses)
					{
						Type<?> innerType = ReflectionUtil.getSingletonInstance(innerTypeClass);
						ret.add(innerType);
					}
					
					// Return
					return ret;
				}
			}
			catch (Throwable t)
			{
				// This has to do with backwards compatibility (Usually 1.7).
				// The annotations may trigger creation of type class instances.
				// Those type classes may refer to Bukkit classes not present.
				// This issue was first encountered for TypeDataItemStack. 
			}
			
			if (fieldType == null)
			{
				fieldType = field.getGenericType();
			}
		}
		
		// Reflection
		if (fieldType != null)
		{
			if (fieldType instanceof ParameterizedType)
			{
				// Create
				List<Type<?>> ret = new MassiveList<>();
				
				// Fill
				ParameterizedType parameterizedType = (ParameterizedType)fieldType;
				int count = 0;
				for (java.lang.reflect.Type actualTypeArgument : parameterizedType.getActualTypeArguments())
				{
					boolean strictThrow = (amountRequired < 0 || count < amountRequired);
					Type<?> innerType = getType(actualTypeArgument, strictThrow);
					ret.add(innerType);
					count++;
				}
				
				// Return
				return ret;
			}
			
			throw new IllegalArgumentException("Not ParameterizedType: " + fieldType);
		}
		
		throw new IllegalArgumentException("Failure");
	}
	
	// -------------------------------------------- //
	// DEFAULTS
	// -------------------------------------------- //
	// NOTE: As of 2016-05-17 about 15% of all servers are still using 1.7.x.
	// With this in mind there are some try catch clauses.
	// We catch NoClassDefFoundError and silently move along on those servers.
	
	public static void registerAll()
	{
		// Primitive
		register(Boolean.TYPE, TypeBooleanTrue.get());
		register(Boolean.class, TypeBooleanTrue.get());
		
		register(Byte.TYPE, TypeByte.get());
		register(Byte.class, TypeByte.get());
		
		register(Double.TYPE, TypeDouble.get());
		register(Double.class, TypeDouble.get());
		
		register(Float.TYPE, TypeFloat.get());
		register(Float.class, TypeFloat.get());
		
		register(Integer.TYPE, TypeInteger.get());
		register(Integer.class, TypeInteger.get());
		
		register(Long.TYPE, TypeLong.get());
		register(Long.class, TypeLong.get());
		
		register(TypeString.get());
		
		// Enum
		register(TypeBiome.get());
		register(TypeChatColor.get());
		register(TypeDifficulty.get());
		register(TypeDyeColor.get());
		register(TypeEntityType.get());
		register(TypeEnvironment.get());
		register(TypeEventPriority.get());
		register(TypeFireworkEffectType.get());
		register(TypeGameMode.get());
		register(TypeHorseColor.get());
		register(TypeHorseStyle.get());
		register(TypeHorseVariant.get());
		register(TypeMaterial.get());
		register(TypeOcelotType.get());
		register(TypeParticleEffect.get());
		register(TypeSpawnReason.get());
		
		// 1.7 Compat
		try
		{
			register(TypeRabbitType.get());
		}
		catch (Throwable t)
		{
			
		}
		
		try
		{
			register(TypeDamageModifier.get());
		}
		catch (Throwable t)
		{
			
		}
		
		try
		{
			register(TypeLlamaColor.get());
		}
		catch (Throwable t)
		{
			
		}
		
		try
		{
			register(TypeParrotVariant.get());
		}
		catch (Throwable t)
		{
		
		}
		
		register(TypeSkeletonType.get());
		register(TypeSound.get());
		register(TypeVillagerProfession.get());
		register(TypeWorldType.get());
		
		// Bukkit
		register(TypeDestination.get());
		register(TypeItemStack.get());
		
		register(TypeDataBannerPattern.get());
		register(TypeDataPotionEffect.get());
		register(TypeDataFireworkEffect.get());
		register(TypeDataItemStack.get());
		
		register(TypePermission.get());
		register(TypePotionEffectType.get());
		register(TypePS.get());
		register(TypeWorld.get());
		register(TypePotionEffectWrap.get());
		register(TypeSoundEffect.get());
		
		// Sender
		register(TypePlayer.get());
		register(TypeSender.get());
		
		// Store
		register(TypeAspect.get());
		register(TypeMultiverse.get());
		
		// Collection
		register(ExceptionSet.class, TypeExceptionSet.get());
		register(WorldExceptionSet.class, TypeExceptionSet.get());
	}
	
}

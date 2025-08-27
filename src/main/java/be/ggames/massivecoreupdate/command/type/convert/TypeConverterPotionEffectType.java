package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.TypePotionEffectType;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.item.ConverterFromPotionEffectType;
import be.ggames.massivecoreupdate.item.ConverterToPotionEffectType;
import org.bukkit.potion.PotionEffectType;

public class TypeConverterPotionEffectType extends TypeConverter<PotionEffectType, Integer> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterPotionEffectType i = new TypeConverterPotionEffectType();
	public static TypeConverterPotionEffectType get() { return i; }
	
	public TypeConverterPotionEffectType()
	{
		super(TypePotionEffectType.get(), TypeInteger.get(), ConverterFromPotionEffectType.get(), ConverterToPotionEffectType.get());
	}

}

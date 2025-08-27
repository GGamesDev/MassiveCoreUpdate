package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.enumeration.TypeFireworkEffectType;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.item.ConverterFromFireworkEffectType;
import be.ggames.massivecoreupdate.item.ConverterToFireworkEffectType;
import org.bukkit.FireworkEffect.Type;

public class TypeConverterFireworkEffectType extends TypeConverter<Type, String> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterFireworkEffectType i = new TypeConverterFireworkEffectType();
	public static TypeConverterFireworkEffectType get() { return i; }
	
	public TypeConverterFireworkEffectType()
	{
		super(TypeFireworkEffectType.get(), TypeString.get(), ConverterFromFireworkEffectType.get(), ConverterToFireworkEffectType.get());
	}

}

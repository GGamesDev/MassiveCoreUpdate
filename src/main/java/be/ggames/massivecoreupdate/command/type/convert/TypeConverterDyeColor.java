package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.enumeration.TypeDyeColor;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.item.ConverterFromDyeColor;
import be.ggames.massivecoreupdate.item.ConverterToDyeColor;
import org.bukkit.DyeColor;

public class TypeConverterDyeColor extends TypeConverter<DyeColor, Integer> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterDyeColor i = new TypeConverterDyeColor();
	public static TypeConverterDyeColor get() { return i; }
	
	public TypeConverterDyeColor()
	{
		super(TypeDyeColor.get(), TypeInteger.get(), ConverterFromDyeColor.get(), ConverterToDyeColor.get());
	}
	
}

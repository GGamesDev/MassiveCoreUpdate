package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.TypeColor;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.item.ConverterFromColor;
import be.ggames.massivecoreupdate.item.ConverterToColor;
import org.bukkit.Color;

public class TypeConverterColor extends TypeConverter<Color, Integer> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterColor i = new TypeConverterColor();
	public static TypeConverterColor get() { return i; }
	
	public TypeConverterColor()
	{
		super(TypeColor.get(), TypeInteger.get(), ConverterFromColor.get(), ConverterToColor.get());
	}
	
}

package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.Type;
import be.ggames.massivecoreupdate.command.type.enumeration.TypePatternType;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.item.Converter;
import be.ggames.massivecoreupdate.item.ConverterFromBannerPatternType;
import be.ggames.massivecoreupdate.item.ConverterToBannerPatternType;

// Minecraft 1.7 Compatibility
public class TypeConverterBannerPatternType<A> extends TypeConverter<A, String> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterBannerPatternType<?> i = null;
	@SuppressWarnings("unchecked")
	public static <T> TypeConverterBannerPatternType<T> get()
	{
		if (i == null) i = new TypeConverterBannerPatternType<>(TypePatternType.get(), ConverterFromBannerPatternType.get(), ConverterToBannerPatternType.get());
		return (TypeConverterBannerPatternType<T>) i;
	}
	
	public TypeConverterBannerPatternType(Type<A> typeA, Converter<A, String> a2b, Converter<String, A> b2a)
	{
		super(typeA, TypeString.get(), a2b, b2a);
	}

}

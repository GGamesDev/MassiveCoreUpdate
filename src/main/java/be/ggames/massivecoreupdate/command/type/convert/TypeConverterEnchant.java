package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.TypeEnchantment;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.item.ConverterFromEnchant;
import be.ggames.massivecoreupdate.item.ConverterToEnchant;
import org.bukkit.enchantments.Enchantment;

public class TypeConverterEnchant extends TypeConverter<Enchantment, Integer> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterEnchant i = new TypeConverterEnchant();
	public static TypeConverterEnchant get() { return i; }
	
	public TypeConverterEnchant()
	{
		super(TypeEnchantment.get(), TypeInteger.get(), ConverterFromEnchant.get(), ConverterToEnchant.get());
	}
	
}

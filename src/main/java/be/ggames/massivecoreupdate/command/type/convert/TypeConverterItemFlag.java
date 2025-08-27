package be.ggames.massivecoreupdate.command.type.convert;

import be.ggames.massivecoreupdate.command.type.enumeration.TypeItemFlag;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.item.ConverterFromItemFlag;
import be.ggames.massivecoreupdate.item.ConverterToItemFlag;
import org.bukkit.inventory.ItemFlag;

public class TypeConverterItemFlag extends TypeConverter<ItemFlag, String> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeConverterItemFlag i = new TypeConverterItemFlag();
	public static TypeConverterItemFlag get() { return i; }
	
	public TypeConverterItemFlag()
	{
		super(TypeItemFlag.get(), TypeString.get(), ConverterFromItemFlag.get(), ConverterToItemFlag.get());
	}

}

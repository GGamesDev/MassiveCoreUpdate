package be.ggames.massivecoreupdate.command.type.store;

import be.ggames.massivecoreupdate.MassiveCorePerm;
import be.ggames.massivecoreupdate.Multiverse;
import be.ggames.massivecoreupdate.MultiverseColl;
import org.bukkit.command.CommandSender;

public class TypeMultiverse extends TypeEntity<Multiverse>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeMultiverse i = new TypeMultiverse();
	public static TypeMultiverse get() { return i; }
	public TypeMultiverse()
	{
		super(MultiverseColl.get());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //

	@Override
	public boolean canList(CommandSender sender)
	{
		return MassiveCorePerm.USYS_MULTIVERSE_LIST.has(sender, false);
	}

}

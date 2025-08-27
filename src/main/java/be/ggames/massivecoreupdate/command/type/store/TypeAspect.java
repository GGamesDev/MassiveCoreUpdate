package be.ggames.massivecoreupdate.command.type.store;

import be.ggames.massivecoreupdate.Aspect;
import be.ggames.massivecoreupdate.AspectColl;
import be.ggames.massivecoreupdate.MassiveCorePerm;
import org.bukkit.command.CommandSender;

public class TypeAspect extends TypeEntity<Aspect>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeAspect i = new TypeAspect();
	public static TypeAspect get() { return i; }
	public TypeAspect()
	{
		super(AspectColl.get());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public boolean canList(CommandSender sender)
	{
		return MassiveCorePerm.USYS_ASPECT_LIST.has(sender, false);
	}
	
}

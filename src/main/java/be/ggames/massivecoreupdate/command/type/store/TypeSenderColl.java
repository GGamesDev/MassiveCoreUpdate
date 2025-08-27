package be.ggames.massivecoreupdate.command.type.store;

import be.ggames.massivecoreupdate.command.type.TypeAbstractChoice;
import be.ggames.massivecoreupdate.store.Coll;
import be.ggames.massivecoreupdate.store.SenderColl;

import java.util.Collection;

public class TypeSenderColl extends TypeAbstractChoice<SenderColl<?>>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeSenderColl i = new TypeSenderColl();
	public static TypeSenderColl get() { return i; }
	public TypeSenderColl() { super(Coll.class); }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //

	@Override
	public Collection<SenderColl<?>> getAll()
	{
		return SenderColl.getSenderInstances();
	}
	
}

package be.ggames.massivecoreupdate.command.type.store;

import be.ggames.massivecoreupdate.command.type.TypeTransformer;
import be.ggames.massivecoreupdate.command.type.primitive.TypeStringId;
import be.ggames.massivecoreupdate.store.Entity;
import org.bukkit.command.CommandSender;

public class TypeEntityId<I extends Entity<I>> extends TypeTransformer<I, String>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	public TypeEntityId(TypeEntity<I> typeInner)
	{
		super(typeInner, TypeStringId.get());
	}

	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public String innerToOuter(I inner, CommandSender sender)
	{
		if (inner == null) return null;
		return inner.getId();
	}

	@Override
	public I outerToInner(String outer)
	{
		if (outer == null) return null;
		TypeEntity<I> typeEntity = (TypeEntity<I>)this.getInner();
		return typeEntity.getColl().get(outer, false);
	}

}

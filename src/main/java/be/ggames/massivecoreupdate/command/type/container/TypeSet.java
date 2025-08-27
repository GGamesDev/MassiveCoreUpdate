package be.ggames.massivecoreupdate.command.type.container;

import be.ggames.massivecoreupdate.collections.MassiveSet;
import be.ggames.massivecoreupdate.command.type.Type;

import java.util.Set;

public class TypeSet<E> extends TypeContainer<Set<E>, E>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //

	public static <E> TypeSet<E> get(Type<E> innerType)
	{
		return new TypeSet<>(innerType);
	}
	
	public TypeSet(Type<E> innerType)
	{
		super(Set.class, innerType);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //

	@Override
	public Set<E> createNewInstance()
	{
		return new MassiveSet<>();
	}

}

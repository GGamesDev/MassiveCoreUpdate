package be.ggames.massivecoreupdate.command.type.container;

import be.ggames.massivecoreupdate.collections.MassiveTreeSet;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.comparator.ComparatorCaseInsensitive;

public class TypeMassiveTreeSetInsensitive extends TypeContainer<MassiveTreeSet<String, ComparatorCaseInsensitive>, String>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static final TypeMassiveTreeSetInsensitive i = new TypeMassiveTreeSetInsensitive();
	public static TypeMassiveTreeSetInsensitive get() { return i; }
	public TypeMassiveTreeSetInsensitive()
	{
		super(MassiveTreeSet.class, TypeString.get());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //

	@Override
	public MassiveTreeSet<String, ComparatorCaseInsensitive> createNewInstance()
	{
		return new MassiveTreeSet<>(ComparatorCaseInsensitive.get());
	}

}

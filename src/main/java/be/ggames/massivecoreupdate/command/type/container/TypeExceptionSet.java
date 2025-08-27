package be.ggames.massivecoreupdate.command.type.container;

import be.ggames.massivecoreupdate.collections.ExceptionSet;
import be.ggames.massivecoreupdate.command.type.TypeReflection;

public class TypeExceptionSet extends TypeReflection<ExceptionSet> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeExceptionSet i = new TypeExceptionSet();
	public static TypeExceptionSet get() { return i; }
	public TypeExceptionSet()
	{
		super(ExceptionSet.class);
	}

}

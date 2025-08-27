package be.ggames.massivecoreupdate.command.editor;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.util.ContainerUtil;

public class CommandEditContainerClear<O, V> extends CommandEditContainerAbstract<O, V>
{	
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CommandEditContainerClear(EditSettings<O> settings, Property<O, V> property)
	{
		// Super	
		super(settings, property);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void alter(V container) throws MassiveException
	{
		// Apply
		ContainerUtil.clear(container);
	}
	
}

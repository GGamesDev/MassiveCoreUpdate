package be.ggames.massivecoreupdate.command.editor;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.util.ContainerUtil;

public class CommandEditContainerAdd<O, V> extends CommandEditContainerAbstract<O, V>
{	
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CommandEditContainerAdd(EditSettings<O> settings, Property<O, V> property)
	{
		// Super
		super(settings, property);
		
		// Aliases
		this.addAliases("put");
		
		// Parameters
		this.addParametersElement(true);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void alter(V container) throws MassiveException
	{
		// Args
		Object element = this.readElement();
		
		// Alter
		ContainerUtil.addElement(container, element);
	}	
	
}

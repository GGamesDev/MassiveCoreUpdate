package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.engine.EngineMassiveCoreVariable;

public class CmdMassiveCoreBufferSet extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreBufferSet()
	{
		// Parameters
		this.addParameter(TypeString.get(), "text", true).setDesc("the text to set your buffer to");
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		String string = this.readArg();
		
		EngineMassiveCoreVariable.setBuffer(sender, string);
		
		msg("<i>Buffer was Set");
	}
	
}

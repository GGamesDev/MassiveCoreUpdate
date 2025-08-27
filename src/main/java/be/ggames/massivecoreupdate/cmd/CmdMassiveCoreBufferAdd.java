package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.type.primitive.TypeString;
import be.ggames.massivecoreupdate.engine.EngineMassiveCoreVariable;

public class CmdMassiveCoreBufferAdd extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreBufferAdd()
	{
		// Parameters
		this.addParameter(TypeString.get(), "text", true).setDesc("the text to add to your buffer");
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		String string = this.readArg();
		
		String buffer = EngineMassiveCoreVariable.getBuffer(sender);
		buffer += string;
		EngineMassiveCoreVariable.setBuffer(sender, buffer);
		
		msg("<i>Buffer Add");
	}
	
}

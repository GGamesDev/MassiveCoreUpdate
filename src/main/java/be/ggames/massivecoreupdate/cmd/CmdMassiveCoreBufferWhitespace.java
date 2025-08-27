package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import be.ggames.massivecoreupdate.engine.EngineMassiveCoreVariable;
import be.ggames.massivecoreupdate.util.Txt;

public class CmdMassiveCoreBufferWhitespace extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreBufferWhitespace()
	{
		// Parameters
		this.addParameter(1, TypeInteger.get(), "times").setDesc("the amount of whitespace to add to your buffer");
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		int times = this.readArg();
		
		String string = Txt.repeat(" ", times);
		
		String buffer = EngineMassiveCoreVariable.getBuffer(sender);
		buffer += string;
		EngineMassiveCoreVariable.setBuffer(sender, buffer);
		
		msg("<i>Buffer Whitespace");
	}
	
}

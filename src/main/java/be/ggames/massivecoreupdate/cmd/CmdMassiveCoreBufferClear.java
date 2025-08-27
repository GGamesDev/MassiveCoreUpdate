package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.engine.EngineMassiveCoreVariable;

public class CmdMassiveCoreBufferClear extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform()
	{
		EngineMassiveCoreVariable.setBuffer(sender, "");
		
		msg("<i>Buffer Clear");
	}
	
}

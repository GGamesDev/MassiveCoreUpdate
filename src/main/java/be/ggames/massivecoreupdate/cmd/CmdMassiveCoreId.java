package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.ConfServer;

public class CmdMassiveCoreId extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform()
	{
		this.msg("<i>The id of this server is \"<h>%s<i>\".", ConfServer.serverid);
	}

}

package be.ggames.massivecoreupdate.mixin;

import be.ggames.massivecoreupdate.Log;

public class MixinLog extends Mixin
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static MixinLog d = new MixinLog();
	private static MixinLog i = d;
	public static MixinLog get() { return i; }
	
	// -------------------------------------------- //
	// SEND
	// -------------------------------------------- //
	
	public void send(Log log)
	{
		
	}

}

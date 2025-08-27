package be.ggames.massivecoreupdate.engine;

import be.ggames.massivecoreupdate.Engine;
import be.ggames.massivecoreupdate.store.Coll;

public class EngineMassiveCoreCollTick extends Engine
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static EngineMassiveCoreCollTick i = new EngineMassiveCoreCollTick();
	public static EngineMassiveCoreCollTick get() { return i; }
	public EngineMassiveCoreCollTick()
	{
		this.setPeriod(1L);
	}
	
	// -------------------------------------------- //
	// OVERRIDE: RUNNABLE
	// -------------------------------------------- //
	
	@Override
	public void run()
	{
		for (Coll<?> coll : Coll.getInstances())
		{
			coll.onTick();
		}
	}
	
}

package be.ggames.massivecoreupdate.mixin;

import be.ggames.massivecoreupdate.store.Coll;
import be.ggames.massivecoreupdate.store.Entity;

public class MixinModification extends Mixin
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static MixinModification d = new MixinModification();
	private static MixinModification i = d;
	public static MixinModification get() { return i; }
	
	// -------------------------------------------- //
	// METHODS
	// -------------------------------------------- //
	
	public void syncModification(Entity<?> entity)
	{
		this.syncModification(entity.getColl(), entity.getId());
	}
	
	public void syncModification(Coll<?> coll, String id)
	{
		// Nothing to do here
	}

}

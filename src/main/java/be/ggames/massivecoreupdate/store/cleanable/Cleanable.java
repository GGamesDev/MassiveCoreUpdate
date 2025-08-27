package be.ggames.massivecoreupdate.store.cleanable;

import be.ggames.massivecoreupdate.store.Coll;

// This interface only really makes sense for SenderEntity's
// But by using this conversion to non-senders should be easier when that is done
public interface Cleanable
{
	boolean shouldBeCleaned(long now);
	Coll<?> getColl();
	
	void preClean();
	void postClean();
}

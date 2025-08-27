package be.ggames.massivecoreupdate.store;

import java.util.Collection;

public interface SenderIdSource
{
	Collection<Collection<String>> getSenderIdCollections();
}

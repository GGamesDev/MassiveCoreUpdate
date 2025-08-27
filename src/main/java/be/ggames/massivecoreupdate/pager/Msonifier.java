package be.ggames.massivecoreupdate.pager;

import be.ggames.massivecoreupdate.mson.Mson;

public interface Msonifier<T>
{
	Mson toMson(T item, int index);
}

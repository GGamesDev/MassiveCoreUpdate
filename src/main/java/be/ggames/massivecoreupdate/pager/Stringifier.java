package be.ggames.massivecoreupdate.pager;

public interface Stringifier<T>
{
	String toString(T item, int index);
}

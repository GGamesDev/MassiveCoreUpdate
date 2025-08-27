package be.ggames.massivecoreupdate.teleport;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.ps.PS;

import java.io.Serializable;

public interface Destination extends Serializable
{
	PS getPs(Object watcherObject) throws MassiveException;
	boolean hasPs();
	String getMessagePsNull(Object watcherObject);
	
	String getDesc(Object watcherObject);
	void setDesc(String desc);
}

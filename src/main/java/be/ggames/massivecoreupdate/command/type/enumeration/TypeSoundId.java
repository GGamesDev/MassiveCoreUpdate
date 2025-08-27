package be.ggames.massivecoreupdate.command.type.enumeration;

import be.ggames.massivecoreupdate.command.type.TypeId;
import org.bukkit.Sound;

public class TypeSoundId extends TypeId<Sound>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeSoundId i = new TypeSoundId();
	public static TypeSoundId get() { return i; }
	public TypeSoundId()
	{
		super(TypeSound.get());
	}

}

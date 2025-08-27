package be.ggames.massivecoreupdate.command.type;

import be.ggames.massivecoreupdate.command.type.primitive.TypeObject;
import be.ggames.massivecoreupdate.item.DataFireworkEffect;

public class TypeDataFireworkEffect extends TypeObject<DataFireworkEffect>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeDataFireworkEffect i = new TypeDataFireworkEffect();
	public static TypeDataFireworkEffect get() { return i; }
	public TypeDataFireworkEffect()
	{
		super(DataFireworkEffect.class);
	}

}

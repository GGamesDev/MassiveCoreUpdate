package be.ggames.massivecoreupdate.command.type.combined;

import be.ggames.massivecoreupdate.item.DataPotionEffect;

public class TypeDataPotionEffect extends TypeCombined<DataPotionEffect>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeDataPotionEffect i = new TypeDataPotionEffect();
	public static TypeDataPotionEffect get() { return i; }
	public TypeDataPotionEffect()
	{
		super(DataPotionEffect.class);
	}

}

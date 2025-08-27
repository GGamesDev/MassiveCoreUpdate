package be.ggames.massivecoreupdate.command.type.combined;

import be.ggames.massivecoreupdate.PotionEffectWrap;

public class TypePotionEffectWrap extends TypeCombined<PotionEffectWrap>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypePotionEffectWrap i = new TypePotionEffectWrap();
	public static TypePotionEffectWrap get() { return i; }

	public TypePotionEffectWrap()
	{
		super(PotionEffectWrap.class);
	}
	
}

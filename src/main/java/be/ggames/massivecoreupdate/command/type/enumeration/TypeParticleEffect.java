package be.ggames.massivecoreupdate.command.type.enumeration;

import be.ggames.massivecoreupdate.particleeffect.ParticleEffect;

public class TypeParticleEffect extends TypeEnum<ParticleEffect>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeParticleEffect i = new TypeParticleEffect();
	public static TypeParticleEffect get() { return i; }
	public TypeParticleEffect()
	{
		super(ParticleEffect.class);
	}

}

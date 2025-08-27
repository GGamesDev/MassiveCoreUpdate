package be.ggames.massivecoreupdate.command.type;

import be.ggames.massivecoreupdate.command.type.enumeration.TypeMaterial;
import be.ggames.massivecoreupdate.command.type.primitive.TypeInteger;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;

@SuppressWarnings("deprecation")
public class TypeMaterialId extends TypeTransformer<Material, Integer> 
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeMaterialId i = new TypeMaterialId();
	public static TypeMaterialId get() { return i; }
	
	public TypeMaterialId()
	{
		super(TypeMaterial.get(), TypeInteger.get());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	

	@Override
	public Integer innerToOuter(Material inner, CommandSender sender)
	{
		if (inner == null) return null;
		return inner.getId();
	}

	@Override
	public Material outerToInner(Integer outer)
	{
		if (outer == null) return null;
		return Material.getMaterial(outer);
	}
	
}

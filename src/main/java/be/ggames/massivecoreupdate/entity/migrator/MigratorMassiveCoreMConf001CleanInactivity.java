package be.ggames.massivecoreupdate.entity.migrator;

import be.ggames.massivecoreupdate.MassiveCoreMConf;
import be.ggames.massivecoreupdate.store.migrator.MigratorFieldRename;
import be.ggames.massivecoreupdate.store.migrator.MigratorRoot;

public class MigratorMassiveCoreMConf001CleanInactivity extends MigratorRoot
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static MigratorMassiveCoreMConf001CleanInactivity i = new MigratorMassiveCoreMConf001CleanInactivity();
	public static MigratorMassiveCoreMConf001CleanInactivity get() { return i; }
	private MigratorMassiveCoreMConf001CleanInactivity()
	{
		super(MassiveCoreMConf.class);
		this.addInnerMigrator(MigratorFieldRename.get("playercleanPeriodMillis", "cleanTaskPeriodMillis"));
		this.addInnerMigrator(MigratorFieldRename.get("playercleanOffsetMillis", "cleanTaskOffsetMillis"));
		this.addInnerMigrator(MigratorFieldRename.get("playercleanLastMillis", "cleanTaskLastMillis"));
	}
	
}

package openmods.mixins;

import net.minecraftforge.fml.common.Loader;

public enum Mods {
	MINECRAFT("minecraft"),
	NOTHIRIUM("nothirium"),
	CELERITAS("celeritas"),
	LITTLETILES("littletiles")
	;

	private final String modId;
	private boolean loaded;
	private boolean initialized;

	Mods(String modId) {
		this.modId = modId;
	}

	public String modId() {
		return modId;
	}

	public boolean loaded() {
		if (!initialized) {
			initialized = true;
			loaded = Loader.isModLoaded(modId);
		}
		return loaded;
	}
}

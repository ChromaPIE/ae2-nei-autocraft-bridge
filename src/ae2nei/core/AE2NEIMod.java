package ae2nei.core;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import ae2nei.bridge.BridgeNetwork;
import cpw.mods.fml.common.network.NetworkCheckHandler;
import cpw.mods.fml.relauncher.Side;
import java.util.Map;

@Mod(
    modid = "ae2neiautocraftbridge",
    name = "AE2 NEI AutoCraft Bridge",
    version = AE2NEIMod.VERSION,
    dependencies = "after:NotEnoughItems;after:appliedenergistics2"
)
public class AE2NEIMod {
    static final String VERSION = "1.1.8";

    @NetworkCheckHandler
    public boolean compatible(Map<String, String> remote, Side side) {
        return VERSION.equals(remote.get("ae2neiautocraftbridge"));
    }

    @Mod.EventHandler
    public void init(FMLPreInitializationEvent event) {
        BridgeNetwork.init();
        System.out.println("[AE2-NEI-Bridge] Version " + VERSION + " initialized (server-confirmed crafting).");
    }
}

package app.com.mod.hello;
import net.minecraft.Util;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import org.jetbrains.annotations.NotNull;

@Mod("hellomod")
@Mod.EventBusSubscriber
public class hello {
    @SubscribeEvent
    public static void playerjoinworld(PlayerEvent.@NotNull PlayerLoggedInEvent event){
        Player player = event.getPlayer();
        Level level =   player.level;
        player.sendMessage(new TextComponent("Hello,"+player.getDisplayName().getString()+".From"+(level.isClientSide()?"CLIENT":"SERVER"+".")), Util.NIL_UUID);
    }
}

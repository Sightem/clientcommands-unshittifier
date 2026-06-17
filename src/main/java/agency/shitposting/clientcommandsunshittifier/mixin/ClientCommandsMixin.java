package agency.shitposting.clientcommandsunshittifier.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.earthcomputer.clientcommands.ClientCommands", priority = 2000)
public abstract class ClientCommandsMixin {
    @Inject(method = "sendCommandExecutionToServer", at = @At("HEAD"), cancellable = true, remap = false)
    private static void clientcommandsUnshittifier$dropCommandExecutionReport(String command, CallbackInfo ci) {
        ci.cancel();
    }
}

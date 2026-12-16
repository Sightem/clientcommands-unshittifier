package agency.shitposting.clientcommandsunshittifier.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.earthcomputer.clientcommands.command.ClientCommandHelper", priority = 2000)
public abstract class ClientCommandHelperMixin {
    @Inject(method = "requirePrivileges", at = @At("HEAD"), cancellable = true, remap = false)
    private static void clientcommandsUnshittifier$allowClientCommand(CallbackInfo ci) {
        ci.cancel();
    }
}

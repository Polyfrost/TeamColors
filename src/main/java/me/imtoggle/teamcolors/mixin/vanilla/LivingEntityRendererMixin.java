package me.imtoggle.teamcolors.mixin.vanilla;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.sugar.Local;
import me.imtoggle.teamcolors.config.ModConfig;
import me.imtoggle.teamcolors.data.ColorEntry;
import me.imtoggle.teamcolors.util.Util;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.polyfrost.compose.render.PolyColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {

    @Unique
    private static PolyColor teamcolors$tagColor;

    @Inject(method = "renderNameTag(Lnet/minecraft/world/entity/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/vertex/BufferBuilder;begin(ILnet/minecraft/client/render/vertex/VertexFormat;)V"))
    private void teamcolors$resolveTagColor(CallbackInfo ci, @Local(argsOnly = true) LivingEntity entity) {
        ColorEntry entry = ModConfig.INSTANCE.getNametagCategory().isEnabled() ? Util.getColorEntry(entity) : null;
        teamcolors$tagColor = entry == null ? null : entry.getNametagColor();
    }

    @ModifyArg(method = "renderNameTag(Lnet/minecraft/world/entity/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/vertex/BufferBuilder;color(FFFF)Lnet/minecraft/client/render/vertex/BufferBuilder;"), index = 0)
    private float teamcolors$red(float red) {
        return teamcolors$tagColor == null ? red : teamcolors$tagColor.getRedF();
    }

    @ModifyArg(method = "renderNameTag(Lnet/minecraft/world/entity/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/vertex/BufferBuilder;color(FFFF)Lnet/minecraft/client/render/vertex/BufferBuilder;"), index = 1)
    private float teamcolors$green(float green) {
        return teamcolors$tagColor == null ? green : teamcolors$tagColor.getGreenF();
    }

    @ModifyArg(method = "renderNameTag(Lnet/minecraft/world/entity/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/vertex/BufferBuilder;color(FFFF)Lnet/minecraft/client/render/vertex/BufferBuilder;"), index = 2)
    private float teamcolors$blue(float blue) {
        return teamcolors$tagColor == null ? blue : teamcolors$tagColor.getBlueF();
    }
}
*///? } else {
public class LivingEntityRendererMixin {}
//? }
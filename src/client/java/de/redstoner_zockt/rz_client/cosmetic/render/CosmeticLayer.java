package de.redstoner_zockt.rz_client.cosmetic.render;

import com.mojang.blaze3d.vertex.PoseStack;
import de.redstoner_zockt.rz_client.cosmetic.Cosmetic;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

import java.util.function.Function;
import java.util.function.Predicate;

public class CosmeticLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final Cosmetic cosmetic;
    private final Predicate<AvatarRenderState> visibleFor;

    public CosmeticLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent,
                         Cosmetic cosmetic, Predicate<AvatarRenderState> visibleFor) {
        super(parent);
        this.cosmetic = cosmetic;
        this.visibleFor = visibleFor;
    }

    private static ModelPart partOf(PlayerModel m, String name) {
        return switch (name) {
            case "head" -> m.head;
            case "body" -> m.body;
            case "right_arm" -> m.rightArm;
            case "left_arm" -> m.leftArm;
            case "right_leg" -> m.rightLeg;
            case "left_leg" -> m.leftLeg;
            default -> null;
        };
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight,
                       AvatarRenderState state, float yRot, float xRot) {
        if (state.isInvisible || !visibleFor.test(state)) return;

        cosmetic.getModels().forEach((partName, model) -> {
            ModelPart anchor = partOf(getParentModel(), partName);
            if (anchor == null) return;

            poseStack.pushPose();
            anchor.translateAndRotate(poseStack); // Uhr am Arm bewegt sich mit dem Arm
            collector.submitModel(model, state, poseStack,
                    RenderTypes.entityCutoutNoCull(cosmetic.getTexture()),
                    packedLight, OverlayTexture.NO_OVERLAY, 0, null);
            poseStack.popPose();
        });
    }
}
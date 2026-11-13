package de.redstoner_zockt.rz_client.feture.cosmetic.model;

import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class CosmeticJsonModel extends Model<AvatarRenderState> {
    public CosmeticJsonModel(ModelPart root) {
        super(root, RenderTypes::entityCutoutNoCull);
    }
}
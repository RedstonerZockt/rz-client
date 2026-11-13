package de.redstoner_zockt.rz_client.feture.cosmetic;

import de.redstoner_zockt.rz_client.feture.cosmetic.model.CosmeticJsonModelLoader;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.util.Idable;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

import java.util.Map;

public class Cosmetic implements Idable {
    private Identifier texture;
    private Identifier modelPath;
    private Map<String, Model<AvatarRenderState>> models;
    private Model<? super AvatarRenderState> model;

    public Cosmetic(Identifier id) {
        this.texture = Identifier.fromNamespaceAndPath(id.getNamespace(), "cosmetics/" + id.getPath() + "/texture.png");
        this.modelPath = Identifier.fromNamespaceAndPath(id.getNamespace(), "cosmetics/" + id.getPath() + "/model.json");
    }

    public Identifier getTexture() {
        return texture;
    }

    public Map<String, Model<AvatarRenderState>> getModels() {
        if (models == null) {
            models = CosmeticJsonModelLoader.load(modelPath);
        }
        return models;
    }

    public void clearModel() {
        models = null;
    }

    @Override
    public Identifier getId() {
        return RegisteredObjects.getIdentifier(RegisteredObjects.COSMETICS, this);
    }
}
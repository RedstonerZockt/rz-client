package de.redstoner_zockt.rz_client.cosmetic;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.cosmetic.model.CosmeticJsonModelLoader;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

import java.util.Map;

public class Cosmetic {
    private final Identifier texture;
    private final Identifier modelPath;
    private Map<String, Model<AvatarRenderState>> models;
    private final String id;
    private Model<? super AvatarRenderState> model;

    public Cosmetic(String id) {
        this.id = id;
        this.texture = Identifier.fromNamespaceAndPath(RZClient.MOD_ID, "cosmetics/textures/" + id + ".png");
        this.modelPath = Identifier.fromNamespaceAndPath(RZClient.MOD_ID, "cosmetics/models/" + id + ".json");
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

    public String getId() {
        return id;
    }
}
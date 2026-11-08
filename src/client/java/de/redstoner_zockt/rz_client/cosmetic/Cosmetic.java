package de.redstoner_zockt.rz_client.cosmetic;

import de.redstoner_zockt.rz_client.cosmetic.model.CosmeticJsonModelLoader;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

import java.util.Map;

public class Cosmetic {
    private Identifier texture;
    private Identifier modelPath;
    private Map<String, Model<AvatarRenderState>> models;
    private final String id;
    private String modId;
    private boolean setModIdUsed;
    private Model<? super AvatarRenderState> model;

    public Cosmetic(String id) {
        setModIdUsed = false;
        this.id = id;
        this.modId = Identifier.DEFAULT_NAMESPACE;
        this.texture = Identifier.fromNamespaceAndPath(modId, "cosmetics/textures/" + id + ".png");
        this.modelPath = Identifier.fromNamespaceAndPath(modId, "cosmetics/models/" + id + ".json");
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

    public void setModId(String modId) {
        if (setModIdUsed) {
            return;
        }
        setModIdUsed = true;
        this.modId = modId;
        this.texture = Identifier.fromNamespaceAndPath(modId, "cosmetics/" + id + "/texture.png");
        this.modelPath = Identifier.fromNamespaceAndPath(modId, "cosmetics/" + id + "/model.json");
    }

    public void clearModel() {
        models = null;
    }

    public String getId() {
        return id;
    }
}
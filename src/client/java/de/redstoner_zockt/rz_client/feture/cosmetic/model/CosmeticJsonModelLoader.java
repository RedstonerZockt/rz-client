package de.redstoner_zockt.rz_client.feture.cosmetic.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public final class CosmeticJsonModelLoader {

    public static Map<String, Model<AvatarRenderState>> load(Identifier file) {
        try {
            ResourceManager rm = Minecraft.getInstance().getResourceManager();
            Resource res = rm.getResourceOrThrow(file);
            try (BufferedReader reader = res.openAsReader()) {
                return parse(JsonParser.parseReader(reader).getAsJsonObject());
            }
        } catch (IOException e) {
            throw new RuntimeException("could not load model: " + file, e);
        }
    }

    private static Map<String, Model<AvatarRenderState>> parse(JsonObject json) {
        int texW = json.get("texture_width").getAsInt();
        int texH = json.get("texture_height").getAsInt();

        Map<String, MeshDefinition> meshes = new HashMap<>();

        for (JsonElement el : json.getAsJsonArray("cubes")) {
            JsonObject c = el.getAsJsonObject();
            String part = c.get("part").getAsString();

            float[] o = floats(c, "origin", 0, 0, 0);
            float[] s = floats(c, "size", 1, 1, 1);
            float[] uv = floats(c, "uv", 0, 0);
            float[] p = floats(c, "pivot", 0, 0, 0);
            float[] rot = floats(c, "rotation", 0, 0, 0);
            float inflate = c.has("inflate") ? c.get("inflate").getAsFloat() : 0f;
            boolean mirror = c.has("mirror") && c.get("mirror").getAsBoolean();

            MeshDefinition mesh = meshes.computeIfAbsent(part, k -> new MeshDefinition());
            mesh.getRoot().addOrReplaceChild(
                    c.get("name").getAsString() + "_" + mesh.getRoot().getChildren().size(),
                    CubeListBuilder.create()
                            .texOffs((int) uv[0], (int) uv[1])
                            .mirror(mirror)
                            .addBox(o[0], o[1], o[2], s[0], s[1], s[2], new CubeDeformation(inflate)),
                    PartPose.offsetAndRotation(p[0], p[1], p[2],
                            (float) Math.toRadians(rot[0]),
                            (float) Math.toRadians(rot[1]),
                            (float) Math.toRadians(rot[2])));
        }

        Map<String, Model<AvatarRenderState>> result = new HashMap<>();
        meshes.forEach((part, mesh) ->
                result.put(part, new CosmeticJsonModel(LayerDefinition.create(mesh, texW, texH).bakeRoot())));
        return result;
    }

    private static float[] floats(JsonObject o, String key, float... def) {
        if (!o.has(key)) return def;
        JsonArray a = o.getAsJsonArray(key);
        float[] out = new float[a.size()];
        for (int i = 0; i < out.length; i++) out[i] = a.get(i).getAsFloat();
        return out;
    }
}
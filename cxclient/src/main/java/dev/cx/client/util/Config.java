package dev.cx.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import dev.cx.client.CxClient;
import dev.cx.client.module.Module;
import dev.cx.client.module.NumberSetting;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("cxclient.json");
    }

    public static void save() {
        if (CxClient.modules == null) return;
        try {
            JsonObject root = new JsonObject();
            for (Module m : CxClient.modules.all()) {
                JsonObject mo = new JsonObject();
                mo.addProperty("enabled", m.isEnabled());
                JsonObject so = new JsonObject();
                for (NumberSetting s : m.settings) so.addProperty(s.name, s.get());
                mo.add("settings", so);
                root.add(m.name, mo);
            }
            Files.writeString(file(), GSON.toJson(root));
        } catch (Exception ignored) {}
    }

    public static void load() {
        try {
            Path f = file();
            if (!Files.exists(f)) return;
            JsonObject root = GSON.fromJson(Files.readString(f), JsonObject.class);
            if (root == null) return;
            for (Module m : CxClient.modules.all()) {
                if (!root.has(m.name)) continue;
                JsonObject mo = root.getAsJsonObject(m.name);
                if (mo.has("enabled")) m.loadEnabled(mo.get("enabled").getAsBoolean());
                if (mo.has("settings")) {
                    JsonObject so = mo.getAsJsonObject("settings");
                    for (NumberSetting s : m.settings) if (so.has(s.name)) s.set(so.get(s.name).getAsDouble());
                }
            }
        } catch (Exception ignored) {}
    }
}

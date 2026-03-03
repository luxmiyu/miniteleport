package dev.luxmiyu.miniteleport;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {

    public int maxHomes = 3;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("MiniTeleport.json");

    private static Config INSTANCE;

    public static void load() {
        try {
            if (Files.notExists(CONFIG_PATH)) {
                INSTANCE = new Config();
                save();
                return;
            }

            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                INSTANCE = GSON.fromJson(reader, Config.class);
            }

            if (INSTANCE == null) {
                INSTANCE = new Config();
            }

        } catch (IOException e) {
            e.printStackTrace();
            INSTANCE = new Config();
        }
    }

    public static void save() {
        try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
            GSON.toJson(INSTANCE, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Config get() {
        if (INSTANCE == null) {
            load();
        }
        return INSTANCE;
    }
}
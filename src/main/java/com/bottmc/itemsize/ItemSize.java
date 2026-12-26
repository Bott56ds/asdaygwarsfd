package com.bottmc.itemsize;

import com.bottmc.itemsize.SizeScreen;
import com.mojang.blaze3d.platform.InputConstants;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

public class ItemSize
implements ClientModInitializer {
    public static float apple = 1.0f;
    public static float totem = 1.0f;
    public static float pop = 1.0f;
    public static float pearl = 1.0f;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("itemsize.properties");

    public void onInitializeClient() {
        ItemSize.load();
        KeyMapping.Category category = KeyMapping.Category.register((Identifier)Identifier.fromNamespaceAndPath((String)"itemsize", (String)"main"));
        KeyMapping open = KeyMappingHelper.registerKeyMapping((KeyMapping)new KeyMapping("key.itemsize.open", InputConstants.Type.KEYSYM, 78, category));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) {
                client.gui.setScreen((Screen)new SizeScreen());
            }
        });
    }

    private static void load() {
        Path old = FILE.resolveSibling("pearlsize.txt");
        try {
            if (Files.exists(old)) pearl = Math.clamp(Float.parseFloat(Files.readString(old).trim()), 0.0f, 3.0f);
        } catch (Exception ignored) {
        }
        if (!Files.exists(FILE, new LinkOption[0])) {
            return;
        }
        try (InputStream in = Files.newInputStream(FILE, new OpenOption[0]);){
            Properties p = new Properties();
            p.load(in);
            apple = ItemSize.read(p, "apple", 1.0f);
            totem = ItemSize.read(p, "totem", 1.0f);
            pop = ItemSize.read(p, "pop", 2.0f);
            if (p.containsKey("pearl")) pearl = ItemSize.read(p, "pearl", 3.0f);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static float read(Properties p, String key, float max) {
        try {
            float v = Float.parseFloat(p.getProperty(key, "1"));
            return v >= 0.0f && v <= max ? v : 1.0f;
        }
        catch (NumberFormatException e) {
            return 1.0f;
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("apple", Float.toString(apple));
        p.setProperty("totem", Float.toString(totem));
        p.setProperty("pop", Float.toString(pop));
        p.setProperty("pearl", Float.toString(pearl));
        try (OutputStream out = Files.newOutputStream(FILE, new OpenOption[0]);){
            p.store(out, "Item Size");
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

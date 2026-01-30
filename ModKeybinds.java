package com.example.examplemod.client.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {

    public static final KeyMapping OPEN_CHARACTER =
            new KeyMapping(
                    "key.examplemod.character",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_C,
                    "key.categories.examplemod"
            );
}

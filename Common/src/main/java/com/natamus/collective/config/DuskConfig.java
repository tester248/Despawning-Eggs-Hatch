package com.natamus.collective.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public class DuskConfig {
    public static void init(String name, String modid, Class<?> configClass) {
        try {
            try {
                Class<?> c = Class.forName("com.natamus.collective_common_fabric.config.DuskConfig");
                java.lang.reflect.Method m = c.getMethod("init", String.class, String.class, Class.class);
                m.invoke(null, name, modid, configClass);
                return;
            } catch (ClassNotFoundException e) {
                // try forge
                Class<?> c = Class.forName("com.natamus.collective_common_forge.config.DuskConfig");
                java.lang.reflect.Method m = c.getMethod("init", String.class, String.class, Class.class);
                m.invoke(null, name, modid, configClass);
                return;
            }
        } catch (Throwable t) {
            // fallback no-op
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD, ElementType.TYPE})
    public @interface Entry {
        double min() default 0.0;
        double max() default 1.0;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD, ElementType.TYPE})
    public @interface Hidden {}

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.TYPE})
    public @interface Client {}

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.TYPE})
    public @interface Server {}

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD, ElementType.TYPE})
    public @interface Comment {
        String value() default "";
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD})
    public @interface EntryInfo {
        String tooltip() default "";
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.FIELD})
    public @interface ButtonEntry {}
    
    public static class DuskConfigScreen {
        public static net.minecraft.client.gui.screens.Screen getScreen(net.minecraft.client.gui.screens.Screen parent, String modid) {
            try {
                try {
                    Class<?> c = Class.forName("com.natamus.collective_common_fabric.config.DuskConfig$DuskConfigScreen");
                    java.lang.reflect.Method m = c.getMethod("getScreen", Class.forName("net.minecraft.client.gui.screens.Screen"), String.class);
                    Object ret = m.invoke(null, parent, modid);
                    return (net.minecraft.client.gui.screens.Screen)ret;
                } catch (ClassNotFoundException e) {
                    Class<?> c = Class.forName("com.natamus.collective_common_forge.config.DuskConfig$DuskConfigScreen");
                    java.lang.reflect.Method m = c.getMethod("getScreen", Class.forName("net.minecraft.client.gui.screens.Screen"), String.class);
                    Object ret = m.invoke(null, parent, modid);
                    return (net.minecraft.client.gui.screens.Screen)ret;
                }
            } catch (Throwable t) {
                return null;
            }
        }
    }

}


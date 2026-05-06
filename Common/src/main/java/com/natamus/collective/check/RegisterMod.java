package com.natamus.collective.check;

public class RegisterMod {
    public static void register(String name, String modid, String version, String acceptedVersions) {
        try {
            try {
                Class<?> c = Class.forName("com.natamus.collective_common_fabric.check.RegisterMod");
                java.lang.reflect.Method m = c.getMethod("register", String.class, String.class, String.class, String.class);
                m.invoke(null, name, modid, version, acceptedVersions);
                return;
            } catch (ClassNotFoundException e) {
                Class<?> c = Class.forName("com.natamus.collective_common_forge.check/RegisterMod".replace('/', '.'));
                java.lang.reflect.Method m = c.getMethod("register", String.class, String.class, String.class, String.class);
                m.invoke(null, name, modid, version, acceptedVersions);
                return;
            }
        } catch (Throwable t) {
            // ignore
        }
    }
}

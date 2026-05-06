package com.natamus.collective.check;

public class ShouldLoadCheck {
    public static boolean shouldLoad(String modid) {
        // Try known Collective 8.22 (and newer) locations, fall back to allowing load.
        String[] candidates = new String[] {
            "com.natamus.collective_common_fabric.check.ShouldLoadCheck",
            "com.natamus.collective_common_forge.check.ShouldLoadCheck",
            "com.natamus.collective_common_neoforge.check.ShouldLoadCheck",
            "com.natamus.collective.check.ShouldLoadCheck"
        };

        for (String classname : candidates) {
            try {
                Class<?> c = Class.forName(classname);
                try {
                    java.lang.reflect.Method m = c.getMethod("shouldLoad", String.class);
                    Object res = m.invoke(null, modid);
                    if (res instanceof Boolean) return (Boolean)res;
                } catch (NoSuchMethodException e) {
                    // try method with (String, String) signature used by some versions
                    try {
                        java.lang.reflect.Method m2 = c.getMethod("shouldLoad", String.class, String.class);
                        Object res2 = m2.invoke(null, modid, "");
                        if (res2 instanceof Boolean) return (Boolean)res2;
                    } catch (Exception ignored) {
                    }
                }
            } catch (ClassNotFoundException e) {
                // continue to next candidate
            } catch (Throwable t) {
                // If reflection fails unexpectedly, break and allow load to avoid hard crash.
                return true;
            }
        }

        // If nothing found, assume it's safe to load the mod.
        return true;
    }
}

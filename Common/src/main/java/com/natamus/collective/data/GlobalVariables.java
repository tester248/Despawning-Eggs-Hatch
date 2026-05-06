package com.natamus.collective.data;

public class GlobalVariables {
    public static java.util.Random random = initRandom();

    private static java.util.Random initRandom() {
        try {
            try {
                Class<?> c = Class.forName("com.natamus.collective_common_fabric.data.GlobalVariables");
                java.lang.reflect.Field f = c.getField("random");
                Object o = f.get(null);
                return (java.util.Random)o;
            } catch (ClassNotFoundException e) {
                Class<?> c = Class.forName("com.natamus.collective_common_forge.data.GlobalVariables");
                java.lang.reflect.Field f = c.getField("random");
                Object o = f.get(null);
                return (java.util.Random)o;
            }
        } catch (Throwable t) {
            return new java.util.Random();
        }
    }
}

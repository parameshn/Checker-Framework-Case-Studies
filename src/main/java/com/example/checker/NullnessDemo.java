package com.example.checker;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

class NullnessDemo {

    private @Nullable String cachedValue;

    private @NonNull String name;

    public NullnessDemo(@NonNull String name) {
        this.name = name;
        this.cachedValue = null;
    }

    public static int brokenGetLength(@Nullable String str) {
        return str.length(); //error
    }

    public static int fixedGetLength(@Nullable String str) {
        if (str == null) {
            return 0;
        }

        return str.length();
    }

    public static int requireNonNull(@NonNull String str) {
        return str.length();
    }

    @EnsuresNonNull("cachedValue")
    public void intializeCache() {
        if (cachedValue == null) {
            cachedValue = "initlialized";
        }
    }

    @RequiresNonNull("cachedValue")
    public void useCache() {
        System.out.println(cachedValue.toUpperCase());
    }

    public static void processUser(@Nullable String username) {
        if (username != null) {
            System.out.println(username.toUpperCase());
        } else {
            System.out.println("Hello,Guest");
        }
    }

    public static void main(String[] args) {
        System.out.println("Nullenss Demo");

        System.out.println("Fixed length (nul): " + fixedGetLength(null));
        System.out.println("Fixed length (\\test\\" + fixedGetLength("test"));
        System.out.println("Require non-null:" + requireNonNull("hello"));
        
        NullnessDemo demo = new NullnessDemo(("TestApp"));
        demo.intializeCache();
        demo.useCache();

        processUser("ALice");
        processUser(null);

        brokenGetLength(null);
    }


}
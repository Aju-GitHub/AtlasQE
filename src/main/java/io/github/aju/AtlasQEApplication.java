package io.github.aju;

import io.github.aju.config.ConfigLoader;

public class AtlasQEApplication {

    public static void main(String[] args) {

        System.out.println("=== AtlasQE Configuration ===");

        System.out.println("Environment : " + ConfigLoader.get("environment"));
        System.out.println("Browser     : " + ConfigLoader.get("browser"));
        System.out.println("Headless    : " + ConfigLoader.get("headless"));
        System.out.println("Base URL    : " + ConfigLoader.get("base.url"));
        System.out.println("Timeout     : " + ConfigLoader.get("timeout"));
    }
}
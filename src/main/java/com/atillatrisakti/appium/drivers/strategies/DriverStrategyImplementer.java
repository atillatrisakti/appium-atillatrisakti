package com.atillatrisakti.appium.drivers.strategies;

public class DriverStrategyImplementer {

    public DriverStrategy chooseStrategy(String strategy) {
        return switch (strategy.toLowerCase()) {
            case "android" -> new AndroidManager();
            case "ios" -> new IOSManager();
            default -> throw new IllegalArgumentException("Unsupported strategy: " + strategy);
        };
    }

}

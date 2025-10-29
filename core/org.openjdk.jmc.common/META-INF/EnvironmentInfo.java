/*
 * Copyright (c) 2025, OpenJDK Mission Control
 * All rights reserved. Use is subject to license terms.
 *
 * Licensed under the Universal Permissive License v1.0
 * as shown at http://oss.oracle.com/licenses/upl
 */
package org.openjdk.jmc.common.util;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.Properties;

/**
 * Utility class for retrieving and printing runtime environment information.
 * <p>
 * This can be used when diagnosing environment-related issues in Mission Control,
 * for example when imported into Eclipse, run under Docker, or executed in CI.
 */
public final class EnvironmentInfo {

    private EnvironmentInfo() {
        // Static utility class
    }

    /**
     * Prints a formatted summary of JVM and OS environment information.
     */
    public static void printSummary() {
        System.out.println(getSummary());
    }

    /**
     * Returns a formatted string containing Java and OS environment details.
     */
    public static String getSummary() {
        Properties props = System.getProperties();
        OperatingSystemMXBean os = ManagementFactory.getOperatingSystemMXBean();
        StringBuilder sb = new StringBuilder();
        sb.append("==== Mission Control Environment ====\n");
        sb.append(String.format("Java Version   : %s%n", props.getProperty("java.version")));
        sb.append(String.format("Java Vendor    : %s%n", props.getProperty("java.vendor")));
        sb.append(String.format("Java Home      : %s%n", props.getProperty("java.home")));
        sb.append(String.format("OS Name        : %s%n", os.getName()));
        sb.append(String.format("OS Arch        : %s%n", os.getArch()));
        sb.append(String.format("OS Version     : %s%n", os.getVersion()));
        sb.append(String.format("Available CPUs : %d%n", os.getAvailableProcessors()));
        sb.append("=====================================\n");
        return sb.toString();
    }

    /**
     * Returns a compact, one-line summary suitable for logging.
     */
    public static String getCompactSummary() {
        Properties props = System.getProperties();
        OperatingSystemMXBean os = ManagementFactory.getOperatingSystemMXBean();
        return String.format(
                "Java %s (%s) on %s %s [%s] with %d CPUs",
                props.getProperty("java.version"),
                props.getProperty("java.vendor"),
                os.getName(),
                os.getVersion(),
                os.getArch(),
                os.getAvailableProcessors()
        );
    }
}

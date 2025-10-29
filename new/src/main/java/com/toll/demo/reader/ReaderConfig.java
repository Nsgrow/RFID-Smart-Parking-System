
package com.toll.demo.reader;

import org.springframework.context.annotation.Configuration;

@Configuration
public class ReaderConfig {
    public static final String READER_IP = "192.168.1.117"; // change
    public static final int READER_PORT = 9090; // check manual; common is 8160 or 5084
    public static final int CONNECT_TIMEOUT_MS = 2000;

    // Inventory options (SDK dependent)
    public static final boolean ENABLE_HEARTBEAT = true;
}

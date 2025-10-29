package com.toll.demo.reader;

import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.clou.uhf.G3Lib.CLReader;
import com.clou.uhf.G3Lib.ClouInterface.IAsynchronousMessage;
import com.clou.uhf.G3Lib.Enumeration.eReadType;
import com.clou.uhf.G3Lib.Protocol.Tag_Model;
import com.clou.uhf.G3Lib.Tag6C;

@Component
public class ReaderSdkClient {

    private static final Logger log = LoggerFactory.getLogger(ReaderSdkClient.class);

    private final AtomicBoolean connected = new AtomicBoolean(false);
    private final AtomicBoolean reading = new AtomicBoolean(false);

    private final String endpoint;
    private final IAsynchronousMessage callback;

    public ReaderSdkClient() {
        this.endpoint = ReaderConfig.READER_IP + ":" + ReaderConfig.READER_PORT;

        // Callback for handling tag read events
        this.callback = new IAsynchronousMessage() {
            @Override
            public void OutPutTags(Tag_Model tag_model) {
                log.info("🎯 Tag detected: {}", tag_model._EPC);
            }

            @Override
            public void OutPutTagsOver() {
                log.info("✅ Tag reading completed.");
            }

            @Override
            public void GPIControlMsg(int gpi, int state, int src) {}

            @Override
            public void PortConnecting(String info) {
                log.info("🔌 Connecting: {}", info);
            }

            @Override
            public void PortClosing(String info) {
                log.info("🔴 Connection closed: {}", info);
            }

            @Override
            public void WriteDebugMsg(String msg) {
                log.debug("Debug: {}", msg);
            }

            @Override
            public void WriteLog(String msg) {
                log.info("Log: {}", msg);
            }
        };
    }

    /** Connect to actual reader device */
    public void connect() {
        try {
            log.info("🔌 Trying to connect to RFID Reader at {}", endpoint);
            boolean success = CLReader.CreateTcpConn(endpoint, callback);

            if (success) {
                connected.set(true);
                log.info("✅ Successfully connected to reader: {}", endpoint);
            } else {
                connected.set(false);
                log.error("❌ Device not connected — Check IP, port, or cable connection.");
            }

        } catch (Exception e) {
            connected.set(false);
            log.error("❌ Failed to connect to reader: {}", e.getMessage());
        }
    }

    public boolean isConnected() {
        return connected.get();
    }

    /** Start reading EPC tags */
    public void startInventory() {
        if (!connected.get()) {
            log.warn("⚠️ Cannot start inventory — Reader not connected!");
            return;
        }
        Tag6C.GetEPC_TID_UserData(endpoint, 1, eReadType.Inventory, 0, 32);
        reading.set(true);
        log.info("📡 Inventory started...");
    }

    /** Read single tag synchronously (if available) */
    public String readTag() {
        if (!connected.get()) {
            log.warn("⚠️ Reader not connected — Cannot read tag.");
            return null;
        }

        // Note: actual reading comes via callback
        log.info("Waiting for tag via callback...");
        return null;
    }

    /** Disconnect from reader */
    public void disconnect() {
        if (!connected.get()) {
            log.info("🔴 Reader not connected — nothing to disconnect.");
            return;
        }
        CLReader.CloseConn(endpoint);
        connected.set(false);
        log.info("❌ Disconnected from {}", endpoint);
    }
}
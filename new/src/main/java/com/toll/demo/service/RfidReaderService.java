package com.toll.demo.service;

import com.toll.demo.reader.ReaderSdkClient;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class RfidReaderService {

    private final ReaderSdkClient readerSdkClient;

    public RfidReaderService(ReaderSdkClient readerSdkClient) {
        this.readerSdkClient = readerSdkClient;
    }

    @PostConstruct
    public void init() {
        System.out.println("🔌 Attempting connection to RFID Reader...");
        readerSdkClient.connect();

        if (readerSdkClient.isConnected()) {
            System.out.println("✅ Reader connected successfully.");
        } else {
            System.out.println("❌ Device not connected. Please check reader connection or network settings.");
        }
    }

    public void readTag() {
        if (readerSdkClient.isConnected()) {
            readerSdkClient.startInventory();
        } else {
            System.out.println("⚠️ Cannot read tag — Reader not connected.");
        }
    }
}
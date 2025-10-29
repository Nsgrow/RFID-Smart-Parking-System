package com.toll.demo.controller;

import com.toll.demo.reader.ReaderSdkClient;
import com.toll.demo.repository.ReaderDetailsRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class ReaderController {

    private final ReaderDetailsRepository repository;
    private final ReaderSdkClient readerSdkClient;

    public ReaderController(ReaderDetailsRepository repository, ReaderSdkClient readerSdkClient) {
        this.repository = repository;
        this.readerSdkClient = readerSdkClient;
    }

    // Redirect home → /reader
    @GetMapping("/")
    public String home() {
        return "redirect:/reader";
    }

    // Main reader page
    @GetMapping("/reader")
    public String viewAll(Model model) {
        model.addAttribute("tags", repository.findAll());
        return "reader";
    }

    // AJAX endpoint for connection + last tag status
    @ResponseBody
    @GetMapping("/status")
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("connected", readerSdkClient.isConnected());
        status.put("lastTag", readerSdkClient.readTag());
        return status;
    }
}
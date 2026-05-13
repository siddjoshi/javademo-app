package com.example.legacy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.RuntimeMXBean;
import java.sql.Connection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthCheckController {

    @Autowired
    private DataSource dataSource;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<String, Object>();
        health.put("status", "UP");
        health.put("timestamp", new Date());

        // Database check
        Map<String, Object> dbHealth = new HashMap<String, Object>();
        try {
            Connection conn = dataSource.getConnection();
            dbHealth.put("status", "UP");
            dbHealth.put("database", conn.getMetaData().getDatabaseProductName());
            dbHealth.put("url", conn.getMetaData().getURL());
            conn.close();
        } catch (Exception e) {
            dbHealth.put("status", "DOWN");
            dbHealth.put("error", e.getMessage());
            health.put("status", "DOWN");
        }
        health.put("database", dbHealth);

        // JVM info
        Map<String, Object> jvmHealth = new HashMap<String, Object>();
        RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
        jvmHealth.put("javaVersion", System.getProperty("java.version"));
        jvmHealth.put("javaVendor", System.getProperty("java.vendor"));
        jvmHealth.put("uptimeMs", Long.valueOf(runtimeBean.getUptime()));

        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        Map<String, Object> memory = new HashMap<String, Object>();
        memory.put("heapUsed", Long.valueOf(memoryBean.getHeapMemoryUsage().getUsed()));
        memory.put("heapMax", Long.valueOf(memoryBean.getHeapMemoryUsage().getMax()));
        memory.put("heapCommitted", Long.valueOf(memoryBean.getHeapMemoryUsage().getCommitted()));
        memory.put("nonHeapUsed", Long.valueOf(memoryBean.getNonHeapMemoryUsage().getUsed()));
        jvmHealth.put("memory", memory);

        jvmHealth.put("availableProcessors", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        health.put("jvm", jvmHealth);

        // Application info
        Map<String, Object> appInfo = new HashMap<String, Object>();
        appInfo.put("name", "Legacy Employee Application");
        appInfo.put("version", "1.0.0-SNAPSHOT");
        appInfo.put("springBootVersion", "2.7.18");
        appInfo.put("javaTarget", "1.8");
        health.put("application", appInfo);

        HttpStatus status = "UP".equals(health.get("status")) ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE;
        return new ResponseEntity<Map<String, Object>>(health, status);
    }

    @RequestMapping(value = "/ping", method = RequestMethod.GET)
    public ResponseEntity<Map<String, String>> ping() {
        Map<String, String> response = new HashMap<String, String>();
        response.put("status", "pong");
        response.put("timestamp", new Date().toString());
        return new ResponseEntity<Map<String, String>>(response, HttpStatus.OK);
    }
}

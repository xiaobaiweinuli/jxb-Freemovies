package com.uc.signhook;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class StatusHolder {
    private static final StatusHolder INSTANCE = new StatusHolder();
    private final AtomicInteger callCount = new AtomicInteger(0);
    private final AtomicInteger errorCount = new AtomicInteger(0);
    private final AtomicReference<String> lastPlain = new AtomicReference<>("");
    private final AtomicReference<String> lastSign = new AtomicReference<>("");
    private final AtomicReference<String> lastError = new AtomicReference<>("");
    private final AtomicReference<String> startTime = new AtomicReference<>("");
    private volatile boolean ready = false;
    private volatile int port = 0;

    private StatusHolder() {
    }

    public static StatusHolder getInstance() {
        return INSTANCE;
    }

    public void markReady() {
        this.ready = true;
        if (this.startTime.get().isEmpty()) {
            this.startTime.set(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));
        }
    }

    public void setPort(int i) {
        this.port = i;
    }

    public void recordSign(String str, String str2) {
        this.callCount.incrementAndGet();
        this.lastPlain.set(truncate(str, 200));
        this.lastSign.set(truncate(str2, 200));
    }

    public void recordError(String str) {
        this.errorCount.incrementAndGet();
        AtomicReference<String> atomicReference = this.lastError;
        if (str == null) {
            str = "";
        }
        atomicReference.set(truncate(str, 500));
    }

    public int getCallCount() {
        return this.callCount.get();
    }

    public int getErrorCount() {
        return this.errorCount.get();
    }

    public String getLastPlain() {
        return this.lastPlain.get();
    }

    public String getLastSign() {
        return this.lastSign.get();
    }

    public String getLastError() {
        return this.lastError.get();
    }

    public String getStartTime() {
        return this.startTime.get();
    }

    public boolean isReady() {
        return this.ready;
    }

    public int getPort() {
        return this.port;
    }

    private static String truncate(String str, int i) {
        if (str == null) {
            return "";
        }
        return str.length() > i ? str.substring(0, i) + "..." : str;
    }
}

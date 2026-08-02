package com.uc.signhook;

import de.robv.android.xposed.XposedBridge;
import fi.iki.elonen.NanoHTTPD;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SignHttpServer extends NanoHTTPD {
    private static final int DEFAULT_PORT = 17890;
    private static final int MAX_PORT_RETRY = 10;
    private static final String TAG = "UCSignHook";
    private static volatile SignHttpServer instance;

    public static synchronized void startServer() {
        synchronized (SignHttpServer.class) {
            if (instance != null) {
                return;
            }
            int i = DEFAULT_PORT;
            Throwable th = null;
            for (int i2 = 0; i2 < MAX_PORT_RETRY; i2++) {
                try {
                    SignHttpServer signHttpServer = new SignHttpServer(i);
                    signHttpServer.start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
                    instance = signHttpServer;
                    StatusHolder.getInstance().setPort(i);
                    XposedBridge.log("UCSignHook: HTTP server started on 0.0.0.0:" + i);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    XposedBridge.log("UCSignHook: port " + i + " failed: " + safeMsg(th));
                    i++;
                }
            }
            XposedBridge.log("UCSignHook: failed to start HTTP after retries: " + safeMsg(th));
            StatusHolder.getInstance().recordError("server start: " + safeMsg(th));
        }
    }

    private SignHttpServer(int i) {
        super("0.0.0.0", i);
    }

    @Override // fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        String uri = iHTTPSession.getUri();
        String name = iHTTPSession.getMethod().name();
        try {
            if ("GET".equals(name) && ("/".equals(uri) || uri.isEmpty())) {
                StatusHolder statusHolder = StatusHolder.getInstance();
                return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json", "{\"ok\":true,\"hooked\":" + statusHolder.isReady() + ",\"calls\":" + statusHolder.getCallCount() + ",\"errors\":" + statusHolder.getErrorCount() + ",\"port\":" + statusHolder.getPort() + "}");
            }
            if ("GET".equals(name) && ("/health".equals(uri) || "/ok".equals(uri))) {
                return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json", "{\"ok\":true}");
            }
            if ("GET".equals(name) && "/status".equals(uri)) {
                return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "text/html; charset=utf-8", StatusPage.render());
            }
            if ("POST".equals(name) && "/farm_sign".equals(uri)) {
                return handleFarmSign(iHTTPSession);
            }
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "application/json", "{\"ok\":false,\"error\":\"Not Found\"}");
        } catch (Throwable th) {
            XposedBridge.log("UCSignHook: serve error " + safeMsg(th));
            return newFixedLengthResponse(NanoHTTPD.Response.Status.INTERNAL_ERROR, "application/json", "{\"ok\":false,\"error\":\"" + jsonEscape(safeMsg(th)) + "\"}");
        }
    }

    private NanoHTTPD.Response handleFarmSign(NanoHTTPD.IHTTPSession iHTTPSession) {
        try {
            HashMap hashMap = new HashMap();
            iHTTPSession.parseBody(hashMap);
            String str = hashMap.get("postData");
            if (str == null) {
                str = "";
            }
            String extractPlain = extractPlain(str);
            if (extractPlain == null || extractPlain.isEmpty()) {
                return newFixedLengthResponse(NanoHTTPD.Response.Status.BAD_REQUEST, "application/json", "{\"ok\":false,\"error\":\"missing plain\"}");
            }
            try {
                String sign = SignHook.sign(extractPlain);
                StatusHolder.getInstance().recordSign(extractPlain, sign);
                return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json", "{\"ok\":true,\"sign\":\"" + jsonEscape(sign) + "\"}");
            } catch (Throwable th) {
                XposedBridge.log("UCSignHook: /farm_sign sign failed " + safeMsg(th));
                StatusHolder.getInstance().recordError("sign: " + safeMsg(th));
                return newFixedLengthResponse(NanoHTTPD.Response.Status.INTERNAL_ERROR, "application/json", "{\"ok\":false,\"error\":\"" + jsonEscape(safeMsg(th)) + "\"}");
            }
        } catch (Throwable th2) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.INTERNAL_ERROR, "application/json", "{\"ok\":false,\"error\":\"" + jsonEscape(safeMsg(th2)) + "\"}");
        }
    }

    private static String extractPlain(String str) {
        int indexOf;
        int indexOf2;
        int i;
        if (str == null || str.isEmpty() || (indexOf = str.indexOf("\"plain\"")) < 0 || (indexOf2 = str.indexOf(":", indexOf)) < 0) {
            return null;
        }
        do {
            indexOf2++;
            if (indexOf2 >= str.length()) {
                break;
            }
        } while (Character.isWhitespace(str.charAt(indexOf2)));
        if (indexOf2 < str.length() && str.charAt(indexOf2) == '\"') {
            int i2 = indexOf2 + 1;
            StringBuilder sb = new StringBuilder();
            while (i2 < str.length()) {
                char charAt = str.charAt(i2);
                if (charAt == '\\' && (i = i2 + 1) < str.length()) {
                    char charAt2 = str.charAt(i);
                    if (charAt2 == '\"') {
                        sb.append('\"');
                    } else if (charAt2 == '/') {
                        sb.append('/');
                    } else if (charAt2 == '\\') {
                        sb.append('\\');
                    } else if (charAt2 == 'b') {
                        sb.append('\b');
                    } else if (charAt2 == 'f') {
                        sb.append('\f');
                    } else if (charAt2 == 'n') {
                        sb.append('\n');
                    } else if (charAt2 == 'r') {
                        sb.append('\r');
                    } else if (charAt2 == 't') {
                        sb.append('\t');
                    } else if (charAt2 == 'u') {
                        if (i2 + 5 < str.length()) {
                            int i3 = i2 + 2;
                            i2 += 6;
                            try {
                                sb.append((char) Integer.parseInt(str.substring(i3, i2), 16));
                            } catch (NumberFormatException unused) {
                            }
                        }
                    } else {
                        sb.append(charAt2);
                    }
                    i2 += 2;
                } else {
                    if (charAt == '\"') {
                        break;
                    }
                    sb.append(charAt);
                    i2++;
                }
            }
            return sb.toString();
        }
        return null;
    }

    private static String jsonEscape(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt != '\f') {
                if (charAt != '\r') {
                    if (charAt != '\"') {
                        if (charAt == '\\') {
                            sb.append("\\\\");
                        } else {
                            switch (charAt) {
                                case '\b':
                                    sb.append("\\b");
                                    break;
                                case '\t':
                                    sb.append("\\t");
                                    break;
                                case MAX_PORT_RETRY /* 10 */:
                                    sb.append("\\n");
                                    break;
                                default:
                                    if (charAt < ' ') {
                                        sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
                                        break;
                                    } else {
                                        sb.append(charAt);
                                        break;
                                    }
                            }
                        }
                    } else {
                        sb.append("\\\"");
                    }
                } else {
                    sb.append("\\r");
                }
            } else {
                sb.append("\\f");
            }
        }
        return sb.toString();
    }

    private static String safeMsg(Throwable th) {
        if (th == null) {
            return "";
        }
        String message = th.getMessage();
        return message == null ? th.getClass().getName() : message;
    }
}

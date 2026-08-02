package com.uc.signhook;

/* loaded from: classes.dex */
public class StatusPage {
    public static String render() {
        String str;
        String str2;
        StatusHolder statusHolder = StatusHolder.getInstance();
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html><html lang='zh-CN'><head><meta charset='utf-8'><meta http-equiv='refresh' content='5'><meta name='viewport' content='width=device-width,initial-scale=1'><title>UC Sign Hook</title><style>body{font-family:monospace;margin:0;padding:24px;background:#f5f5f5;}.card{background:#fff;padding:24px;border-radius:8px;box-shadow:0 2px 8px rgba(0,0,0,0.08);max-width:680px;margin:0 auto;}h1{margin:0 0 20px 0;font-size:18px;color:#333;border-bottom:1px solid #eee;padding-bottom:12px;}.row{display:flex;justify-content:space-between;align-items:flex-start;padding:8px 0;border-bottom:1px solid #f5f5f5;gap:16px;}.row:last-child{border:0;}.k{color:#888;min-width:96px;flex-shrink:0;}.v{color:#222;font-weight:bold;word-break:break-all;text-align:right;flex:1;}.ok{color:#27ae60;}.err{color:#e74c3c;}.muted{color:#999;font-size:12px;margin-top:16px;text-align:center;}</style></head><body><div class='card'><h1>UC Sign Hook 状态</h1>");
        if (statusHolder.isReady()) {
            str = "<span class='ok'>已 hook ✓</span>";
        } else {
            str = "<span class='err'>未 hook ✗</span>";
        }
        row(sb, "状态", str);
        row(sb, "启动时间", escape(statusHolder.getStartTime()));
        row(sb, "服务端口", statusHolder.getPort() > 0 ? String.valueOf(statusHolder.getPort()) : "未启动");
        row(sb, "调用次数", String.valueOf(statusHolder.getCallCount()));
        if (statusHolder.getErrorCount() > 0) {
            str2 = "<span class='err'>" + statusHolder.getErrorCount() + "</span>";
        } else {
            str2 = "0";
        }
        row(sb, "错误次数", str2);
        row(sb, "最近 plain", escape(statusHolder.getLastPlain()));
        row(sb, "最近 sign", escape(statusHolder.getLastSign()));
        if (!statusHolder.getLastError().isEmpty()) {
            row(sb, "最近错误", "<span class='err'>" + escape(statusHolder.getLastError()) + "</span>");
        }
        sb.append("<div class='muted'>(5 秒自动刷新)</div>");
        sb.append("</div></body></html>");
        return sb.toString();
    }

    private static void row(StringBuilder sb, String str, String str2) {
        sb.append("<div class='row'><span class='k'>").append(str).append("</span>");
        sb.append("<span class='v'>").append(str2).append("</span></div>");
    }

    private static String escape(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                sb.append("&quot;");
            } else if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else if (charAt == '\'') {
                sb.append("&#39;");
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}

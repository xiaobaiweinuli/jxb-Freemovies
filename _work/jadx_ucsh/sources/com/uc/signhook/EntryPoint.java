package com.uc.signhook;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/* loaded from: classes.dex */
public class EntryPoint implements IXposedHookLoadPackage {
    private static final String TAG = "UCSignHook";
    private static final String TARGET_PACKAGE = "com.ucmobile.lite";

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        if (TARGET_PACKAGE.equals(loadPackageParam.packageName)) {
            XposedBridge.log("UCSignHook: attached to " + loadPackageParam.packageName);
            try {
                SignHook.install(loadPackageParam);
            } catch (Throwable th) {
                XposedBridge.log("UCSignHook: SignHook.install failed");
                XposedBridge.log(th);
                StatusHolder.getInstance().recordError("install: " + th.getMessage());
            }
            try {
                SignHttpServer.startServer();
            } catch (Throwable th2) {
                XposedBridge.log("UCSignHook: SignHttpServer.start failed");
                XposedBridge.log(th2);
                StatusHolder.getInstance().recordError("server: " + th2.getMessage());
            }
        }
    }
}

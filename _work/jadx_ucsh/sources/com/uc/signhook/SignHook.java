package com.uc.signhook;

import android.app.Application;
import android.content.Context;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SignHook {
    private static final String DELEGATE_CLASS = "com.uc.base.net.unet.impl.UnetSecurityGuardCryptDelegate";
    private static final int SIGN_TYPE = 1001;
    private static final String TAG = "UCSignHook";
    private static volatile Context appContext = null;
    private static volatile Object delegateInstance = null;
    private static volatile boolean hookReady = false;

    private SignHook() {
    }

    public static void install(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        ClassLoader classLoader = loadPackageParam.classLoader;
        XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.uc.signhook.SignHook.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws Throwable {
                try {
                    Application application = (Application) methodHookParam.thisObject;
                    Context unused = SignHook.appContext = application.getApplicationContext();
                    XposedBridge.log("UCSignHook: got Context from " + application.getClass().getName());
                    SignHook.ensureDelegate();
                    boolean unused2 = SignHook.hookReady = true;
                    StatusHolder.getInstance().markReady();
                    XposedBridge.log("UCSignHook: hook ready");
                } catch (Throwable th) {
                    XposedBridge.log("UCSignHook: onCreate afterHook failed");
                    XposedBridge.log(th);
                    StatusHolder.getInstance().recordError("onCreate: " + SignHook.safeMsg(th));
                }
            }
        }});
        try {
            XposedBridge.log("UCSignHook: delegate class resolved at install: " + XposedHelpers.findClass(DELEGATE_CLASS, classLoader));
        } catch (Throwable unused) {
            XposedBridge.log("UCSignHook: delegate class not found at install (可能懒加载)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x004b, blocks: (B:12:0x0017, B:17:0x0030, B:18:0x0039, B:20:0x0046, B:28:0x0035), top: B:11:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String sign(java.lang.String r7) throws java.lang.Throwable {
        /*
            boolean r0 = com.uc.signhook.SignHook.hookReady
            if (r0 == 0) goto L8
            java.lang.Object r0 = com.uc.signhook.SignHook.delegateInstance
            if (r0 != 0) goto Lb
        L8:
            lazyInit()
        Lb:
            java.lang.Object r0 = com.uc.signhook.SignHook.delegateInstance
            if (r0 == 0) goto L96
            r0 = 0
            r1 = 0
            r2 = r0
        L12:
            r3 = 2
            if (r2 >= r3) goto L95
            java.lang.Object r1 = com.uc.signhook.SignHook.delegateInstance
            java.lang.Class r3 = r1.getClass()     // Catch: java.lang.Throwable -> L4b
            java.lang.reflect.Method r3 = findSignMethod(r3)     // Catch: java.lang.Throwable -> L4b
            java.lang.Class[] r4 = r3.getParameterTypes()     // Catch: java.lang.Throwable -> L4b
            r4 = r4[r0]     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r5 = java.lang.Short.TYPE     // Catch: java.lang.Throwable -> L4b
            r6 = 1001(0x3e9, float:1.403E-42)
            if (r4 == r5) goto L35
            java.lang.Class<java.lang.Short> r5 = java.lang.Short.class
            if (r4 != r5) goto L30
            goto L35
        L30:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L4b
            goto L39
        L35:
            java.lang.Short r4 = java.lang.Short.valueOf(r6)     // Catch: java.lang.Throwable -> L4b
        L39:
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7}     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r3 = r3.invoke(r1, r4)     // Catch: java.lang.Throwable -> L4b
            if (r3 != 0) goto L46
            java.lang.String r7 = ""
            goto L4a
        L46:
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> L4b
        L4a:
            return r7
        L4b:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "UCSignHook: sign failed retry="
            r4.<init>(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r5 = " "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = safeMsg(r3)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            de.robv.android.xposed.XposedBridge.log(r4)
            if (r2 != 0) goto L75
            java.lang.Class r1 = r1.getClass()
            dumpSignMethods(r1)
        L75:
            ensureDelegateForce()     // Catch: java.lang.Throwable -> L79
            goto L90
        L79:
            r1 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "UCSignHook: rebuild delegate failed: "
            r4.<init>(r5)
            java.lang.String r1 = safeMsg(r1)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r1 = r1.toString()
            de.robv.android.xposed.XposedBridge.log(r1)
        L90:
            int r2 = r2 + 1
            r1 = r3
            goto L12
        L95:
            throw r1
        L96:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "delegate not initialized (hook not ready)"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.signhook.SignHook.sign(java.lang.String):java.lang.String");
    }

    private static Method findSignMethod(Class<?> cls) throws NoSuchMethodException {
        NoSuchMethodException e = null;
        while (cls != null && cls != Object.class) {
            try {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("sign", Short.TYPE, String.class);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (NoSuchMethodException unused) {
                    Method declaredMethod2 = cls.getDeclaredMethod("sign", Integer.TYPE, String.class);
                    declaredMethod2.setAccessible(true);
                    return declaredMethod2;
                }
            } catch (NoSuchMethodException e2) {
                e = e2;
                cls = cls.getSuperclass();
            }
        }
        if (e != null) {
            throw e;
        }
        throw new NoSuchMethodException("sign");
    }

    private static void dumpSignMethods(Class<?> cls) {
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().toLowerCase().contains("sign")) {
                    XposedBridge.log("UCSignHook: method " + method.toString());
                }
            }
            cls = cls.getSuperclass();
        }
    }

    public static boolean isReady() {
        return hookReady && delegateInstance != null;
    }

    private static synchronized void lazyInit() throws Throwable {
        synchronized (SignHook.class) {
            if (!hookReady || delegateInstance == null) {
                Application currentApplication = currentApplication();
                if (currentApplication == null) {
                    throw new IllegalStateException("currentApplication null");
                }
                appContext = currentApplication.getApplicationContext();
                ensureDelegate();
                hookReady = true;
                StatusHolder.getInstance().markReady();
                XposedBridge.log("UCSignHook: lazyInit ok");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void ensureDelegate() throws Throwable {
        Class<?> cls;
        synchronized (SignHook.class) {
            if (delegateInstance != null) {
                return;
            }
            if (appContext == null) {
                throw new IllegalStateException("appContext null");
            }
            try {
                cls = Class.forName(DELEGATE_CLASS, true, appContext.getClassLoader());
            } catch (ClassNotFoundException unused) {
                cls = Class.forName(DELEGATE_CLASS, true, Thread.currentThread().getContextClassLoader());
            }
            Object newInstance = cls.getConstructor(Context.class, String.class, String.class).newInstance(appContext, "", String.valueOf(SIGN_TYPE));
            delegateInstance = newInstance;
            XposedBridge.log("UCSignHook: delegate created: " + newInstance);
        }
    }

    private static synchronized void ensureDelegateForce() throws Throwable {
        synchronized (SignHook.class) {
            delegateInstance = null;
            ensureDelegate();
        }
    }

    private static Application currentApplication() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]);
            declaredMethod.setAccessible(true);
            return (Application) declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String safeMsg(Throwable th) {
        if (th == null) {
            return "";
        }
        String message = th.getMessage();
        return message == null ? th.getClass().getName() : message;
    }
}

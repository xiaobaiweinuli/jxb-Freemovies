package com.noah.adn.pangolin;

import android.content.Context;
import com.noah.baseutil.A;
import com.noah.baseutil.F;
import com.noah.baseutil.t;
import com.noah.common.ThreadManager;
import com.noah.sdk.util.o;
import java.io.File;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class k {
    public static final String b = "noah_ads/video_cache";
    public static final String c = "_";
    public static final int d = -1;
    public static final int e = 1;
    public static final int f = 2;
    public static final long g = 102400;
    public int a = -1;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ c c;

        public a(Context context, String str, c cVar) {
            this.a = context;
            this.b = str;
            this.c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.b(this.a, this.b, this.c);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements o {
        public final /* synthetic */ File a;
        public final /* synthetic */ File b;
        public final /* synthetic */ c c;

        public b(File file, File file2, c cVar) {
            this.a = file;
            this.b = file2;
            this.c = cVar;
        }

        public void a(boolean z) {
            if (z) {
                if (this.a.exists() && this.a.length() > k.g) {
                    this.a.renameTo(this.b);
                    k.this.a(this.c, this.b.getPath());
                } else {
                    this.a.delete();
                    k.this.a(this.c);
                    this.c.a(false, null);
                }
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface c {
        void a(boolean z, String str);
    }

    public void a(Context context, String str, c cVar) {
        ThreadManager.execute(new a(context, str, cVar));
    }

    public final void b(Context context, String str, c cVar) {
        if (F.b(str)) {
            a(cVar);
            return;
        }
        String a2 = t.a(str);
        if (F.b(a2)) {
            a(cVar);
            return;
        }
        StringBuilder append = new StringBuilder().append(context.getExternalCacheDir());
        String str2 = File.separator;
        File file = new File(append.append(str2).append(b).toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        File a3 = a(file, a2);
        if (a3 != null && a3.exists() && a3.length() >= g) {
            a(cVar, a3.getPath());
            return;
        }
        if (a3 != null && a3.exists()) {
            a3.delete();
        }
        File file2 = new File(file.getPath() + str2 + System.currentTimeMillis() + c + a2);
        File file3 = new File(file2.getPath() + ".temp");
        this.a = 1;
        com.noah.sdk.util.j.a(str, file3.getPath(), new b(file3, file2, cVar));
    }

    public final File a(File file, String str) {
        int indexOf;
        File file2 = null;
        if (!file.isDirectory()) {
            return null;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file3 : listFiles) {
                String name = file3.getName();
                if (!F.b(name) && (indexOf = name.indexOf(c)) > 0) {
                    long e2 = A.e(name.substring(0, indexOf));
                    if (e2 > 0) {
                        if (System.currentTimeMillis() - e2 > 1200000) {
                            file3.delete();
                        } else if (str.equals(name.substring(indexOf + 1, name.length()))) {
                            file2 = file3;
                        }
                    }
                }
            }
        }
        return file2;
    }

    public final void a(c cVar) {
        this.a = 2;
        cVar.a(false, null);
    }

    public final void a(c cVar, String str) {
        this.a = 2;
        cVar.a(true, str);
    }

    public int a() {
        return this.a;
    }
}

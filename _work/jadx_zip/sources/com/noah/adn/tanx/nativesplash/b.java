package com.noah.adn.tanx.nativesplash;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b {
    public int a;
    public String b;
    public boolean c;
    public int d;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static final class a {
        public String a;
        public boolean b;
        public int c;
        public int d = 5;

        public a a(boolean z) {
            this.b = z;
            return this;
        }

        public a b(int i) {
            this.c = i;
            return this;
        }

        public a a(String str) {
            this.a = str;
            return this;
        }

        public b a() {
            return new b(this);
        }

        public a a(int i) {
            this.d = i;
            return this;
        }
    }

    public b(a aVar) {
        this.a = aVar.c;
        this.c = aVar.b;
        this.b = aVar.a;
        this.d = aVar.d;
    }

    public int a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }
}

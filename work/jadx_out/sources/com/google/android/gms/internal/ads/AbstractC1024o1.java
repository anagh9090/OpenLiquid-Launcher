package com.google.android.gms.internal.ads;

import x0.C2223c;

/* renamed from: com.google.android.gms.internal.ads.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1024o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13329a;

    /* renamed from: b, reason: collision with root package name */
    public int f13330b;

    public static int h(int i6) {
        return (i6 >> 24) & 255;
    }

    public static String i(int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i6 >> 24) & 255));
        sb.append((char) ((i6 >> 16) & 255));
        sb.append((char) ((i6 >> 8) & 255));
        sb.append((char) (i6 & 255));
        return sb.toString();
    }

    public abstract void a(C2223c c2223c);

    public abstract void b(C2223c c2223c);

    public abstract void c(C2223c c2223c);

    public abstract void d(C2223c c2223c);

    public abstract void e(C2223c c2223c);

    public abstract W1.H f(C2223c c2223c);

    public boolean g(int i6) {
        if ((this.f13330b & i6) == i6) {
            return true;
        }
        return false;
    }

    public String toString() {
        switch (this.f13329a) {
            case 0:
                return i(this.f13330b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ AbstractC1024o1(int i6, int i7) {
        this.f13329a = i7;
        this.f13330b = i6;
    }
}

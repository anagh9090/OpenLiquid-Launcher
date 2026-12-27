package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.ce, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0519ce {

    /* renamed from: a, reason: collision with root package name */
    public static final C1306ud f11622a = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.ud, java.lang.Object] */
    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public abstract int a(Object obj);

    public abstract int b();

    public abstract int c();

    public abstract C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5);

    public abstract C0353Qd e(int i6, C0353Qd c0353Qd, long j6);

    public final boolean equals(Object obj) {
        int h6;
        if (this != obj) {
            if (obj instanceof AbstractC0519ce) {
                AbstractC0519ce abstractC0519ce = (AbstractC0519ce) obj;
                if (abstractC0519ce.c() == c() && abstractC0519ce.b() == b()) {
                    C0353Qd c0353Qd = new C0353Qd();
                    C0292Gd c0292Gd = new C0292Gd();
                    C0353Qd c0353Qd2 = new C0353Qd();
                    C0292Gd c0292Gd2 = new C0292Gd();
                    int i6 = 0;
                    while (true) {
                        if (i6 < c()) {
                            if (!e(i6, c0353Qd, 0L).equals(abstractC0519ce.e(i6, c0353Qd2, 0L))) {
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 0;
                            while (true) {
                                if (i7 < b()) {
                                    if (!d(i7, c0292Gd, true).equals(abstractC0519ce.d(i7, c0292Gd2, true))) {
                                        break;
                                    }
                                    i7++;
                                } else {
                                    int g = g(true);
                                    if (g == abstractC0519ce.g(true) && (h6 = h(true)) == abstractC0519ce.h(true)) {
                                        while (g != h6) {
                                            int j6 = j(g, 0, true);
                                            if (j6 == abstractC0519ce.j(g, 0, true)) {
                                                g = j6;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract Object f(int i6);

    public int g(boolean z5) {
        if (o()) {
            return -1;
        }
        return 0;
    }

    public int h(boolean z5) {
        if (o()) {
            return -1;
        }
        return c() - 1;
    }

    public final int hashCode() {
        int i6;
        C0353Qd c0353Qd = new C0353Qd();
        C0292Gd c0292Gd = new C0292Gd();
        int c6 = c() + 217;
        int i7 = 0;
        while (true) {
            i6 = c6 * 31;
            if (i7 >= c()) {
                break;
            }
            c6 = i6 + e(i7, c0353Qd, 0L).hashCode();
            i7++;
        }
        int b2 = b() + i6;
        for (int i8 = 0; i8 < b(); i8++) {
            b2 = (b2 * 31) + d(i8, c0292Gd, true).hashCode();
        }
        int g = g(true);
        while (g != -1) {
            b2 = (b2 * 31) + g;
            g = j(g, 0, true);
        }
        return b2;
    }

    public final int i(int i6, C0292Gd c0292Gd, C0353Qd c0353Qd, int i7, boolean z5) {
        int i8 = d(i6, c0292Gd, false).f8333c;
        if (e(i8, c0353Qd, 0L).f9849l == i6) {
            int j6 = j(i8, i7, z5);
            if (j6 == -1) {
                return -1;
            }
            return e(j6, c0353Qd, 0L).f9848k;
        }
        return i6 + 1;
    }

    public int j(int i6, int i7, boolean z5) {
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    if (i6 == h(z5)) {
                        return g(z5);
                    }
                    return i6 + 1;
                }
                throw new IllegalStateException();
            }
            return i6;
        }
        if (i6 == h(z5)) {
            return -1;
        }
        return i6 + 1;
    }

    public int k(int i6) {
        if (i6 == g(false)) {
            return -1;
        }
        return i6 - 1;
    }

    public final Pair l(C0353Qd c0353Qd, C0292Gd c0292Gd, int i6, long j6) {
        Pair m5 = m(c0353Qd, c0292Gd, i6, j6, 0L);
        m5.getClass();
        return m5;
    }

    public final Pair m(C0353Qd c0353Qd, C0292Gd c0292Gd, int i6, long j6, long j7) {
        K.m(i6, c());
        e(i6, c0353Qd, j7);
        if (j6 == -9223372036854775807L) {
            c0353Qd.getClass();
            j6 = 0;
        }
        int i7 = c0353Qd.f9848k;
        d(i7, c0292Gd, false);
        while (i7 < c0353Qd.f9849l) {
            c0292Gd.getClass();
            if (j6 == 0) {
                break;
            }
            int i8 = i7 + 1;
            d(i8, c0292Gd, false).getClass();
            if (j6 < 0) {
                break;
            }
            i7 = i8;
        }
        d(i7, c0292Gd, true);
        c0292Gd.getClass();
        long j8 = c0292Gd.f8334d;
        if (j8 != -9223372036854775807L) {
            j6 = Math.min(j6, j8 - 1);
        }
        long max = Math.max(0L, j6);
        Object obj = c0292Gd.f8332b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public C0292Gd n(Object obj, C0292Gd c0292Gd) {
        return d(a(obj), c0292Gd, true);
    }

    public final boolean o() {
        if (c() == 0) {
            return true;
        }
        return false;
    }
}

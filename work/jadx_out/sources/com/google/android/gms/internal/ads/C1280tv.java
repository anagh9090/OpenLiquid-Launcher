package com.google.android.gms.internal.ads;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.tv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1280tv extends Ct {

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f14370l;

    /* renamed from: m, reason: collision with root package name */
    public static final long f14371m;

    /* renamed from: n, reason: collision with root package name */
    public static final long f14372n;

    /* renamed from: o, reason: collision with root package name */
    public static final long f14373o;

    /* renamed from: p, reason: collision with root package name */
    public static final long f14374p;

    /* renamed from: q, reason: collision with root package name */
    public static final long f14375q;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        }
        try {
            f14372n = unsafe.objectFieldOffset(AbstractC1368vv.class.getDeclaredField("m"));
            f14371m = unsafe.objectFieldOffset(AbstractC1368vv.class.getDeclaredField("l"));
            f14373o = unsafe.objectFieldOffset(AbstractC1368vv.class.getDeclaredField("k"));
            f14374p = unsafe.objectFieldOffset(C1324uv.class.getDeclaredField("a"));
            f14375q = unsafe.objectFieldOffset(C1324uv.class.getDeclaredField("b"));
            f14370l = unsafe;
        } catch (NoSuchFieldException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void I(C1324uv c1324uv, C1324uv c1324uv2) {
        f14370l.putObject(c1324uv, f14375q, c1324uv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void M(C1324uv c1324uv, Thread thread) {
        f14370l.putObject(c1324uv, f14374p, thread);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean P(AbstractC1368vv abstractC1368vv, C0973mv c0973mv, C0973mv c0973mv2) {
        return AbstractC1456xv.a(f14370l, abstractC1368vv, f14371m, c0973mv, c0973mv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean R(AbstractC1368vv abstractC1368vv, Object obj, Object obj2) {
        return AbstractC1456xv.a(f14370l, abstractC1368vv, f14373o, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean U(AbstractC1368vv abstractC1368vv, C1324uv c1324uv, C1324uv c1324uv2) {
        return AbstractC1456xv.a(f14370l, abstractC1368vv, f14372n, c1324uv, c1324uv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C0973mv e(AbstractC1368vv abstractC1368vv) {
        C0973mv c0973mv;
        C0973mv c0973mv2 = C0973mv.f13176d;
        do {
            c0973mv = abstractC1368vv.f15081l;
            if (c0973mv2 == c0973mv) {
                break;
            }
        } while (!P(abstractC1368vv, c0973mv, c0973mv2));
        return c0973mv;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C1324uv x(AbstractC1368vv abstractC1368vv) {
        C1324uv c1324uv;
        C1324uv c1324uv2 = C1324uv.f14910c;
        do {
            c1324uv = abstractC1368vv.f15082m;
            if (c1324uv2 == c1324uv) {
                break;
            }
        } while (!U(abstractC1368vv, c1324uv, c1324uv2));
        return c1324uv;
    }
}

package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.fA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0639fA {

    /* renamed from: b, reason: collision with root package name */
    public static final C0639fA f12101b = new C0639fA(new Gy(1));

    /* renamed from: c, reason: collision with root package name */
    public static final C0639fA f12102c = new C0639fA(new Gy(5));

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0595eA f12103a;

    static {
        new C0639fA(new Gy(7));
        new C0639fA(new Gy(6));
        new C0639fA(new Gy(2));
        new C0639fA(new Gy(4));
        new C0639fA(new Gy(3));
    }

    public C0639fA(Gy gy) {
        InterfaceC0595eA c0552dA;
        if (!Ax.a()) {
            if ("The Android Project".equals(System.getProperty("java.vendor"))) {
                c0552dA = new C0552dA(gy, 0);
            } else {
                c0552dA = new C1103pt(3, gy);
            }
        } else {
            c0552dA = new C0552dA(gy, 1);
        }
        this.f12103a = c0552dA;
    }
}

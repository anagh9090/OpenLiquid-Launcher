package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Xc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0394Xc {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f10941a;

    public C0394Xc(com.google.android.gms.ads.internal.util.H h6) {
        this.f10941a = h6;
    }

    public final void a(int i6, long j6) {
        long j7;
        C1161r7 c1161r7 = AbstractC1293u7.f14620k0;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            return;
        }
        com.google.android.gms.ads.internal.util.H h6 = this.f10941a;
        h6.s();
        synchronized (h6.f6970a) {
            j7 = h6.f6969D;
        }
        if (j6 - j7 < 0) {
            com.google.android.gms.ads.internal.util.E.k("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f14626l0)).booleanValue()) {
            this.f10941a.l(-1);
            this.f10941a.m(j6);
        } else {
            this.f10941a.l(i6);
            this.f10941a.m(j6);
        }
    }
}

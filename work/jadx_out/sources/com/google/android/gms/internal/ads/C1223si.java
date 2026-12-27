package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.si, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1223si implements InterfaceC0828ji {

    /* renamed from: k, reason: collision with root package name */
    public int f14125k;

    /* renamed from: l, reason: collision with root package name */
    public int f14126l;

    public final synchronized int a() {
        return this.f14125k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final synchronized void k(Eq eq) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14546Y0)).booleanValue()) {
            try {
                Bq bq = (Bq) eq.f7933b.f23488l;
                this.f14125k = bq.f7399c;
                this.f14126l = bq.f7400d;
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
    }
}

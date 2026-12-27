package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Bj implements E5 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f7365k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Cj f7366l;

    public Bj(Cj cj, String str) {
        this.f7365k = str;
        this.f7366l = cj;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14704z1)).booleanValue()) {
            synchronized (this) {
                try {
                    if (d52.f7601j) {
                        Cj cj = this.f7366l;
                        if (cj.f7533u == null) {
                            return;
                        }
                        cj.f7520E.put(this.f7365k, Boolean.TRUE);
                        Cj cj2 = this.f7366l;
                        cj2.b(cj2.f7533u.c(), this.f7366l.f7533u.l(), this.f7366l.f7533u.o(), true);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (d52.f7601j) {
            Cj cj3 = this.f7366l;
            cj3.f7520E.put(this.f7365k, Boolean.TRUE);
            Cj cj4 = this.f7366l;
            cj4.b(cj4.f7533u.c(), this.f7366l.f7533u.l(), this.f7366l.f7533u.o(), true);
        }
    }
}

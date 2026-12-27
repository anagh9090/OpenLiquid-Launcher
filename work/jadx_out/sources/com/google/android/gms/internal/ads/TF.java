package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class TF implements PF {

    /* renamed from: a, reason: collision with root package name */
    public final PF f10299a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10300b;

    public TF(PF pf, long j6) {
        this.f10299a = pf;
        this.f10300b = j6;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final boolean a() {
        return this.f10299a.a();
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final int b(long j6) {
        return this.f10299a.b(j6 - this.f10300b);
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final int c(C0620es c0620es, YB yb, int i6) {
        int c6 = this.f10299a.c(c0620es, yb, i6);
        if (c6 == -4) {
            yb.g += this.f10300b;
            return -4;
        }
        return c6;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final void j() {
        this.f10299a.j();
    }
}

package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.dt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0577dt extends AbstractC1368vv {

    /* renamed from: r, reason: collision with root package name */
    public r2.l f11913r;

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        r2.l lVar = this.f11913r;
        if (lVar == null) {
            return "";
        }
        return lVar.toString();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        this.f11913r = null;
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.uh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1310uh implements Vh, Ph {

    /* renamed from: k, reason: collision with root package name */
    public final C1539zq f14873k;

    public C1310uh(C1539zq c1539zq) {
        this.f14873k = c1539zq;
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void B(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void U(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        C1539zq c1539zq = this.f14873k;
        C0290Gb c0290Gb = c1539zq.f15950d0;
        if (c0290Gb != null && c0290Gb.f8328a) {
            ArrayList arrayList = new ArrayList();
            if (!c1539zq.f15950d0.f8329b.isEmpty()) {
                arrayList.add(c1539zq.f15950d0.f8329b);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void l(Context context) {
    }
}

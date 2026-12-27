package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Collections;

/* loaded from: classes.dex */
public final class Jm implements Vh, Hh {

    /* renamed from: m, reason: collision with root package name */
    public static final Object f8928m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public static int f8929n;

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f8930k;

    /* renamed from: l, reason: collision with root package name */
    public final Nm f8931l;

    public Jm(Nm nm, com.google.android.gms.ads.internal.util.H h6) {
        this.f8931l = nm;
        this.f8930k = h6;
    }

    public final void a(boolean z5) {
        int i6;
        int intValue;
        C1161r7 c1161r7 = AbstractC1293u7.B5;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && !this.f8930k.r()) {
            Object obj = f8928m;
            synchronized (obj) {
                i6 = f8929n;
                intValue = ((Integer) rVar.f444c.a(AbstractC1293u7.C5)).intValue();
            }
            if (i6 < intValue) {
                Nm nm = this.f8931l;
                Bundle bundle = new Bundle();
                P2.j jVar = nm.f9488n;
                ((C1443xi) jVar.f2452l).f();
                C0925lr a6 = new C0679g6((C1188rr) jVar.f2443a, EnumC1057or.f13456l, null, C1188rr.f14022d, Collections.EMPTY_LIST, ((Hp) jVar.f2449i).a(new Bundle(), bundle)).a();
                a6.a(new Rv(0, a6, new M.f(nm, z5)), AbstractC0257Bd.f7313f);
                synchronized (obj) {
                    f8929n++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        a(true);
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        a(false);
    }
}

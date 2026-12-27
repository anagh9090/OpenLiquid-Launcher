package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.rn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1184rn implements InterfaceC0786ij {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f14007k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0747hn f14008l;

    public /* synthetic */ C1184rn(C0747hn c0747hn, int i6) {
        this.f14007k = i6;
        this.f14008l = c0747hn;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public final void a(boolean z5, Context context, Lh lh) {
        Exception exc;
        switch (this.f14007k) {
            case 0:
                Object obj = this.f14008l.f12393b;
                try {
                    ((Rq) obj).b(z5);
                    try {
                        ((Rq) obj).f10023a.e1(new d2.b(context));
                        return;
                    } finally {
                    }
                } catch (Kq e) {
                    throw new Exception(e.getCause());
                }
            default:
                Object obj2 = this.f14008l.f12393b;
                try {
                    ((Rq) obj2).b(z5);
                    try {
                        ((Rq) obj2).f10023a.Z();
                        return;
                    } finally {
                    }
                } catch (Kq e4) {
                    E1.k.j(5);
                    throw new Exception(e4.getCause());
                }
        }
    }
}

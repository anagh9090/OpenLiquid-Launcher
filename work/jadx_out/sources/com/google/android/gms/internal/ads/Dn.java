package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Dn implements InterfaceC0615en {

    /* renamed from: b, reason: collision with root package name */
    public final Context f7820b;

    /* renamed from: c, reason: collision with root package name */
    public final Rk f7821c;

    /* renamed from: d, reason: collision with root package name */
    public final Iq f7822d;
    public final Executor e;

    /* renamed from: f, reason: collision with root package name */
    public final E1.a f7823f;
    public final C1076p9 g;

    /* renamed from: i, reason: collision with root package name */
    public final Vm f7825i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f7826j;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7819a = 0;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7824h = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.X7)).booleanValue();

    public Dn(Context context, E1.a aVar, Iq iq, Executor executor, C0273Df c0273Df, Rk rk, C1076p9 c1076p9, Vm vm) {
        this.f7820b = context;
        this.f7822d = iq;
        this.f7826j = c0273Df;
        this.e = executor;
        this.f7823f = aVar;
        this.f7821c = rk;
        this.g = c1076p9;
        this.f7825i = vm;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        switch (this.f7819a) {
            case 0:
                Si si = new Si(8, (byte) 0);
                Tv tv = Tv.f10353l;
                Yg yg = new Yg(this, c1539zq, eq, si, 6);
                Executor executor = this.e;
                C1500yv Z5 = At.Z(tv, yg, executor);
                Z5.a(new A4(si, 4), executor);
                return Z5;
            default:
                Si si2 = new Si(8, (byte) 0);
                Tv tv2 = Tv.f10353l;
                Yg yg2 = new Yg(this, c1539zq, eq, si2, 8);
                Executor executor2 = this.e;
                C1500yv Z6 = At.Z(tv2, yg2, executor2);
                Z6.a(new A4(si2, 5), executor2);
                return Z6;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        switch (this.f7819a) {
            case 0:
                Cq cq = c1539zq.f15976s;
                if (cq != null && cq.f7559a != null) {
                    return true;
                }
                return false;
            default:
                Cq cq2 = c1539zq.f15976s;
                if (cq2 != null && cq2.f7559a != null) {
                    return true;
                }
                return false;
        }
    }

    public Dn(Context context, E1.a aVar, Iq iq, Executor executor, C0294Gf c0294Gf, Rk rk, C1076p9 c1076p9, Vm vm) {
        this.f7820b = context;
        this.f7822d = iq;
        this.f7826j = c0294Gf;
        this.e = executor;
        this.f7823f = aVar;
        this.f7821c = rk;
        this.g = c1076p9;
        this.f7825i = vm;
    }
}

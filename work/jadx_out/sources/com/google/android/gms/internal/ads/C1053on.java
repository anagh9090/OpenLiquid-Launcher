package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.on, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1053on implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final C1440xf f13430a;

    /* renamed from: b, reason: collision with root package name */
    public final Rk f13431b;

    /* renamed from: c, reason: collision with root package name */
    public final Iq f13432c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f13433d;
    public final E1.a e;

    /* renamed from: f, reason: collision with root package name */
    public final C1076p9 f13434f;
    public final boolean g = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.X7)).booleanValue();

    /* renamed from: h, reason: collision with root package name */
    public final Vm f13435h;

    public C1053on(C1440xf c1440xf, Context context, Executor executor, Rk rk, Iq iq, E1.a aVar, C1076p9 c1076p9, Vm vm) {
        this.f13430a = c1440xf;
        this.f13433d = executor;
        this.f13431b = rk;
        this.f13432c = iq;
        this.e = aVar;
        this.f13434f = c1076p9;
        this.f13435h = vm;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        Si si = new Si(8, (byte) 0);
        Tv tv = Tv.f10353l;
        Yg yg = new Yg(this, c1539zq, eq, si, 2);
        Executor executor = this.f13433d;
        C1500yv Z5 = At.Z(tv, yg, executor);
        Z5.a(new A4(si, 3), executor);
        return Z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        Cq cq = c1539zq.f15976s;
        if (cq != null && cq.f7559a != null) {
            return true;
        }
        return false;
    }
}

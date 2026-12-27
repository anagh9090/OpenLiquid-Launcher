package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.vn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1360vn implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15034a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1528zf f15035b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15036c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15037d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Executor f15038f;
    public final Object g;

    public C1360vn(C1528zf c1528zf, Context context, Executor executor, Rk rk, Iq iq, InterfaceC1542zt interfaceC1542zt) {
        this.f15036c = context;
        this.f15035b = c1528zf;
        this.f15038f = executor;
        this.f15037d = rk;
        this.e = iq;
        this.g = interfaceC1542zt;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        switch (this.f15034a) {
            case 0:
                return At.Z(Tv.f10353l, new Yg(this, eq, c1539zq, 3), this.f15038f);
            default:
                return ((C0250Ad) this.f15037d).c(new CallableC1398wh(this, eq, c1539zq, 3));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        Object obj;
        switch (this.f15034a) {
            case 0:
                Cq cq = c1539zq.f15976s;
                if (cq != null && cq.f7559a != null) {
                    return true;
                }
                return false;
            default:
                W8 a6 = ((Iq) eq.f7932a.f11062l).a();
                boolean b2 = ((C1360vn) this.f15036c).b(eq, c1539zq);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Wa)).booleanValue()) {
                    String str = "0";
                    if (a6 == null) {
                        obj = "0";
                    } else {
                        obj = "1";
                    }
                    C0788il c0788il = (C0788il) this.g;
                    c0788il.f12534a.put("has_dbl", obj);
                    if (true == b2) {
                        str = "1";
                    }
                    c0788il.f12534a.put("crdb", str);
                }
                if (a6 != null && b2) {
                    return true;
                }
                return false;
        }
    }

    public C1360vn(C1528zf c1528zf, C1360vn c1360vn, Gh gh, ScheduledExecutorService scheduledExecutorService, C0250Ad c0250Ad, C0788il c0788il) {
        this.f15035b = c1528zf;
        this.f15036c = c1360vn;
        this.e = gh;
        this.f15038f = scheduledExecutorService;
        this.f15037d = c0250Ad;
        this.g = c0788il;
    }
}

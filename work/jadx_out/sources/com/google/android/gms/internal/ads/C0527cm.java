package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.cm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0527cm implements InterfaceC0964mm {

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f11647h = Pattern.compile("Received error HTTP response code: (.*)");

    /* renamed from: a, reason: collision with root package name */
    public final C0431ad f11648a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f11649b;

    /* renamed from: c, reason: collision with root package name */
    public final Iq f11650c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f11651d;
    public final Km e;

    /* renamed from: f, reason: collision with root package name */
    public final RunnableC1496yr f11652f;
    public final Context g;

    public C0527cm(Context context, Iq iq, C0431ad c0431ad, C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, Km km, RunnableC1496yr runnableC1496yr) {
        this.g = context;
        this.f11650c = iq;
        this.f11648a = c0431ad;
        this.f11649b = c0250Ad;
        this.f11651d = scheduledExecutorService;
        this.e = km;
        this.f11652f = runnableC1496yr;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0964mm
    public final W2.a a(C0910lc c0910lc) {
        W2.a L5;
        C0431ad c0431ad = this.f11648a;
        String str = c0910lc.f12933n;
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        boolean c6 = com.google.android.gms.ads.internal.util.J.c(str);
        C0250Ad c0250Ad = (C0250Ad) c0431ad.f11333m;
        if (c6) {
            L5 = At.N(new Xl(1));
        } else {
            L5 = At.L(((C0250Ad) c0431ad.f11332l).c(new CallableC0808j5(4, c0431ad, c0910lc)), ExecutionException.class, new C0373Tf(3), c0250Ad);
        }
        C0755hv L6 = At.L(L5, C1008nm.class, new Zl(c0431ad, c0910lc, Binder.getCallingUid(), 0), c0250Ad);
        InterfaceC1320ur j7 = K.j(this.g, 11);
        L.U(L6, j7);
        AbstractC1368vv Z5 = At.Z(L6, new D9(9, this), this.f11649b);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14522T4)).booleanValue()) {
            Z5 = At.L(At.a0(Z5, ((Integer) r2.f444c.a(AbstractC1293u7.f14527U4)).intValue(), TimeUnit.SECONDS, this.f11651d), TimeoutException.class, new C0373Tf(4), AbstractC0257Bd.f7313f);
        }
        L.h0(Z5, this.f11652f, j7, false);
        Z5.a(new Rv(0, Z5, new Yi(7, this)), AbstractC0257Bd.f7313f);
        return Z5;
    }
}

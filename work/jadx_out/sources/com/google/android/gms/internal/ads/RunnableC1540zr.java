package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import java.util.AbstractCollection;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.zr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1540zr implements Runnable {

    /* renamed from: s, reason: collision with root package name */
    public static final Object f15989s = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static final Object f15990t = new Object();

    /* renamed from: u, reason: collision with root package name */
    public static final Object f15991u = new Object();

    /* renamed from: v, reason: collision with root package name */
    public static Boolean f15992v;

    /* renamed from: k, reason: collision with root package name */
    public final Context f15993k;

    /* renamed from: l, reason: collision with root package name */
    public final E1.a f15994l;

    /* renamed from: o, reason: collision with root package name */
    public int f15997o;

    /* renamed from: p, reason: collision with root package name */
    public final Wk f15998p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractCollection f15999q;

    /* renamed from: m, reason: collision with root package name */
    public final Cr f15995m = Fr.y();

    /* renamed from: n, reason: collision with root package name */
    public String f15996n = "";

    /* renamed from: r, reason: collision with root package name */
    public boolean f16000r = false;

    public RunnableC1540zr(Context context, E1.a aVar, Wk wk, C0515ca c0515ca) {
        this.f15993k = context;
        this.f15994l = aVar;
        this.f15998p = wk;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.U7)).booleanValue()) {
            this.f15999q = com.google.android.gms.ads.internal.util.J.x();
        } else {
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            this.f15999q = Iu.f8795o;
        }
    }

    public static boolean a() {
        boolean booleanValue;
        boolean z5;
        synchronized (f15989s) {
            try {
                if (f15992v == null) {
                    if (!((Boolean) O7.f9565b.t()).booleanValue()) {
                        f15992v = Boolean.FALSE;
                    } else {
                        if (Math.random() < ((Double) O7.f9564a.t()).doubleValue()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        f15992v = Boolean.valueOf(z5);
                    }
                }
                booleanValue = f15992v.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    public final void b(C1408wr c1408wr) {
        AbstractC0257Bd.f7309a.a(new Ym(9, this, c1408wr));
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] d6;
        if (a()) {
            Object obj = f15990t;
            synchronized (obj) {
                try {
                    if (((Fr) this.f15995m.f8546l).x() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            d6 = ((Fr) this.f15995m.b()).d();
                            Cr cr = this.f15995m;
                            cr.e();
                            Fr.z((Fr) cr.f8546l);
                        }
                        Cm cm = new Cm((String) B1.r.f441d.f444c.a(AbstractC1293u7.O7), 60000, new HashMap(), d6, "application/x-protobuf", false);
                        Context context = this.f15993k;
                        String str = this.f15994l.f1050k;
                        Binder.getCallingUid();
                        new C0339Ob(23, context, str).i(cm);
                    } catch (Exception e) {
                        if ((e instanceof Xl) && ((Xl) e).f10949k == 3) {
                            return;
                        }
                        A1.r.f67A.g.h("CuiMonitor.sendCuiPing", e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

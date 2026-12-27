package com.google.android.gms.internal.ads;

import B1.BinderC0040s;
import B1.C0021i;
import B1.C0031n;
import B1.C0035p;
import B1.C0053y0;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import u1.C2153i;

/* loaded from: classes.dex */
public final class Q9 extends F1.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9829a;

    /* renamed from: b, reason: collision with root package name */
    public final B1.X0 f9830b;

    /* renamed from: c, reason: collision with root package name */
    public final B1.J f9831c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9832d;

    public Q9(Context context, String str) {
        BinderC1479ya binderC1479ya = new BinderC1479ya();
        this.f9832d = System.currentTimeMillis();
        this.f9829a = context;
        this.f9830b = B1.X0.f362k;
        C0031n c0031n = C0035p.f435f.f437b;
        B1.Y0 y02 = new B1.Y0();
        c0031n.getClass();
        this.f9831c = (B1.J) new C0021i(c0031n, context, y02, str, binderC1479ya).d(context, false);
    }

    @Override // F1.a
    public final void b(u1.p pVar) {
        try {
            B1.J j6 = this.f9831c;
            if (j6 != null) {
                j6.o1(new BinderC0040s(pVar));
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // F1.a
    public final void c(Activity activity) {
        if (activity == null) {
            E1.k.h("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            B1.J j6 = this.f9831c;
            if (j6 != null) {
                j6.M2(new d2.b(activity));
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    public final void d(C0053y0 c0053y0, u1.p pVar) {
        try {
            B1.J j6 = this.f9831c;
            if (j6 != null) {
                c0053y0.f462j = this.f9832d;
                B1.X0 x02 = this.f9830b;
                Context context = this.f9829a;
                x02.getClass();
                j6.p2(B1.X0.a(context, c0053y0), new B1.U0(pVar, this));
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
            pVar.c(new C2153i(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }
}

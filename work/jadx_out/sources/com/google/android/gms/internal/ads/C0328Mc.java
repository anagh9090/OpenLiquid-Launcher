package com.google.android.gms.internal.ads;

import B1.C0029m;
import B1.C0031n;
import B1.C0035p;
import B1.C0053y0;
import android.content.Context;
import android.os.RemoteException;
import u1.C2148d;

/* renamed from: com.google.android.gms.internal.ads.Mc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0328Mc {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0270Dc f9331a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f9332b;

    /* renamed from: c, reason: collision with root package name */
    public final BinderC0352Qc f9333c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9334d = System.currentTimeMillis();

    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.Qc, com.google.android.gms.internal.ads.Fc] */
    public C0328Mc(Context context, String str) {
        this.f9332b = context.getApplicationContext();
        C0031n c0031n = C0035p.f435f.f437b;
        BinderC1479ya binderC1479ya = new BinderC1479ya();
        c0031n.getClass();
        this.f9331a = (InterfaceC0270Dc) new C0029m(context, str, binderC1479ya).d(context, false);
        this.f9333c = new AbstractBinderC0284Fc();
    }

    public static void a(Context context, String str, C2148d c2148d, Rl rl) {
        W1.w.f(context, "Context cannot be null.");
        W1.w.f(str, "AdUnitId cannot be null.");
        W1.w.b("#008 Must be called on the main UI thread.");
        AbstractC1293u7.a(context);
        if (((Boolean) T7.f10287k.t()).booleanValue()) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new F1.c(context, str, c2148d, rl, 2));
                return;
            }
        }
        E1.k.d("Loading on UI thread");
        new C0328Mc(context, str).b(c2148d.f24264a, rl);
    }

    public final void b(C0053y0 c0053y0, Rl rl) {
        try {
            InterfaceC0270Dc interfaceC0270Dc = this.f9331a;
            if (interfaceC0270Dc != null) {
                c0053y0.f462j = this.f9334d;
                interfaceC0270Dc.Z1(B1.X0.a(this.f9332b, c0053y0), new BinderC0334Nc(rl, this, 0));
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}

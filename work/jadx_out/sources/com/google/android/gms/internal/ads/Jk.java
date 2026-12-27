package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class Jk extends Sg {

    /* renamed from: j, reason: collision with root package name */
    public final Context f8913j;

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f8914k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0786ij f8915l;

    /* renamed from: m, reason: collision with root package name */
    public final C1145qr f8916m;

    /* renamed from: n, reason: collision with root package name */
    public final Lh f8917n;

    /* renamed from: o, reason: collision with root package name */
    public final Yh f8918o;

    /* renamed from: p, reason: collision with root package name */
    public final C0479bh f8919p;

    /* renamed from: q, reason: collision with root package name */
    public final BinderC0346Pc f8920q;

    /* renamed from: r, reason: collision with root package name */
    public final C1321us f8921r;

    /* renamed from: s, reason: collision with root package name */
    public final Gq f8922s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8923t;

    public Jk(Q0.j jVar, Context context, C0354Qe c0354Qe, InterfaceC0786ij interfaceC0786ij, C1145qr c1145qr, Lh lh, Yh yh, C0479bh c0479bh, C1539zq c1539zq, C1321us c1321us, Gq gq) {
        super(jVar);
        String str;
        int i6;
        this.f8923t = false;
        this.f8913j = context;
        this.f8915l = interfaceC0786ij;
        this.f8914k = new WeakReference(c0354Qe);
        this.f8916m = c1145qr;
        this.f8917n = lh;
        this.f8918o = yh;
        this.f8919p = c0479bh;
        this.f8921r = c1321us;
        C1481yc c1481yc = c1539zq.f15962l;
        if (c1481yc != null) {
            str = c1481yc.f15538k;
        } else {
            str = "";
        }
        if (c1481yc != null) {
            i6 = c1481yc.f15539l;
        } else {
            i6 = 1;
        }
        this.f8920q = new BinderC0346Pc(str, i6);
        this.f8922s = gq;
    }

    public final Bundle b() {
        Bundle bundle;
        Yh yh = this.f8918o;
        synchronized (yh) {
            bundle = new Bundle(yh.f11060m);
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Activity activity, boolean z5) {
        C1161r7 c1161r7 = AbstractC1293u7.f14670t0;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        Context context = this.f8913j;
        Lh lh = this.f8917n;
        if (booleanValue) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            if (com.google.android.gms.ads.internal.util.J.e(context)) {
                E1.k.h("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies");
                lh.b();
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14676u0)).booleanValue()) {
                    this.f8921r.a(((Bq) this.f10203a.f7933b.f23488l).f7398b);
                    return;
                }
                return;
            }
        }
        if (this.f8923t) {
            E1.k.h("The rewarded ad have been showed.");
            lh.p(K.G(10, null, null));
            return;
        }
        this.f8923t = true;
        Rh rh = new Rh(23);
        C1145qr c1145qr = this.f8916m;
        c1145qr.g1(rh);
        if (activity == null) {
            activity = context;
        }
        try {
            this.f8915l.a(z5, activity, lh);
            c1145qr.g1(new Rh(24));
        } catch (C0743hj e) {
            lh.q0(e);
        }
    }

    public final void finalize() {
        try {
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f8914k.get();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.a6)).booleanValue()) {
                if (!this.f8923t && interfaceC0306Ie != null) {
                    AbstractC0257Bd.e.execute(new RunnableC0481bj(interfaceC0306Ie, 2));
                }
            } else if (interfaceC0306Ie != null) {
                interfaceC0306Ie.destroy();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }
}

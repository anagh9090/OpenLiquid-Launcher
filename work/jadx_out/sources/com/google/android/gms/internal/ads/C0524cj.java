package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.cj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0524cj extends Sg {

    /* renamed from: j, reason: collision with root package name */
    public final Context f11633j;

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f11634k;

    /* renamed from: l, reason: collision with root package name */
    public final C1145qr f11635l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC0786ij f11636m;

    /* renamed from: n, reason: collision with root package name */
    public final C0479bh f11637n;

    /* renamed from: o, reason: collision with root package name */
    public final C1321us f11638o;

    /* renamed from: p, reason: collision with root package name */
    public final Lh f11639p;

    /* renamed from: q, reason: collision with root package name */
    public final C1482yd f11640q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f11641r;

    public C0524cj(Q0.j jVar, Context context, C0354Qe c0354Qe, C1145qr c1145qr, InterfaceC0786ij interfaceC0786ij, C0479bh c0479bh, C1321us c1321us, Lh lh, C1482yd c1482yd) {
        super(jVar);
        this.f11641r = false;
        this.f11633j = context;
        this.f11634k = new WeakReference(c0354Qe);
        this.f11635l = c1145qr;
        this.f11636m = interfaceC0786ij;
        this.f11637n = c0479bh;
        this.f11638o = c1321us;
        this.f11639p = lh;
        this.f11640q = c1482yd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Activity activity, boolean z5) {
        C1539zq q5;
        int a6;
        C1145qr c1145qr = this.f11635l;
        c1145qr.g1(new Rh(23));
        C1161r7 c1161r7 = AbstractC1293u7.f14670t0;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        Context context = this.f11633j;
        Lh lh = this.f11639p;
        if (booleanValue) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            if (com.google.android.gms.ads.internal.util.J.e(context)) {
                E1.k.h("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                lh.b();
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14676u0)).booleanValue()) {
                    this.f11638o.a(((Bq) this.f10203a.f7933b.f23488l).f7398b);
                    return;
                }
                return;
            }
        }
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f11634k.get();
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.Ra)).booleanValue() && interfaceC0306Ie != null && (q5 = interfaceC0306Ie.q()) != null && q5.f15975r0) {
            C1482yd c1482yd = this.f11640q;
            synchronized (c1482yd.f15540a) {
                a6 = c1482yd.f15543d.a();
            }
            if (q5.f15977s0 != a6) {
                E1.k.h("The interstitial consent form has been shown.");
                lh.p(K.G(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.f11641r) {
            E1.k.h("The interstitial ad has been shown.");
            lh.p(K.G(10, null, null));
        }
        if (!this.f11641r) {
            if (activity == null) {
                activity = context;
            }
            try {
                this.f11636m.a(z5, activity, lh);
                c1145qr.g1(new Rh(24));
                this.f11641r = true;
            } catch (C0743hj e) {
                lh.q0(e);
            }
        }
    }

    public final void finalize() {
        try {
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f11634k.get();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.a6)).booleanValue()) {
                if (!this.f11641r && interfaceC0306Ie != null) {
                    AbstractC0257Bd.e.execute(new RunnableC0481bj(interfaceC0306Ie, 0));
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

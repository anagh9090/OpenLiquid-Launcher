package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.ug, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1309ug extends Sg {

    /* renamed from: j, reason: collision with root package name */
    public final C0354Qe f14863j;

    /* renamed from: k, reason: collision with root package name */
    public final int f14864k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f14865l;

    /* renamed from: m, reason: collision with root package name */
    public final C1049oj f14866m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0786ij f14867n;

    /* renamed from: o, reason: collision with root package name */
    public final C1145qr f14868o;

    /* renamed from: p, reason: collision with root package name */
    public final Lh f14869p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f14870q;

    /* renamed from: r, reason: collision with root package name */
    public final C1482yd f14871r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14872s;

    public C1309ug(Q0.j jVar, Context context, C0354Qe c0354Qe, int i6, C1049oj c1049oj, InterfaceC0786ij interfaceC0786ij, C1145qr c1145qr, Lh lh, C1482yd c1482yd) {
        super(jVar);
        this.f14872s = false;
        this.f14863j = c0354Qe;
        this.f14865l = context;
        this.f14864k = i6;
        this.f14866m = c1049oj;
        this.f14867n = interfaceC0786ij;
        this.f14868o = c1145qr;
        this.f14869p = lh;
        this.f14870q = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14482M4)).booleanValue();
        this.f14871r = c1482yd;
    }

    public final void b() {
        Qh qh = this.f10205c;
        qh.getClass();
        qh.g1(new C0533cs(null, 4));
        C0354Qe c0354Qe = this.f14863j;
        if (c0354Qe != null) {
            c0354Qe.destroy();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v15, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Activity activity, boolean z5) {
        Activity activity2;
        C0354Qe c0354Qe;
        C1539zq c1539zq;
        int a6;
        if (activity == null) {
            activity2 = this.f14865l;
        }
        C1145qr c1145qr = this.f14868o;
        boolean z6 = this.f14870q;
        if (z6) {
            c1145qr.g1(new Rh(23));
        }
        C1161r7 c1161r7 = AbstractC1293u7.f14670t0;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        Lh lh = this.f14869p;
        if (booleanValue) {
            A1.r rVar2 = A1.r.f67A;
            com.google.android.gms.ads.internal.util.J j6 = rVar2.f70c;
            if (com.google.android.gms.ads.internal.util.J.e(activity2)) {
                E1.k.h("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                lh.b();
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14676u0)).booleanValue()) {
                    new C1321us(activity2.getApplicationContext(), rVar2.f83r.e()).a(((Bq) this.f10203a.f7933b.f23488l).f7398b);
                    return;
                }
                return;
            }
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.Ra)).booleanValue() && (c0354Qe = this.f14863j) != null && (c1539zq = c0354Qe.f9850k.f10194t) != null && c1539zq.f15975r0) {
            C1482yd c1482yd = this.f14871r;
            synchronized (c1482yd.f15540a) {
                a6 = c1482yd.f15543d.a();
            }
            if (c1539zq.f15977s0 != a6) {
                E1.k.h("The app open consent form has been shown.");
                lh.p(K.G(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.f14872s) {
            E1.k.h("App open interstitial ad is already visible.");
            lh.p(K.G(10, null, null));
        }
        if (!this.f14872s) {
            try {
                this.f14867n.a(z5, activity2, lh);
                if (z6) {
                    c1145qr.g1(new Rh(24));
                }
                this.f14872s = true;
            } catch (C0743hj e) {
                lh.q0(e);
            }
        }
    }

    public final void d(int i6, long j6) {
        String str;
        C1049oj c1049oj = this.f14866m;
        C1049oj a6 = ((C0875kl) c1049oj.f13419l).a();
        a6.p("gqi", ((Bq) ((Eq) c1049oj.f13420m).f7933b.f23488l).f7398b);
        a6.p("action", "ad_closed");
        a6.p("show_time", String.valueOf(j6));
        a6.p("ad_format", "app_open_ad");
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            str = "u";
                        } else {
                            str = "ac";
                        }
                    } else {
                        str = "cb";
                    }
                } else {
                    str = "cc";
                }
            } else {
                str = "bb";
            }
        } else {
            str = "h";
        }
        a6.p("acr", str);
        a6.q();
    }
}

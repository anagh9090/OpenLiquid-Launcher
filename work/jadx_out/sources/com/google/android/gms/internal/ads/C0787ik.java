package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ik, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0787ik implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B1.Y0 f12530b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1539zq f12531c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bq f12532d;
    public final /* synthetic */ String e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12533f;
    public final /* synthetic */ Object g;

    public /* synthetic */ C0787ik(Object obj, B1.Y0 y02, C1539zq c1539zq, Bq bq, String str, String str2, int i6) {
        this.f12529a = i6;
        this.g = obj;
        this.f12530b = y02;
        this.f12531c = c1539zq;
        this.f12532d = bq;
        this.e = str;
        this.f12533f = str2;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        switch (this.f12529a) {
            case 0:
                C0874kk c0874kk = (C0874kk) this.g;
                C0354Qe a6 = c0874kk.f12825j.a(this.f12530b, this.f12531c, this.f12532d);
                C0897l6 c0897l6 = new C0897l6(a6);
                Ek ek = c0874kk.f12827l.f8461a;
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = a6.f9850k;
                viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.r(ek, ek, ek, ek, ek, false, null, new A1.a(c0874kk.f12818a, null), null, null, c0874kk.f12830o, c0874kk.f12829n, c0874kk.f12828m, null, ek, null, null, null, null);
                a6.K0("/getNativeAdViewSignals", AbstractC0900l9.f12908s);
                a6.K0("/getNativeClickMeta", AbstractC0900l9.f12909t);
                viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.f10826q = new C0830jk(c0897l6);
                a6.H(this.e, this.f12533f);
                return c0897l6;
            default:
                C1138qk c1138qk = (C1138qk) this.g;
                C0354Qe a7 = c1138qk.f13872c.a(this.f12530b, this.f12531c, this.f12532d);
                C0897l6 c0897l62 = new C0897l6(a7);
                Iq iq = c1138qk.f13870a;
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se2 = a7.f9850k;
                if (iq.f8775b != null) {
                    c1138qk.a(a7);
                    a7.P0(new I2.F(5, 0, 0));
                } else {
                    Ek ek2 = c1138qk.f13873d.f8461a;
                    viewTreeObserverOnGlobalLayoutListenerC0366Se2.f10198x.r(ek2, ek2, ek2, ek2, ek2, false, null, new A1.a(c1138qk.e, null), null, null, c1138qk.f13875h, c1138qk.g, c1138qk.f13874f, null, ek2, null, null, null, null);
                    C1138qk.b(a7);
                }
                viewTreeObserverOnGlobalLayoutListenerC0366Se2.f10198x.f10826q = new Qq(c1138qk, a7, c0897l62, 16, false);
                a7.H(this.e, this.f12533f);
                return c0897l62;
        }
    }
}

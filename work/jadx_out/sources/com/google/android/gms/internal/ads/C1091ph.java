package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.ph, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091ph implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13682a;

    /* renamed from: b, reason: collision with root package name */
    public final C0739hf f13683b;

    /* renamed from: c, reason: collision with root package name */
    public final C0957mf f13684c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f13685d;

    public /* synthetic */ C1091ph(C0739hf c0739hf, C0957mf c0957mf, C1430xC c1430xC, int i6) {
        this.f13682a = i6;
        this.f13683b = c0739hf;
        this.f13684c = c0957mf;
        this.f13685d = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        C1040oa c1040oa;
        switch (this.f13682a) {
            case 0:
                Context a6 = this.f13683b.a();
                RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f13685d.e();
                E1.a a7 = this.f13684c.a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C1047oh(a6, runnableC1540zr, a7, c0250Ad);
            case 1:
                Context a8 = this.f13683b.a();
                E1.a a9 = this.f13684c.a();
                RunnableC1540zr runnableC1540zr2 = (RunnableC1540zr) this.f13685d.e();
                synchronized (new Object()) {
                    Context applicationContext = a8.getApplicationContext();
                    if (applicationContext != null) {
                        a8 = applicationContext;
                    }
                    c1040oa = new C1040oa(a8, a9, (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14557a), runnableC1540zr2);
                }
                return c1040oa;
            default:
                return new RunnableC1540zr(this.f13683b.a(), this.f13684c.a(), (Wk) this.f13685d.e(), new C0515ca(11));
        }
    }

    public C1091ph(C0739hf c0739hf, C1430xC c1430xC, C0957mf c0957mf) {
        this.f13682a = 0;
        this.f13683b = c0739hf;
        this.f13685d = c1430xC;
        this.f13684c = c0957mf;
    }
}

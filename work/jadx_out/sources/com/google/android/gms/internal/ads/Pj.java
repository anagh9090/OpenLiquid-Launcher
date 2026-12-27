package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m3.C1956d;

/* loaded from: classes.dex */
public final class Pj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9740a;

    /* renamed from: b, reason: collision with root package name */
    public final CC f9741b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f9742c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f9743d;
    public final CC e;

    /* renamed from: f, reason: collision with root package name */
    public final CC f9744f;
    public final CC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f9745h;

    /* renamed from: i, reason: collision with root package name */
    public final CC f9746i;

    public Pj(C0695gf c0695gf, Ah ah, CC cc, C0385Vf c0385Vf, InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, C1430xC c1430xC, C1430xC c1430xC2) {
        this.f9740a = 0;
        this.e = c0695gf;
        this.f9741b = ah;
        this.f9744f = cc;
        this.g = c0385Vf;
        this.f9745h = interfaceC1474yC;
        this.f9746i = interfaceC1474yC2;
        this.f9742c = c1430xC;
        this.f9743d = c1430xC2;
    }

    public Q0.j a() {
        AbstractC1429xB abstractC1429xB = new AbstractC1429xB(((Dh) this.e).f7776b.e());
        C1956d c6 = ((C0388Wc) this.f9744f).c();
        C1188rr c1188rr = (C1188rr) this.f9742c.e();
        Iq a6 = ((Ah) this.f9741b).a();
        E1.a a7 = ((C0957mf) this.g).a();
        RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f9743d.e();
        RunnableC1496yr runnableC1496yr = (RunnableC1496yr) ((C1430xC) this.f9745h).e();
        Context a8 = ((C0739hf) this.f9746i).a();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Q0.j(abstractC1429xB, c6, c1188rr, a6, a7, runnableC1540zr, runnableC1496yr, a8, c0250Ad);
    }

    public Oj b() {
        com.google.android.gms.ads.internal.util.H a6 = ((C0695gf) this.e).a();
        Iq a7 = ((Ah) this.f9741b).a();
        Ij ij = (Ij) this.f9744f.e();
        Gj a8 = ((C0385Vf) this.g).a();
        Uj uj = (Uj) ((InterfaceC1474yC) this.f9745h).e();
        Xj xj = (Xj) ((InterfaceC1474yC) this.f9746i).e();
        Executor executor = (Executor) this.f9742c.e();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Oj(a6, a7, ij, a8, uj, xj, executor, c0250Ad, (Ej) this.f9743d.e());
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f9740a) {
            case 0:
                return b();
            case 1:
                return new C1138qk(((Ah) this.f9741b).a(), (Executor) this.f9742c.e(), (Rk) this.f9743d.e(), (Context) ((C1430xC) this.e).e(), (C0875kl) ((C1430xC) this.f9744f).e(), (Nr) ((C1430xC) this.g).e(), (Qm) ((C1430xC) this.f9745h).e(), (Gk) ((C1430xC) this.f9746i).e());
            case 2:
                return new Ak((Ch) this.f9742c.e(), (Sh) this.f9743d.e(), (Yh) ((C1430xC) this.e).e(), (C0480bi) ((C1430xC) this.f9741b).e(), (C1179ri) ((C1430xC) this.f9744f).e(), ((C0435ah) this.g).a(), ((C0435ah) this.f9745h).f11344b.u(), (C0521cg) ((C1430xC) this.f9746i).e());
            case 3:
                return new Rk((Context) this.f9742c.e(), (L4) this.f9743d.e(), (F7) ((C1430xC) this.e).e(), ((C0957mf) this.f9741b).a(), m2.h.g0(), (C1073p6) ((C1430xC) this.f9744f).e(), (C0742hi) ((InterfaceC1474yC) this.f9745h).e(), (Vm) ((C1430xC) this.g).e(), (Jq) ((C1430xC) this.f9746i).e());
            case 4:
                return new Pl((Ql) this.f9742c.e(), (Wl) this.f9743d.e(), (Gl) ((C1430xC) this.e).e(), ((C0739hf) this.f9741b).a(), ((C0957mf) this.f9744f).a(), (Ll) ((C1430xC) this.g).e(), (Vl) ((C1430xC) this.f9745h).e(), new SharedPreferencesOnSharedPreferenceChangeListenerC0649fd(), new SharedPreferencesOnSharedPreferenceChangeListenerC0649fd(), ((C0825jf) this.f9746i).b());
            case 5:
                return a();
            case 6:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new Ap(c0250Ad, (ScheduledExecutorService) this.f9742c.e(), (String) this.f9744f.e(), (C1185ro) this.f9743d.e(), (Context) ((C1430xC) this.e).e(), ((Ah) this.f9741b).a(), (C1098po) ((C1430xC) this.g).e(), (Yk) ((C1430xC) this.f9745h).e(), (Fl) ((C1430xC) this.f9746i).e());
            default:
                return new BinderC1407wq((String) ((C1518zC) this.e).f15760a, (C1275tq) this.f9742c.e(), (Context) ((C1518zC) this.f9741b).f15760a, (C1187rq) this.f9743d.e(), (Fq) ((C1430xC) this.f9744f).e(), ((C0957mf) this.g).a(), (L4) ((C1430xC) this.f9745h).e(), (C0875kl) ((C1430xC) this.f9746i).e());
        }
    }

    public Pj(Ah ah, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7) {
        this.f9740a = 1;
        this.f9741b = ah;
        this.f9742c = c1430xC;
        this.f9743d = c1430xC2;
        this.e = c1430xC3;
        this.f9744f = c1430xC4;
        this.g = c1430xC5;
        this.f9745h = c1430xC6;
        this.f9746i = c1430xC7;
    }

    public Pj(Dh dh, C0388Wc c0388Wc, C1430xC c1430xC, Ah ah, C0957mf c0957mf, C1430xC c1430xC2, C1430xC c1430xC3, C0739hf c0739hf) {
        this.f9740a = 5;
        this.e = dh;
        this.f9744f = c0388Wc;
        this.f9742c = c1430xC;
        this.f9741b = ah;
        this.g = c0957mf;
        this.f9743d = c1430xC2;
        this.f9745h = c1430xC3;
        this.f9746i = c0739hf;
    }

    public Pj(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C0957mf c0957mf, C1430xC c1430xC4, InterfaceC1474yC interfaceC1474yC, C1430xC c1430xC5, C1430xC c1430xC6) {
        this.f9740a = 3;
        this.f9742c = c1430xC;
        this.f9743d = c1430xC2;
        this.e = c1430xC3;
        this.f9741b = c0957mf;
        this.f9744f = c1430xC4;
        this.f9745h = interfaceC1474yC;
        this.g = c1430xC5;
        this.f9746i = c1430xC6;
    }

    public /* synthetic */ Pj(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, CC cc, CC cc2, CC cc3, CC cc4, CC cc5, int i6) {
        this.f9740a = i6;
        this.f9742c = c1430xC;
        this.f9743d = c1430xC2;
        this.e = c1430xC3;
        this.f9741b = cc;
        this.f9744f = cc2;
        this.g = cc3;
        this.f9745h = cc4;
        this.f9746i = cc5;
    }

    public Pj(C1430xC c1430xC, CC cc, C1430xC c1430xC2, C1430xC c1430xC3, Ah ah, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6) {
        this.f9740a = 6;
        this.f9742c = c1430xC;
        this.f9744f = cc;
        this.f9743d = c1430xC2;
        this.e = c1430xC3;
        this.f9741b = ah;
        this.g = c1430xC4;
        this.f9745h = c1430xC5;
        this.f9746i = c1430xC6;
    }

    public Pj(C1518zC c1518zC, C1430xC c1430xC, C1518zC c1518zC2, C1430xC c1430xC2, C1430xC c1430xC3, C0957mf c0957mf, C1430xC c1430xC4, C1430xC c1430xC5) {
        this.f9740a = 7;
        this.e = c1518zC;
        this.f9742c = c1430xC;
        this.f9741b = c1518zC2;
        this.f9743d = c1430xC2;
        this.f9744f = c1430xC3;
        this.g = c0957mf;
        this.f9745h = c1430xC4;
        this.f9746i = c1430xC5;
    }
}

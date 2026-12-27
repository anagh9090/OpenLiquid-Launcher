package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.jg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0826jg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12679a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f12680b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f12681c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f12682d;
    public final InterfaceC1474yC e;

    /* renamed from: f, reason: collision with root package name */
    public final CC f12683f;
    public final CC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f12684h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f12685i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC1474yC f12686j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC1474yC f12687k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1474yC f12688l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1474yC f12689m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1474yC f12690n;

    public C0826jg(C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, C0435ah c0435ah, C0435ah c0435ah2, C1430xC c1430xC3, C1430xC c1430xC4, InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7, Ah ah) {
        this.e = c0739hf;
        this.f12680b = c1430xC;
        this.f12681c = c1430xC2;
        this.f12686j = c0435ah;
        this.f12687k = c0435ah2;
        this.f12682d = c1430xC3;
        this.f12683f = c1430xC4;
        this.f12688l = interfaceC1474yC;
        this.f12689m = interfaceC1474yC2;
        this.g = c1430xC5;
        this.f12684h = c1430xC6;
        this.f12685i = c1430xC7;
        this.f12690n = ah;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [com.google.android.gms.internal.ads.ii, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12679a) {
            case 0:
                Context a6 = ((C0739hf) this.e).a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                Executor executor = (Executor) this.f12680b.e();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f12681c.e();
                Eq eq = (Eq) ((C0435ah) this.f12686j).f11344b.f9900l;
                Ct.C(eq);
                C1539zq a7 = ((C0435ah) this.f12687k).a();
                Mr mr = (Mr) this.f12682d.e();
                Lq lq = (Lq) ((C1430xC) this.f12683f).e();
                View view = (View) this.f12688l.e();
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f12689m.e();
                L4 l42 = (L4) ((C1430xC) this.g).e();
                F7 f7 = (F7) ((C1430xC) this.f12684h).e();
                return new C0783ig(a6, c0250Ad, executor, scheduledExecutorService, eq, a7, mr, lq, view, interfaceC0306Ie, l42, f7, ((Ah) this.f12690n).f7188b.e);
            default:
                Q0.j a8 = ((C0657fl) this.e).a();
                Iq a9 = ((Ah) this.f12683f).a();
                C1188rr c1188rr = (C1188rr) this.f12680b.e();
                C0388Wc c0388Wc = (C0388Wc) this.g;
                C0337Nf c0337Nf = new C0337Nf(((AC) c0388Wc.f10786b).e(), ((AC) c0388Wc.f10787c).e());
                Xn e = ((Yn) this.f12684h).e();
                C1311ui c1311ui = (C1311ui) this.f12681c.e();
                Eq eq2 = (Eq) ((C1518zC) this.f12685i).f15760a;
                C0679g6 a10 = ((C1090pg) this.f12686j).a();
                P2.j a11 = ((K1.h) this.f12687k).a();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                C0388Wc c0388Wc2 = (C0388Wc) this.f12688l;
                Map map = ((BC) c0388Wc2.f10786b).f15124a;
                Ct.C(c0250Ad2);
                C0920lm c0920lm = new C0920lm(map, c0250Ad2, new AbstractC1429xB(((Dh) c0388Wc2.f10787c).f7776b.e()));
                C0833jn c0833jn = (C0833jn) this.f12682d.e();
                C0388Wc c0388Wc3 = (C0388Wc) this.f12689m;
                Ct.C(c0250Ad2);
                C0385Vf c0385Vf = (C0385Vf) c0388Wc3.f10786b;
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7310b;
                Ct.C(c0250Ad3);
                return new C0653fh(a8, a9, c1188rr, c0337Nf, e, c1311ui, eq2, a10, a11, c0250Ad2, c0920lm, c0833jn, new Qq(c0250Ad2, new Qq(c0250Ad3, c0250Ad2, ((C1045of) c0385Vf.f10692b).c(), 18, false), (C1188rr) ((C1430xC) c0388Wc3.f10787c).e(), 19, false), ((Pj) this.f12690n).a());
        }
    }

    public C0826jg(C0657fl c0657fl, Ah ah, C1430xC c1430xC, C0388Wc c0388Wc, Yn yn, C1430xC c1430xC2, C1518zC c1518zC, C1090pg c1090pg, K1.h hVar, C0388Wc c0388Wc2, C1430xC c1430xC3, C0388Wc c0388Wc3, Pj pj) {
        this.e = c0657fl;
        this.f12683f = ah;
        this.f12680b = c1430xC;
        this.g = c0388Wc;
        this.f12684h = yn;
        this.f12681c = c1430xC2;
        this.f12685i = c1518zC;
        this.f12686j = c1090pg;
        this.f12687k = hVar;
        this.f12688l = c0388Wc2;
        this.f12682d = c1430xC3;
        this.f12689m = c0388Wc3;
        this.f12690n = pj;
    }
}

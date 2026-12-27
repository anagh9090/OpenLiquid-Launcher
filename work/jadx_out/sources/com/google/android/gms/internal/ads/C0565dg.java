package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.dg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0565dg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11864a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1474yC f11865b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1474yC f11866c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f11867d;
    public final CC e;

    /* renamed from: f, reason: collision with root package name */
    public final CC f11868f;
    public final CC g;

    public C0565dg(C0695gf c0695gf, C0739hf c0739hf, C1430xC c1430xC, C0825jf c0825jf, Ah ah, C0957mf c0957mf) {
        this.f11864a = 9;
        this.f11866c = c0695gf;
        this.f11865b = c0739hf;
        this.f11867d = c1430xC;
        this.e = c0825jf;
        this.f11868f = ah;
        this.g = c0957mf;
    }

    public C1360vn a() {
        return new C1360vn((C1528zf) ((C1518zC) this.f11865b).f15760a, (Context) this.f11867d.e(), (Executor) ((C1430xC) this.e).e(), (Rk) ((C1430xC) this.f11868f).e(), ((Ah) this.f11866c).a(), (InterfaceC1542zt) ((C1430xC) this.g).e());
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f11864a) {
            case 0:
                Context a6 = ((C0739hf) this.f11865b).a();
                com.google.android.gms.ads.internal.util.H a7 = ((C0695gf) this.f11866c).a();
                C0572dn c0572dn = (C0572dn) this.f11867d.e();
                Uk uk = (Uk) ((C1430xC) this.e).e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0521cg(a6, a7, c0572dn, uk, c0250Ad, (Wv) ((C1430xC) this.f11868f).e(), (ScheduledExecutorService) ((C1430xC) this.g).e());
            case 1:
                return new C1178rh(((C0739hf) this.f11865b).a(), ((Ah) this.f11868f).a(), ((C0957mf) this.g).a(), ((C0695gf) this.f11866c).a(), (El) this.f11867d.e(), (RunnableC1540zr) ((C1430xC) this.e).e());
            case 2:
                Context a8 = ((C0739hf) this.f11865b).a();
                C0339Ob c0339Ob = ((C0568dj) this.f11866c).f11888b;
                return new C0829jj(a8, (C0354Qe) c0339Ob.f9614m, ((C0435ah) this.e).a(), ((C0957mf) this.f11868f).a(), (EnumC1117q6) ((InterfaceC1474yC) this.g).e(), (C0485bn) this.f11867d.e());
            case 3:
                C1308uf c1308uf = (C1308uf) ((C1518zC) this.f11865b).f15760a;
                C1530zh a9 = ((Ah) this.f11866c).f7188b.a();
                Bi bi = ((Ci) this.e).f7515b;
                C1049oj c1049oj = ((C1093pj) this.f11868f).f13687b;
                C0742hi a10 = ((E7) this.g).a();
                Tn tn = (Tn) this.f11867d.e();
                C1308uf c1308uf2 = c1308uf.f14827b;
                C1530zh c1530zh = new C1530zh(a9);
                Yi yi = null;
                C0922lo c0922lo = new C0922lo(0, yi);
                C1049oj c1049oj2 = new C1049oj(12, a10, yi);
                C0922lo c0922lo2 = new C0922lo(19, yi);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14628l3)).booleanValue()) {
                    yi = new Yi();
                    yi.f11062l = tn;
                }
                Ct.J(Bi.class, bi);
                if (yi == null) {
                    yi = new Yi();
                }
                Ct.J(C1049oj.class, c1049oj);
                Ug ug = (Ug) new C1528zf(c1308uf2, c0922lo2, c1049oj, bi, c1530zh, yi, c0922lo, c1049oj2, null, null).f15870s0.e();
                Ct.C(ug);
                return ug;
            case 4:
                Context a11 = ((C0739hf) this.f11865b).a();
                Iq a12 = ((Ah) this.f11866c).a();
                C0431ad a13 = ((C0388Wc) this.g).a();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new C0527cm(a11, a12, a13, c0250Ad2, (ScheduledExecutorService) this.f11867d.e(), (Km) ((C1430xC) this.e).e(), (RunnableC1496yr) ((C1430xC) this.f11868f).e());
            case 5:
                return a();
            case 6:
                C1308uf c1308uf3 = (C1308uf) ((C1518zC) this.f11865b).f15760a;
                C1093pj c1093pj = (C1093pj) this.f11866c;
                C1530zh a14 = ((Ah) this.f11868f).f7188b.a();
                Ci ci = (Ci) this.g;
                return new Nn(c1308uf3, c1093pj.f13687b, a14, ci.f7515b, (Tn) this.f11867d.e(), (C0833jn) ((C1430xC) this.e).e());
            case 7:
                C1308uf c1308uf4 = (C1308uf) ((C1518zC) this.f11865b).f15760a;
                C1530zh a15 = ((Ah) this.f11866c).f7188b.a();
                C0966mo c0966mo = (C0966mo) this.f11868f;
                Ci ci2 = (Ci) this.g;
                return new Nn(c1308uf4, a15, c0966mo.f13165b, ci2.f7515b, (Tn) this.f11867d.e(), (C0833jn) ((C1430xC) this.e).e());
            case 8:
                C1308uf c1308uf5 = (C1308uf) ((C1518zC) this.f11865b).f15760a;
                C1530zh a16 = ((Ah) this.f11866c).f7188b.a();
                Ci ci3 = (Ci) this.f11868f;
                return new Nn(c1308uf5, a16, ci3.f7515b, ((Ah) this.g).f7188b.f15893d, (Tn) this.f11867d.e(), (C0833jn) ((C1430xC) this.e).e());
            case 9:
                com.google.android.gms.ads.internal.util.H a17 = ((C0695gf) this.f11866c).a();
                Context a18 = ((C0739hf) this.f11865b).a();
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new Mp(a17, a18, c0250Ad3, (ScheduledExecutorService) this.f11867d.e(), new C0533cs(((C0825jf) this.e).f12678b.a(), 6), ((Ah) this.f11868f).a(), ((C0957mf) this.g).a());
            case 10:
                return new Wp((Context) ((C1518zC) this.f11865b).f15760a, (Executor) this.f11867d.e(), (C1308uf) ((C1518zC) this.f11866c).f15760a, ((C1404wn) this.f11868f).a(), (Vp) ((C1430xC) this.e).e(), new Hq(), ((C0957mf) this.g).a());
            case 11:
                return new C1275tq((Context) ((C1518zC) this.f11865b).f15760a, (Executor) this.f11867d.e(), (C1308uf) ((C1518zC) this.f11866c).f15760a, ((C1404wn) this.g).a(), (C1187rq) ((C1430xC) this.e).e(), new Hq(), (Fq) ((C1430xC) this.f11868f).e());
            default:
                return new Lq((Qm) this.f11867d.e(), (Nr) ((C1430xC) this.e).e(), ((C0435ah) this.f11865b).a(), ((C0435ah) this.f11866c).f11344b.u(), (C0521cg) ((C1430xC) this.f11868f).e(), (RunnableC1496yr) ((C1430xC) this.g).e());
        }
    }

    public C0565dg(C0739hf c0739hf, C0695gf c0695gf, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4) {
        this.f11864a = 0;
        this.f11865b = c0739hf;
        this.f11866c = c0695gf;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
        this.f11868f = c1430xC3;
        this.g = c1430xC4;
    }

    public C0565dg(C0739hf c0739hf, Ah ah, C0388Wc c0388Wc, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3) {
        this.f11864a = 4;
        this.f11865b = c0739hf;
        this.f11866c = ah;
        this.g = c0388Wc;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
        this.f11868f = c1430xC3;
    }

    public C0565dg(C0739hf c0739hf, Ah ah, C0957mf c0957mf, C0695gf c0695gf, C1430xC c1430xC, C1430xC c1430xC2) {
        this.f11864a = 1;
        this.f11865b = c0739hf;
        this.f11868f = ah;
        this.g = c0957mf;
        this.f11866c = c0695gf;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
    }

    public C0565dg(C1430xC c1430xC, C1430xC c1430xC2, C0435ah c0435ah, C0435ah c0435ah2, C1430xC c1430xC3, C1430xC c1430xC4) {
        this.f11864a = 12;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
        this.f11865b = c0435ah;
        this.f11866c = c0435ah2;
        this.f11868f = c1430xC3;
        this.g = c1430xC4;
    }

    public /* synthetic */ C0565dg(InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, InterfaceC1474yC interfaceC1474yC3, InterfaceC1474yC interfaceC1474yC4, InterfaceC1474yC interfaceC1474yC5, C1430xC c1430xC, int i6) {
        this.f11864a = i6;
        this.f11865b = interfaceC1474yC;
        this.f11866c = interfaceC1474yC2;
        this.e = interfaceC1474yC3;
        this.f11868f = interfaceC1474yC4;
        this.g = interfaceC1474yC5;
        this.f11867d = c1430xC;
    }

    public C0565dg(C1518zC c1518zC, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, Ah ah, C1430xC c1430xC4) {
        this.f11864a = 5;
        this.f11865b = c1518zC;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
        this.f11868f = c1430xC3;
        this.f11866c = ah;
        this.g = c1430xC4;
    }

    public C0565dg(C1518zC c1518zC, C1430xC c1430xC, C1518zC c1518zC2, C1404wn c1404wn, C1430xC c1430xC2, C0957mf c0957mf) {
        this.f11864a = 10;
        this.f11865b = c1518zC;
        this.f11867d = c1430xC;
        this.f11866c = c1518zC2;
        this.f11868f = c1404wn;
        this.e = c1430xC2;
        this.g = c0957mf;
    }

    public C0565dg(C1518zC c1518zC, C1430xC c1430xC, C1518zC c1518zC2, C1404wn c1404wn, C1430xC c1430xC2, C1430xC c1430xC3) {
        this.f11864a = 11;
        this.f11865b = c1518zC;
        this.f11867d = c1430xC;
        this.f11866c = c1518zC2;
        this.g = c1404wn;
        this.e = c1430xC2;
        this.f11868f = c1430xC3;
    }

    public /* synthetic */ C0565dg(C1518zC c1518zC, InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, InterfaceC1474yC interfaceC1474yC3, C1430xC c1430xC, C1430xC c1430xC2, int i6) {
        this.f11864a = i6;
        this.f11865b = c1518zC;
        this.f11866c = interfaceC1474yC;
        this.f11868f = interfaceC1474yC2;
        this.g = interfaceC1474yC3;
        this.f11867d = c1430xC;
        this.e = c1430xC2;
    }
}

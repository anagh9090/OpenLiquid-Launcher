package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.yg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1485yg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15596a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f15597b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f15598c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f15599d;
    public final CC e;

    /* renamed from: f, reason: collision with root package name */
    public final CC f15600f;
    public final CC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f15601h;

    /* renamed from: i, reason: collision with root package name */
    public final CC f15602i;

    /* renamed from: j, reason: collision with root package name */
    public final CC f15603j;

    /* renamed from: k, reason: collision with root package name */
    public final CC f15604k;

    public C1485yg(C1003nh c1003nh, C1430xC c1430xC, C0260Bg c0260Bg, C0260Bg c0260Bg2, C0260Bg c0260Bg3, C0260Bg c0260Bg4, C1093pj c1093pj, C1430xC c1430xC2, C0484bm c0484bm, C1430xC c1430xC3) {
        this.e = c1003nh;
        this.f15597b = c1430xC;
        this.f15600f = c0260Bg;
        this.g = c0260Bg2;
        this.f15601h = c0260Bg3;
        this.f15602i = c0260Bg4;
        this.f15603j = c1093pj;
        this.f15598c = c1430xC2;
        this.f15604k = c0484bm;
        this.f15599d = c1430xC3;
    }

    public C1441xg a() {
        Q0.j a6 = ((C1003nh) this.e).a();
        Context context = (Context) this.f15597b.e();
        Aq aq = (Aq) ((C0260Bg) this.f15600f).f7341b.f22834n;
        Ct.C(aq);
        View view = (View) ((C0260Bg) this.g).f7341b.f22833m;
        Ct.C(view);
        C1956d c1956d = ((C0260Bg) this.f15601h).f7341b;
        Rg rg = (Rg) ((C0260Bg) this.f15602i).f7341b.f22832l;
        Kj kj = (Kj) ((C1093pj) this.f15603j).f13687b.f13419l;
        Ct.C(kj);
        return new C1441xg(a6, context, aq, view, (C0354Qe) c1956d.f22835o, rg, kj, (Ti) this.f15598c.e(), C1430xC.a(new C1264tf(2, (C0484bm) this.f15604k)), (Executor) this.f15599d.e());
    }

    public Qn b() {
        C1308uf c1308uf = (C1308uf) ((C1518zC) this.e).f15760a;
        C1530zh a6 = ((Ah) this.f15600f).f7188b.a();
        C0966mo c0966mo = (C0966mo) this.g;
        Ci ci = (Ci) this.f15601h;
        C1093pj c1093pj = (C1093pj) this.f15602i;
        return new Qn(c1308uf, a6, c0966mo.f13165b, ci.f7515b, c1093pj.f13687b, (C0742hi) ((Pg) this.f15603j).f9736b.f13419l, (FrameLayout) ((C0922lo) ((C0385Vf) this.f15604k).f10692b).f13024l, (C1223si) this.f15597b.e(), (Tn) this.f15598c.e(), (C0833jn) this.f15599d.e());
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f15596a) {
            case 0:
                return a();
            case 1:
                Qq qq = ((C0525ck) this.e).f11643b;
                Qq qq2 = ((C0525ck) this.f15600f).f11643b;
                Qq qq3 = ((C0525ck) this.g).f11643b;
                return new C0482bk((C0302Ia) qq.f9902n, (C0308Ja) qq2.f9901m, (InterfaceC0326Ma) qq3.f9900l, (Nh) this.f15597b.e(), (Ch) this.f15598c.e(), (Qi) this.f15599d.e(), (Context) ((C1430xC) this.f15601h).e(), ((C0435ah) this.f15602i).a(), ((C0957mf) this.f15603j).a(), ((Ah) this.f15604k).a());
            case 2:
                return new Fk((Ch) this.f15597b.e(), (Sh) this.f15598c.e(), (Yh) this.f15599d.e(), (C0480bi) ((C1430xC) this.e).e(), (C1179ri) ((C1430xC) this.f15600f).e(), (Qi) ((C1430xC) this.g).e(), (C0875kl) ((C1430xC) this.f15601h).e(), (Nr) ((C1430xC) this.f15602i).e(), (Qm) ((C1430xC) this.f15603j).e(), (C0521cg) ((C1430xC) this.f15604k).e());
            default:
                return b();
        }
    }

    public C1485yg(C0525ck c0525ck, C0525ck c0525ck2, C0525ck c0525ck3, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C0435ah c0435ah, C0957mf c0957mf, Ah ah) {
        this.e = c0525ck;
        this.f15600f = c0525ck2;
        this.g = c0525ck3;
        this.f15597b = c1430xC;
        this.f15598c = c1430xC2;
        this.f15599d = c1430xC3;
        this.f15601h = c1430xC4;
        this.f15602i = c0435ah;
        this.f15603j = c0957mf;
        this.f15604k = ah;
    }

    public C1485yg(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7, C1430xC c1430xC8, C1430xC c1430xC9, C1430xC c1430xC10) {
        this.f15597b = c1430xC;
        this.f15598c = c1430xC2;
        this.f15599d = c1430xC3;
        this.e = c1430xC4;
        this.f15600f = c1430xC5;
        this.g = c1430xC6;
        this.f15601h = c1430xC7;
        this.f15602i = c1430xC8;
        this.f15603j = c1430xC9;
        this.f15604k = c1430xC10;
    }

    public C1485yg(C1518zC c1518zC, Ah ah, C0966mo c0966mo, Ci ci, C1093pj c1093pj, Pg pg, C0385Vf c0385Vf, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3) {
        this.e = c1518zC;
        this.f15600f = ah;
        this.g = c0966mo;
        this.f15601h = ci;
        this.f15602i = c1093pj;
        this.f15603j = pg;
        this.f15604k = c0385Vf;
        this.f15597b = c1430xC;
        this.f15598c = c1430xC2;
        this.f15599d = c1430xC3;
    }
}

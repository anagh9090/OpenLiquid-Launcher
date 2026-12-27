package com.google.android.gms.internal.ads;

import B1.InterfaceC0050x;
import a2.C0162a;
import android.content.Context;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.pg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1090pg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13677a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f13678b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f13679c;

    /* renamed from: d, reason: collision with root package name */
    public final CC f13680d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final CC f13681f;

    public C1090pg(C0739hf c0739hf, C1430xC c1430xC, Rp rp, Rp rp2, Rp rp3) {
        this.f13677a = 15;
        this.f13679c = c0739hf;
        this.f13678b = c1430xC;
        this.f13680d = rp;
        this.e = rp2;
        this.f13681f = rp3;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.ads.g6, java.lang.Object] */
    public C0679g6 a() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        C0832jm a6 = ((C0825jf) this.f13679c).a();
        InterfaceC1342vC a7 = C1430xC.a(new C1264tf(2, (C1090pg) this.f13680d));
        RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f13678b.e();
        Context a8 = ((C0739hf) this.e).a();
        E1.a a9 = ((C0957mf) this.f13681f).a();
        ?? obj = new Object();
        obj.f12238k = c0250Ad;
        obj.f12239l = a6;
        obj.f12240m = a7;
        obj.f12241n = runnableC1540zr;
        obj.f12242o = a8;
        obj.f12243p = a9;
        return obj;
    }

    public Bh b() {
        return new Bh(((C0435ah) this.f13680d).a(), (String) ((C0435ah) this.e).f11344b.f9902n, (C0833jn) this.f13678b.e(), ((C0435ah) this.f13681f).f11344b.u(), (String) ((C1430xC) this.f13679c).e());
    }

    public Nm c() {
        return new Nm(((C0739hf) this.f13679c).a(), ((K1.h) this.f13680d).a(), (Km) this.f13678b.e(), ((C0388Wc) this.e).b(), ((C0695gf) this.f13681f).a());
    }

    public C1360vn d() {
        C1528zf c1528zf = (C1528zf) ((C1518zC) this.e).f15760a;
        C1360vn a6 = ((C0565dg) this.f13681f).a();
        Gh gh = (Gh) this.f13678b.e();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((C1430xC) this.f13679c).e();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new C1360vn(c1528zf, a6, gh, scheduledExecutorService, c0250Ad, (C0788il) ((C1430xC) this.f13680d).e());
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se;
        int i6;
        switch (this.f13677a) {
            case 0:
                return new C1046og((C1259ta) this.f13678b.e(), (C0958mg) ((C1430xC) this.f13679c).e(), (Executor) ((C1430xC) this.f13680d).e(), (C0914lg) ((C1430xC) this.e).e(), (C0162a) ((C1430xC) this.f13681f).e());
            case 1:
                Context a6 = ((C0739hf) this.f13679c).a();
                C1956d c1956d = ((C0260Bg) this.f13680d).f7341b;
                return new Mg(a6, (C0354Qe) c1956d.f22835o, ((C0435ah) this.e).a(), ((C0957mf) this.f13681f).a(), (C0485bn) this.f13678b.e());
            case 2:
                return b();
            case 3:
                C0281Eg c0281Eg = (C0281Eg) this.f13679c;
                C0475bd c0475bd = new C0475bd(c0281Eg.f7902b.a(), c0281Eg.f7903c.a().f8778f);
                Context a7 = ((C0739hf) this.f13680d).a();
                C0562dd c0562dd = (C0562dd) this.f13678b.e();
                C0354Qe c0354Qe = (C0354Qe) ((C0568dj) this.e).f11888b.f9614m;
                if (c0354Qe == null) {
                    viewTreeObserverOnGlobalLayoutListenerC0366Se = null;
                } else {
                    viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
                }
                return new C0961mj(c0475bd, a7, c0562dd, viewTreeObserverOnGlobalLayoutListenerC0366Se, (EnumC1117q6) ((InterfaceC1474yC) this.f13681f).e());
            case 4:
                Map e = ((AC) this.f13679c).e();
                Map e4 = ((AC) this.f13680d).e();
                Map e6 = ((AC) this.e).e();
                Kj kj = (Kj) ((C1093pj) this.f13681f).f13687b.f13419l;
                Ct.C(kj);
                return new C1005nj(e, e4, e6, this.f13678b, kj);
            case 5:
                Context a8 = ((C0739hf) this.f13679c).a();
                String packageName = ((C0739hf) ((C0484bm) this.f13680d).f11503b).a().getPackageName();
                Ct.C(packageName);
                E1.a a9 = ((C0957mf) ((CC) this.e)).a();
                EnumC1117q6 enumC1117q6 = (EnumC1117q6) this.f13681f.e();
                String str = (String) this.f13678b.e();
                C1073p6 c1073p6 = new C1073p6(new com.bumptech.glide.manager.w(a8, 4));
                G6 y5 = H6.y();
                int i7 = a9.f1051l;
                y5.e();
                H6.z((H6) y5.f8546l, i7);
                int i8 = a9.f1052m;
                y5.e();
                H6.A((H6) y5.f8546l, i8);
                if (true != a9.f1053n) {
                    i6 = 2;
                } else {
                    i6 = 0;
                }
                y5.e();
                H6.x((H6) y5.f8546l, i6);
                c1073p6.a(new androidx.work.impl.constraints.trackers.h(enumC1117q6, packageName, (H6) y5.b(), str));
                return c1073p6;
            case 6:
                return a();
            case 7:
                Context a10 = ((C0739hf) this.f13680d).a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                C0515ca c0515ca = new C0515ca(11);
                C1308uf c1308uf = (C1308uf) ((C0869kf) this.e).f12806b.f15760a;
                Ct.C(c1308uf);
                return new Am(a10, c0250Ad, c0515ca, c1308uf, new Cl(4, ((C1045of) ((C0385Vf) this.f13681f).f10692b).a()), (ArrayDeque) this.f13678b.e(), (RunnableC1540zr) ((C1430xC) this.f13679c).e());
            case 8:
                return c();
            case 9:
                return d();
            case 10:
                C1308uf c1308uf2 = (C1308uf) ((C1518zC) this.f13680d).f15760a;
                C1530zh a11 = ((Ah) this.e).f7188b.a();
                Ci ci = (Ci) this.f13681f;
                return new Pn(c1308uf2, a11, ci.f7515b, (Tn) this.f13678b.e(), (C0833jn) ((C1430xC) this.f13679c).e());
            case 11:
                C0162a c0162a = (C0162a) this.f13678b.e();
                Vn vn = (Vn) this.f13681f;
                Qq qq = new Qq((Nq) vn.f10716b.e(), (Wk) vn.f10717c.e(), (C0875kl) vn.f10718d.e(), 22, false);
                C0833jn c0833jn = (C0833jn) ((C1430xC) this.f13679c).e();
                Nr nr = (Nr) ((C1430xC) this.f13680d).e();
                Tn tn = (Tn) ((Yi) this.e).f11062l;
                if (tn == null) {
                    return new Tn(c0162a, qq, c0833jn, nr);
                }
                return tn;
            case 12:
                return new C0878ko((Context) this.f13678b.e(), (C1528zf) ((C1518zC) this.e).f15760a, (C1188rr) ((C1430xC) this.f13679c).e(), (Wv) ((C1430xC) this.f13680d).e(), (B7) ((C0966mo) this.f13681f).f13165b.f13024l);
            case 13:
                return new BinderC1361vo((Context) this.f13678b.e(), (InterfaceC0050x) ((C1093pj) this.f13680d).f13687b.f13420m, ((Ah) this.e).a(), ((C1485yg) ((C0385Vf) this.f13681f).f10692b).a(), (C0875kl) ((C1430xC) this.f13679c).e());
            case 14:
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new Bp(c0250Ad2, (ScheduledExecutorService) this.f13678b.e(), (String) this.f13680d.e(), (Context) ((C1430xC) this.f13679c).e(), ((Ah) this.e).a(), (C1308uf) ((C1518zC) this.f13681f).f15760a);
            case 15:
                C0515ca c0515ca2 = new C0515ca(13);
                Context a12 = ((C0739hf) this.f13679c).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f13678b.e();
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                E1.h hVar = ((Rp) this.f13680d).f10022b;
                return new Op(c0515ca2, a12, scheduledExecutorService, c0250Ad3, hVar.f1070k, ((C0910lc) ((Rp) this.e).f10022b.f1071l).f12941v, ((C0910lc) ((Rp) this.f13681f).f10022b.f1071l).f12940u);
            case 16:
                C1394wd c1394wd = (C1394wd) this.f13678b.e();
                boolean z5 = ((C0910lc) ((Rp) this.f13680d).f10022b.f1071l).f12930k.getBoolean("is_gbid");
                boolean z6 = ((C0910lc) ((Rp) this.e).f10022b.f1071l).f12940u;
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                Ct.C(((C0910lc) ((Rp) this.f13681f).f10022b.f1071l).f12933n);
                return new Op(c1394wd, z5, z6, c0250Ad4, (ScheduledExecutorService) ((C1430xC) this.f13679c).e());
            default:
                return new C1100pq((Context) ((C1518zC) this.e).f15760a, (Executor) this.f13678b.e(), (C1308uf) ((C1518zC) this.f13681f).f15760a, (Ao) ((C1430xC) this.f13679c).e(), (C1187rq) ((C1430xC) this.f13680d).e(), new Hq());
        }
    }

    public C1090pg(C0435ah c0435ah, C0435ah c0435ah2, C1430xC c1430xC, C0435ah c0435ah3, C1430xC c1430xC2) {
        this.f13677a = 2;
        this.f13680d = c0435ah;
        this.e = c0435ah2;
        this.f13678b = c1430xC;
        this.f13681f = c0435ah3;
        this.f13679c = c1430xC2;
    }

    public C1090pg(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5) {
        this.f13677a = 0;
        this.f13678b = c1430xC;
        this.f13679c = c1430xC2;
        this.f13680d = c1430xC3;
        this.e = c1430xC4;
        this.f13681f = c1430xC5;
    }

    public /* synthetic */ C1090pg(C1430xC c1430xC, InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, InterfaceC1474yC interfaceC1474yC3, C1430xC c1430xC2, int i6) {
        this.f13677a = i6;
        this.f13678b = c1430xC;
        this.f13680d = interfaceC1474yC;
        this.e = interfaceC1474yC2;
        this.f13681f = interfaceC1474yC3;
        this.f13679c = c1430xC2;
    }

    public C1090pg(C1430xC c1430xC, C1518zC c1518zC, C1430xC c1430xC2, C1430xC c1430xC3, C0966mo c0966mo) {
        this.f13677a = 12;
        this.f13678b = c1430xC;
        this.e = c1518zC;
        this.f13679c = c1430xC2;
        this.f13680d = c1430xC3;
        this.f13681f = c0966mo;
    }

    public C1090pg(C1430xC c1430xC, CC cc, C1430xC c1430xC2, Ah ah, C1518zC c1518zC) {
        this.f13677a = 14;
        this.f13678b = c1430xC;
        this.f13680d = cc;
        this.f13679c = c1430xC2;
        this.e = ah;
        this.f13681f = c1518zC;
    }

    public /* synthetic */ C1090pg(InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, C1430xC c1430xC, InterfaceC1474yC interfaceC1474yC3, InterfaceC1474yC interfaceC1474yC4, int i6) {
        this.f13677a = i6;
        this.f13679c = interfaceC1474yC;
        this.f13680d = interfaceC1474yC2;
        this.f13678b = c1430xC;
        this.e = interfaceC1474yC3;
        this.f13681f = interfaceC1474yC4;
    }

    public /* synthetic */ C1090pg(InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, InterfaceC1474yC interfaceC1474yC3, C1430xC c1430xC, C1430xC c1430xC2, int i6) {
        this.f13677a = i6;
        this.f13680d = interfaceC1474yC;
        this.e = interfaceC1474yC2;
        this.f13681f = interfaceC1474yC3;
        this.f13678b = c1430xC;
        this.f13679c = c1430xC2;
    }

    public C1090pg(C1518zC c1518zC, C0565dg c0565dg, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3) {
        this.f13677a = 9;
        this.e = c1518zC;
        this.f13681f = c0565dg;
        this.f13678b = c1430xC;
        this.f13679c = c1430xC2;
        this.f13680d = c1430xC3;
    }

    public C1090pg(AC ac, AC ac2, AC ac3, C1430xC c1430xC, C1093pj c1093pj) {
        this.f13677a = 4;
        this.f13679c = ac;
        this.f13680d = ac2;
        this.e = ac3;
        this.f13678b = c1430xC;
        this.f13681f = c1093pj;
    }

    public /* synthetic */ C1090pg(CC cc, InterfaceC1474yC interfaceC1474yC, CC cc2, CC cc3, C1430xC c1430xC, int i6) {
        this.f13677a = i6;
        this.f13679c = cc;
        this.f13680d = interfaceC1474yC;
        this.e = cc2;
        this.f13681f = cc3;
        this.f13678b = c1430xC;
    }

    public /* synthetic */ C1090pg(Object obj, C1430xC c1430xC, InterfaceC1474yC interfaceC1474yC, C1430xC c1430xC2, C1430xC c1430xC3, int i6) {
        this.f13677a = i6;
        this.e = obj;
        this.f13678b = c1430xC;
        this.f13681f = interfaceC1474yC;
        this.f13679c = c1430xC2;
        this.f13680d = c1430xC3;
    }
}

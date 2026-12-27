package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.C0240i;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import m3.C1956d;
import org.json.JSONArray;
import org.json.JSONObject;
import q3.C2030b;

/* loaded from: classes.dex */
public final /* synthetic */ class Yg implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11056a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11057b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11058c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11059d;

    public /* synthetic */ Yg(InterfaceC0615en interfaceC0615en, C1539zq c1539zq, Eq eq, Si si, int i6) {
        this.f11056a = i6;
        this.f11057b = interfaceC0615en;
        this.f11058c = c1539zq;
        this.f11059d = eq;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        View tk;
        Aq aq;
        switch (this.f11056a) {
            case 0:
                Sg sg = (Sg) obj;
                Zg zg = (Zg) this.f11057b;
                if (sg != null) {
                    ((C0031n) this.f11058c).mo6l(sg);
                }
                return At.a0((W2.a) this.f11059d, ((Long) AbstractC0769i8.f12459a.t()).longValue(), TimeUnit.MILLISECONDS, zg.f11211b);
            case 1:
                String str = (String) this.f11058c;
                JSONObject jSONObject = (JSONObject) this.f11059d;
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                C0812j9 c0812j9 = ((Dk) this.f11057b).f7803h;
                c0812j9.getClass();
                C0264Cd c0264Cd = new C0264Cd();
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                String uuid = UUID.randomUUID().toString();
                c0812j9.b(uuid, new C1295u9(c0264Cd, 0));
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", uuid);
                    jSONObject2.put("args", jSONObject);
                    interfaceC0306Ie.l(str, jSONObject2);
                } catch (Exception e) {
                    c0264Cd.c(e);
                }
                return c0264Cd;
            case 2:
                C1053on c1053on = (C1053on) this.f11057b;
                c1053on.getClass();
                Eq eq = (Eq) this.f11059d;
                C2030b c2030b = eq.f7933b;
                Iq iq = c1053on.f13432c;
                C1539zq c1539zq = (C1539zq) this.f11058c;
                final C0354Qe a6 = c1053on.f13431b.a(iq.e, c1539zq, (Bq) c2030b.f23488l);
                a6.w(c1539zq.f15939W);
                C0264Cd c0264Cd2 = new C0264Cd();
                C1076p9 c1076p9 = null;
                Qq qq = new Qq(eq, c1539zq, (String) null);
                C1076p9 c1076p92 = c1053on.f13434f;
                C0339Ob c0339Ob = new C0339Ob(15, new C1141qn(c1053on.e, c0264Cd2, c1539zq, a6, iq, c1053on.g, c1076p92, c1053on.f13435h), a6);
                J0.n nVar = new J0.n(c1539zq.f15944a0, 3);
                C1440xf c1440xf = c1053on.f13430a;
                C1352vf c1352vf = new C1352vf(c1440xf.f15375c, c1440xf.f15378d, qq, c0339Ob, nVar);
                C1430xC c1430xC = c1352vf.f14986J;
                Qk qk = (Qk) c1430xC.e();
                if (c1053on.g) {
                    c1076p9 = c1076p92;
                }
                qk.a(a6, false, c1076p9);
                c0264Cd2.b(c1352vf);
                final int i6 = 0;
                ((Nh) c1352vf.f15007w.e()).f1(new Oh() { // from class: com.google.android.gms.internal.ads.nn
                    @Override // com.google.android.gms.internal.ads.Oh
                    public final void s() {
                        switch (i6) {
                            case 0:
                                C0390We c0390We = a6.f9850k.f10198x;
                                if (c0390We != null) {
                                    c0390We.s0();
                                    return;
                                }
                                return;
                            case 1:
                                C0390We c0390We2 = a6.f9850k.f10198x;
                                if (c0390We2 != null) {
                                    c0390We2.s0();
                                    return;
                                }
                                return;
                            case 2:
                                C0390We c0390We3 = a6.f9850k.f10198x;
                                if (c0390We3 != null) {
                                    c0390We3.s0();
                                    return;
                                }
                                return;
                            default:
                                C0390We c0390We4 = a6.f9850k.f10198x;
                                if (c0390We4 != null) {
                                    c0390We4.s0();
                                    return;
                                }
                                return;
                        }
                    }
                }, AbstractC0257Bd.f7313f);
                Cq cq = c1539zq.f15976s;
                String str2 = cq.f7559a;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && ((C0485bn) c1352vf.f15005u.e()).c()) {
                    str2 = AbstractC0396Xe.b(str2, AbstractC0396Xe.a(c1539zq));
                }
                return At.X(Qk.b(a6, cq.f7560b, str2), new C1222sh(a6, c1539zq, c1352vf, 1), c1053on.f13433d);
            case 3:
                C1360vn c1360vn = (C1360vn) this.f11057b;
                c1360vn.getClass();
                C1539zq c1539zq2 = (C1539zq) this.f11059d;
                Context context = (Context) c1360vn.f15036c;
                B1.Y0 f6 = L.f(context, c1539zq2.f15980u);
                Eq eq2 = (Eq) this.f11058c;
                final C0354Qe a7 = ((Rk) c1360vn.f15037d).a(f6, c1539zq2, (Bq) eq2.f7933b.f23488l);
                a7.w(c1539zq2.f15939W);
                C1161r7 c1161r7 = AbstractC1293u7.Z6;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && c1539zq2.f15953g0) {
                    tk = Lg.a(context, a7, c1539zq2);
                } else {
                    tk = new Tk(context, a7, (C0240i) ((InterfaceC1542zt) c1360vn.g).a(c1539zq2));
                }
                Qq qq2 = new Qq(eq2, c1539zq2, (String) null);
                C0348Pe c0348Pe = new C0348Pe(a7);
                if (f6.f371s) {
                    aq = new Aq(-3, 0, true);
                } else {
                    aq = new Aq(f6.f367o, f6.f364l, false);
                }
                C1956d c1956d = new C1956d(tk, a7, c0348Pe, aq);
                C1528zf c1528zf = c1360vn.f15035b;
                C1484yf c1484yf = new C1484yf(c1528zf.f15837d, c1528zf.e, qq2, c1956d);
                C1430xC c1430xC2 = c1484yf.f15572K;
                ((Qk) c1430xC2.e()).a(a7, false, null);
                Nh nh = (Nh) c1484yf.f15594y.e();
                final int i7 = 1;
                Oh oh = new Oh() { // from class: com.google.android.gms.internal.ads.nn
                    @Override // com.google.android.gms.internal.ads.Oh
                    public final void s() {
                        switch (i7) {
                            case 0:
                                C0390We c0390We = a7.f9850k.f10198x;
                                if (c0390We != null) {
                                    c0390We.s0();
                                    return;
                                }
                                return;
                            case 1:
                                C0390We c0390We2 = a7.f9850k.f10198x;
                                if (c0390We2 != null) {
                                    c0390We2.s0();
                                    return;
                                }
                                return;
                            case 2:
                                C0390We c0390We3 = a7.f9850k.f10198x;
                                if (c0390We3 != null) {
                                    c0390We3.s0();
                                    return;
                                }
                                return;
                            default:
                                C0390We c0390We4 = a7.f9850k.f10198x;
                                if (c0390We4 != null) {
                                    c0390We4.s0();
                                    return;
                                }
                                return;
                        }
                    }
                };
                C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
                nh.f1(oh, c0250Ad);
                Cq cq2 = c1539zq2.f15976s;
                String str3 = cq2.f7559a;
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && ((C0485bn) c1484yf.f15592w.e()).c()) {
                    str3 = AbstractC0396Xe.b(str3, AbstractC0396Xe.a(c1539zq2));
                }
                C0264Cd b2 = Qk.b(a7, cq2.f7560b, str3);
                C0494bw c0494bw = b2.f7474k;
                boolean z5 = c1539zq2.f15929M;
                Executor executor = c1360vn.f15038f;
                if (z5) {
                    c0494bw.a(new RunnableC0295Gg(a7, 2), executor);
                }
                c0494bw.a(new Ym(3, c1360vn, a7), executor);
                return At.X(b2, new C0822jc(3, c1484yf), c0250Ad);
            case 4:
                return At.Q(Lg.a(((C1228sn) this.f11057b).f14153b, (View) this.f11058c, (C1539zq) this.f11059d));
            case 5:
                return At.Q(Lg.a(((C1536zn) this.f11057b).f15907b, (View) this.f11058c, (C1539zq) this.f11059d));
            case 6:
                Dn dn = (Dn) this.f11057b;
                dn.getClass();
                Eq eq3 = (Eq) this.f11059d;
                C2030b c2030b2 = eq3.f7933b;
                Iq iq2 = dn.f7822d;
                C1539zq c1539zq3 = (C1539zq) this.f11058c;
                final C0354Qe a8 = dn.f7821c.a(iq2.e, c1539zq3, (Bq) c2030b2.f23488l);
                a8.w(c1539zq3.f15939W);
                C0264Cd c0264Cd3 = new C0264Cd();
                C1076p9 c1076p93 = null;
                Qq qq3 = new Qq(eq3, c1539zq3, (String) null);
                C1076p9 c1076p94 = dn.g;
                C0266Cf a9 = ((C0273Df) dn.f7826j).a(qq3, new C0339Ob(15, new W4.d(dn.f7820b, dn.f7823f, c0264Cd3, c1539zq3, a8, iq2, dn.f7824h, c1076p94, dn.f7825i), a8));
                c0264Cd3.b(a9);
                final int i8 = 2;
                ((Nh) a9.f7505v.e()).f1(new Oh() { // from class: com.google.android.gms.internal.ads.nn
                    @Override // com.google.android.gms.internal.ads.Oh
                    public final void s() {
                        switch (i8) {
                            case 0:
                                C0390We c0390We = a8.f9850k.f10198x;
                                if (c0390We != null) {
                                    c0390We.s0();
                                    return;
                                }
                                return;
                            case 1:
                                C0390We c0390We2 = a8.f9850k.f10198x;
                                if (c0390We2 != null) {
                                    c0390We2.s0();
                                    return;
                                }
                                return;
                            case 2:
                                C0390We c0390We3 = a8.f9850k.f10198x;
                                if (c0390We3 != null) {
                                    c0390We3.s0();
                                    return;
                                }
                                return;
                            default:
                                C0390We c0390We4 = a8.f9850k.f10198x;
                                if (c0390We4 != null) {
                                    c0390We4.s0();
                                    return;
                                }
                                return;
                        }
                    }
                }, AbstractC0257Bd.f7313f);
                Cq cq3 = c1539zq3.f15976s;
                String str4 = cq3.f7559a;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && ((C0485bn) a9.f7503t.e()).c()) {
                    str4 = AbstractC0396Xe.b(str4, AbstractC0396Xe.a(c1539zq3));
                }
                C1430xC c1430xC3 = a9.f7486L;
                Qk qk2 = (Qk) c1430xC3.e();
                if (dn.f7824h) {
                    c1076p93 = c1076p94;
                }
                qk2.a(a8, true, c1076p93);
                return At.X(Qk.b(a8, cq3.f7560b, str4), new C1222sh(a8, c1539zq3, a9, 2), dn.e);
            case 7:
                JSONArray jSONArray = (JSONArray) obj;
                In in = (In) this.f11057b;
                in.getClass();
                if (jSONArray.length() == 0) {
                    return At.N(new Xl(3));
                }
                Eq eq4 = (Eq) this.f11058c;
                Iq iq3 = (Iq) eq4.f7932a.f11062l;
                C1539zq c1539zq4 = (C1539zq) this.f11059d;
                if (iq3.f8782k > 1) {
                    int length = jSONArray.length();
                    Iq iq4 = (Iq) eq4.f7932a.f11062l;
                    in.f8769d.b(Math.min(length, iq4.f8782k));
                    int i9 = iq4.f8782k;
                    ArrayList arrayList = new ArrayList(i9);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if (i10 < length) {
                            arrayList.add(in.c(eq4, c1539zq4, jSONArray.getJSONObject(i10)));
                        } else {
                            arrayList.add(At.N(new Xl(3)));
                        }
                    }
                    return At.Q(arrayList);
                }
                return At.X(in.c(eq4, c1539zq4, jSONArray.getJSONObject(0)), new C1375w1(9), in.f8767b);
            default:
                Dn dn2 = (Dn) this.f11057b;
                dn2.getClass();
                Eq eq5 = (Eq) this.f11059d;
                C2030b c2030b3 = eq5.f7933b;
                Iq iq5 = dn2.f7822d;
                C1539zq c1539zq5 = (C1539zq) this.f11058c;
                final C0354Qe a10 = dn2.f7821c.a(iq5.e, c1539zq5, (Bq) c2030b3.f23488l);
                a10.w(c1539zq5.f15939W);
                C0264Cd c0264Cd4 = new C0264Cd();
                C1076p9 c1076p95 = null;
                Qq qq4 = new Qq(eq5, c1539zq5, (String) null);
                C1076p9 c1076p96 = dn2.g;
                Kk kk = new Kk(new C0363Sb(dn2.f7820b, dn2.f7821c, iq5, dn2.f7823f, c1539zq5, c0264Cd4, a10, c1076p96, dn2.f7824h, dn2.f7825i), a10, 0);
                C0294Gf c0294Gf = (C0294Gf) dn2.f7826j;
                C0287Ff c0287Ff = new C0287Ff(c0294Gf.f8391c, c0294Gf.f8393d, qq4, kk);
                c0264Cd4.b(c0287Ff);
                a10.K0("/reward", new C0594e9(4, (Vi) c0287Ff.f8178K.e()));
                final int i11 = 3;
                ((Nh) c0287Ff.f8199v.e()).f1(new Oh() { // from class: com.google.android.gms.internal.ads.nn
                    @Override // com.google.android.gms.internal.ads.Oh
                    public final void s() {
                        switch (i11) {
                            case 0:
                                C0390We c0390We = a10.f9850k.f10198x;
                                if (c0390We != null) {
                                    c0390We.s0();
                                    return;
                                }
                                return;
                            case 1:
                                C0390We c0390We2 = a10.f9850k.f10198x;
                                if (c0390We2 != null) {
                                    c0390We2.s0();
                                    return;
                                }
                                return;
                            case 2:
                                C0390We c0390We3 = a10.f9850k.f10198x;
                                if (c0390We3 != null) {
                                    c0390We3.s0();
                                    return;
                                }
                                return;
                            default:
                                C0390We c0390We4 = a10.f9850k.f10198x;
                                if (c0390We4 != null) {
                                    c0390We4.s0();
                                    return;
                                }
                                return;
                        }
                    }
                }, AbstractC0257Bd.f7313f);
                C1430xC c1430xC4 = c0287Ff.f8179L;
                Qk qk3 = (Qk) c1430xC4.e();
                if (dn2.f7824h) {
                    c1076p95 = c1076p96;
                }
                qk3.a(a10, true, c1076p95);
                Cq cq4 = c1539zq5.f15976s;
                String str5 = cq4.f7559a;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && ((C0485bn) c0287Ff.f8197t.e()).c()) {
                    str5 = AbstractC0396Xe.b(str5, AbstractC0396Xe.a(c1539zq5));
                }
                return At.X(Qk.b(a10, cq4.f7560b, str5), new C1222sh(a10, c1539zq5, c0287Ff, 3), dn2.e);
        }
    }

    public /* synthetic */ Yg(Object obj, Object obj2, Object obj3, int i6) {
        this.f11056a = i6;
        this.f11057b = obj;
        this.f11058c = obj2;
        this.f11059d = obj3;
    }
}

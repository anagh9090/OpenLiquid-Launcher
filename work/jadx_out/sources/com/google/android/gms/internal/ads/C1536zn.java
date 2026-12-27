package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import m3.C1956d;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.zn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1536zn implements InterfaceC0877kn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15906a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Context f15907b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15908c;

    /* renamed from: d, reason: collision with root package name */
    public Object f15909d;
    public Object e;

    public C1536zn(Context context, E1.a aVar, C0273Df c0273Df, Wv wv) {
        this.f15907b = context;
        this.f15909d = aVar;
        this.f15908c = c0273Df;
        this.e = wv;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final Object a(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        View view;
        int i6 = 10;
        Object obj = this.f15908c;
        Object obj2 = null;
        int i7 = 12;
        int i8 = 3;
        boolean z5 = true;
        int i9 = 0;
        switch (this.f15906a) {
            case 0:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z6)).booleanValue() && c1539zq.f15953g0) {
                    try {
                        view = (View) d2.b.U2(((C0289Ga) this.e).d3());
                        C0289Ga c0289Ga = (C0289Ga) this.e;
                        Parcel f0 = c0289Ga.f0(c0289Ga.Q(), 2);
                        ClassLoader classLoader = AbstractC1467y5.f15509a;
                        if (f0.readInt() == 0) {
                            z5 = false;
                        }
                        f0.recycle();
                        if (view != null) {
                            if (z5) {
                                try {
                                    view = (View) At.Z(Tv.f10353l, new Yg(this, view, c1539zq, 5), AbstractC0257Bd.e).get();
                                } catch (InterruptedException | ExecutionException e) {
                                    throw new Exception(e);
                                }
                            }
                        } else {
                            throw new Exception(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                        }
                    } catch (RemoteException e4) {
                        throw new Exception(e4);
                    }
                } else {
                    view = (View) this.f15909d;
                }
                Qq qq = new Qq(eq, c1539zq, c0747hn.f12392a);
                C1956d c1956d = new C1956d(view, null, new C1448xn(c0747hn), (Aq) c1539zq.f15980u.get(0));
                C1528zf c1528zf = (C1528zf) obj;
                C1528zf c1528zf2 = c1528zf.e;
                C1484yf c1484yf = new C1484yf(c1528zf.f15837d, c1528zf2, qq, c1956d);
                ((Pi) c1484yf.f15571J.e()).i1(view);
                ((Bn) c0747hn.f12394c).H3(new BinderC0748ho((Ch) c1484yf.f15591v.e(), (Qi) c1484yf.f15563B.e(), (Nh) c1484yf.f15594y.e(), (Sh) c1484yf.f15589t.e(), c1484yf.g0(), (C1179ri) c1528zf2.U0.e(), (C0480bi) c1484yf.f15566E.e(), (C0437aj) c1484yf.f15567F.e(), (C1092pi) c1484yf.f15568G.e(), (Lh) c1484yf.f15569H.e()));
                return c1484yf.f0();
            case 1:
                C0273Df c0273Df = (C0273Df) obj;
                C0266Cf a6 = c0273Df.a(new Qq(eq, c1539zq, c0747hn.f12392a), new C0339Ob(15, new C1049oj(23, this, c0747hn), obj2));
                ((Qh) a6.f7494k.e()).f1(new C0409Zf(0, (Rq) c0747hn.f12393b), (Wv) this.e);
                ((Bn) c0747hn.f12394c).H3(new BinderC0791io((Ch) a6.f7509z.e(), (Qi) a6.f7477C.e(), (Nh) a6.f7505v.e(), (Sh) a6.f7508y.e(), (Uh) a6.f7478D.e(), (C1179ri) a6.e.f7739n1.e(), (C0480bi) a6.f7480F.e(), (C0437aj) a6.f7481G.e(), (C1092pi) a6.f7482H.e(), (Lh) a6.f7484J.e()));
                return a6.f0();
            default:
                if (((Iq) eq.f7932a.f11062l).g.contains(Integer.toString(6))) {
                    Gj S5 = Gj.S((InterfaceC0326Ma) this.f15909d);
                    Iq iq = (Iq) eq.f7932a.f11062l;
                    if (iq.g.contains(Integer.toString(S5.D()))) {
                        Qq qq2 = new Qq(eq, c1539zq, c0747hn.f12392a);
                        C0922lo c0922lo = new C0922lo(27, S5);
                        Qq qq3 = new Qq((C0308Ja) null, (C0302Ia) null, (InterfaceC0326Ma) this.f15909d);
                        C1089pf c1089pf = (C1089pf) obj;
                        C1089pf c1089pf2 = c1089pf.f13614c;
                        C0435ah c0435ah = new C0435ah(qq2, 0);
                        C1430xC c1430xC = c1089pf2.f13665v;
                        C1308uf c1308uf = c1089pf.f13611b;
                        H5 h52 = c1308uf.f14837h0;
                        C1430xC b2 = C1430xC.b(new C1354vh(c1430xC, c0435ah, i9));
                        C1430xC b6 = C1430xC.b(new C0741hh(b2, i7));
                        int i10 = DC.f7610c;
                        ArrayList arrayList = new ArrayList(1);
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(c1089pf2.f13584N0);
                        arrayList2.add(c1089pf2.f13586O0);
                        arrayList.add(b6);
                        C1430xC b7 = C1430xC.b(new Dh(new DC(arrayList, arrayList2), i8));
                        C1430xC b8 = C1430xC.b(AbstractC0821jb.f12663p);
                        C1430xC b9 = C1430xC.b(new E7(b8, c1308uf.f14829c, i6));
                        C0435ah c0435ah2 = new C0435ah(qq2, 3);
                        C0435ah c0435ah3 = new C0435ah(qq2, 2);
                        C0739hf c0739hf = c1308uf.g;
                        C1430xC b10 = C1430xC.b(new C0825jf(c0739hf, 12));
                        C1430xC b11 = C1430xC.b(AbstractC0821jb.f12669v);
                        C0695gf c0695gf = c1308uf.f14814P;
                        C1430xC c1430xC2 = c1308uf.f14815Q;
                        C1430xC c1430xC3 = c1308uf.f14831d;
                        C1430xC b12 = C1430xC.b(new C0565dg(c1308uf.f14802D, c1308uf.f14803E, c0435ah, c0435ah3, C1430xC.b(new C0565dg(c0739hf, c0695gf, b10, b11, c1430xC2, c1430xC3)), c1089pf2.e));
                        Lj lj = new Lj(2);
                        Lj lj2 = new Lj(0);
                        C1430xC c1430xC4 = c1089pf2.e;
                        C1430xC b13 = C1430xC.b(new C0826jg(c0739hf, c1308uf.f14829c, c1430xC3, c0435ah2, c0435ah, c1089pf2.f13676z0, b12, lj, lj2, c1308uf.f14800B, c1089pf2.f13568F0, c1430xC4, c1089pf2.f13594S0));
                        C0741hh c0741hh = new C0741hh(b13, 1);
                        C0741hh c0741hh2 = new C0741hh(C1430xC.b(new C0388Wc(c0435ah, c1308uf.f14812N, 3)), 18);
                        ArrayList arrayList3 = new ArrayList(4);
                        ArrayList arrayList4 = new ArrayList(2);
                        arrayList3.add(c1089pf2.f13588P0);
                        arrayList4.add(c1089pf2.f13590Q0);
                        arrayList4.add(c1089pf2.f13592R0);
                        arrayList3.add(b9);
                        arrayList3.add(c0741hh);
                        arrayList3.add(c0741hh2);
                        C1430xC b14 = C1430xC.b(new Dh(new DC(arrayList3, arrayList4), 4));
                        C0739hf c0739hf2 = c1308uf.g;
                        H5 h53 = AbstractC0821jb.f12666s;
                        C1430xC b15 = C1430xC.b(new C0657fl(c0739hf2, c1308uf.f14826a0, c1308uf.f14860x, c0435ah2, c0435ah, c1308uf.f14802D, h53));
                        C1430xC b16 = C1430xC.b(new C0741hh(b15, 10));
                        C1430xC b17 = C1430xC.b(new E7(b8, c1308uf.f14829c, 9));
                        int i11 = 0;
                        C1430xC b18 = C1430xC.b(new C0741hh(C1430xC.b(new C0827jh(c1308uf.f14821W, c1089pf2.f13617d, i11)), 8));
                        C0741hh c0741hh3 = new C0741hh(b13, i11);
                        ArrayList arrayList5 = new ArrayList(5);
                        ArrayList arrayList6 = new ArrayList(3);
                        arrayList5.add(c1089pf2.f13596T0);
                        arrayList5.add(c1089pf2.U0);
                        arrayList6.add(c1089pf2.f13599V0);
                        arrayList6.add(c1089pf2.f13601W0);
                        arrayList5.add(b16);
                        arrayList5.add(b17);
                        arrayList6.add(b18);
                        arrayList5.add(c0741hh3);
                        C1430xC b19 = C1430xC.b(new Dh(new DC(arrayList5, arrayList6), 0));
                        C1430xC b20 = C1430xC.b(new C0741hh(b15, 11));
                        C1430xC b21 = C1430xC.b(new E7(b8, c1308uf.f14829c, 12));
                        C1430xC b22 = C1430xC.b(new E7(b8, c1308uf.f14829c, 15));
                        C1430xC b23 = C1430xC.b(GA.f8271A);
                        C0655fj c0655fj = new C0655fj(b23, 6);
                        ArrayList arrayList7 = new ArrayList(2);
                        ArrayList arrayList8 = new ArrayList(1);
                        arrayList8.add(c1089pf2.f13613b1);
                        arrayList7.add(b22);
                        arrayList7.add(c0655fj);
                        C0695gf c0695gf2 = new C0695gf(C1430xC.b(new C0388Wc(new DC(arrayList7, arrayList8), c0435ah, 11)), 19);
                        C0741hh c0741hh4 = new C0741hh(b13, 3);
                        ArrayList arrayList9 = new ArrayList(6);
                        ArrayList arrayList10 = new ArrayList(2);
                        arrayList9.add(c1089pf2.f13603X0);
                        arrayList9.add(c1089pf2.f13605Y0);
                        arrayList10.add(c1089pf2.f13607Z0);
                        arrayList10.add(c1089pf2.f13610a1);
                        arrayList9.add(b20);
                        arrayList9.add(b21);
                        arrayList9.add(c0695gf2);
                        arrayList9.add(c0741hh4);
                        C1430xC b24 = C1430xC.b(new Dh(new DC(arrayList9, arrayList10), 2));
                        C0741hh c0741hh5 = new C0741hh(b13, 5);
                        ArrayList arrayList11 = new ArrayList(1);
                        ArrayList arrayList12 = new ArrayList(1);
                        arrayList12.add(c1089pf2.f13616c1);
                        arrayList11.add(c0741hh5);
                        C1430xC b25 = C1430xC.b(new Dh(new DC(arrayList11, arrayList12), 18));
                        C0695gf c0695gf3 = new C0695gf(C1430xC.b(new C1354vh(c0435ah, c1308uf.f14803E)), 29);
                        ArrayList arrayList13 = new ArrayList(1);
                        new ArrayList(1).add(c1089pf2.f13619d1);
                        arrayList13.add(c0695gf3);
                        C1430xC b26 = C1430xC.b(new E7(b8, c1308uf.f14829c, 16));
                        ArrayList arrayList14 = new ArrayList(1);
                        ArrayList arrayList15 = new ArrayList(1);
                        arrayList15.add(c1089pf2.f13621e1);
                        arrayList14.add(b26);
                        C1430xC b27 = C1430xC.b(new Dh(new DC(arrayList14, arrayList15), 19));
                        C1430xC b28 = C1430xC.b(new C0741hh(b2, 13));
                        C0741hh c0741hh6 = new C0741hh(b13, 4);
                        ArrayList arrayList16 = new ArrayList(6);
                        ArrayList arrayList17 = new ArrayList(4);
                        arrayList16.add(c1089pf2.f13623f1);
                        arrayList17.add(c1089pf2.f13625g1);
                        arrayList16.add(c1089pf2.h1);
                        arrayList16.add(c1089pf2.f13630i1);
                        arrayList17.add(c1089pf2.j1);
                        arrayList17.add(c1089pf2.f13635k1);
                        arrayList17.add(c1089pf2.f13638l1);
                        arrayList16.add(c1089pf2.m1);
                        arrayList16.add(b28);
                        arrayList16.add(c0741hh6);
                        C1430xC b29 = C1430xC.b(new Dh(new DC(arrayList16, arrayList17), 5));
                        C0741hh c0741hh7 = new C0741hh(C1430xC.b(new C0695gf(b14, 18)), 7);
                        C1430xC b30 = C1430xC.b(new E7(b8, c1308uf.f14829c, 14));
                        ArrayList arrayList18 = new ArrayList(2);
                        ArrayList arrayList19 = new ArrayList(1);
                        arrayList19.add(c1089pf2.f13652q1);
                        arrayList18.add(c0741hh7);
                        arrayList18.add(b30);
                        C1430xC b31 = C1430xC.b(new Dh(new DC(arrayList18, arrayList19), 9));
                        C0385Vf c0385Vf = new C0385Vf(12, c0922lo);
                        C0388Wc c0388Wc = new C0388Wc(new C1444xj(c0385Vf, 1), c1308uf.f14829c, 14);
                        ArrayList arrayList20 = new ArrayList(1);
                        ArrayList arrayList21 = new ArrayList(1);
                        arrayList21.add(c1089pf2.f13655r1);
                        arrayList20.add(c0388Wc);
                        C1430xC b32 = C1430xC.b(new Dh(new DC(arrayList20, arrayList21), 23));
                        C1430xC b33 = C1430xC.b(new C0741hh(b15, 9));
                        ArrayList arrayList22 = new ArrayList(1);
                        List list = Collections.EMPTY_LIST;
                        arrayList22.add(b33);
                        C1430xC b34 = C1430xC.b(new Dh(new DC(arrayList22, list), 12));
                        C1430xC b35 = C1430xC.b(new E7(b8, c1308uf.f14829c, 11));
                        C0741hh c0741hh8 = new C0741hh(b13, 2);
                        ArrayList arrayList23 = new ArrayList(2);
                        ArrayList arrayList24 = new ArrayList(1);
                        arrayList24.add(c1089pf2.f13658s1);
                        arrayList23.add(b35);
                        arrayList23.add(c0741hh8);
                        Dh dh = new Dh(new DC(arrayList23, arrayList24), 1);
                        C1430xC b36 = C1430xC.b(new C0741hh(b15, 6));
                        ArrayList arrayList25 = new ArrayList(1);
                        List list2 = Collections.EMPTY_LIST;
                        arrayList25.add(b36);
                        C1430xC b37 = C1430xC.b(new C0400Yc(dh, new DC(arrayList25, list2), c1308uf.f14831d, 8));
                        C0435ah c0435ah4 = new C0435ah(qq2, 1);
                        C1090pg c1090pg = new C1090pg(c0435ah, c0435ah4, c1089pf2.f13673y, c0435ah3, c1089pf2.f13622f);
                        ArrayList arrayList26 = new ArrayList(1);
                        ArrayList arrayList27 = new ArrayList(1);
                        arrayList27.add(c1089pf2.f13664u1);
                        arrayList26.add(c1089pf2.f13667v1);
                        C1003nh c1003nh = new C1003nh(c0435ah2, c0435ah, b7, b29, c1089pf2.f13661t1, c1090pg, b8, new Dh(new DC(arrayList26, arrayList27), 6), b25);
                        C0655fj c0655fj2 = new C0655fj(C1430xC.b(new C1485yg(new C0525ck(qq3, 0), new C0525ck(qq3, 1), new C0525ck(qq3, 2), b24, b19, b27, c1089pf2.f13665v, c0435ah, c1308uf.f14840j, c1089pf2.f13617d)), 7);
                        C1430xC b38 = C1430xC.b(new C1177rg(c0435ah, 1));
                        Lj lj3 = new Lj(3);
                        Lj lj4 = new Lj(4);
                        C1430xC b39 = C1430xC.b(new C0385Vf(11, new C1444xj(c0385Vf, 0)));
                        Ah ah = c1089pf2.f13617d;
                        C0695gf c0695gf4 = c1308uf.f14814P;
                        C1430xC c1430xC5 = c1308uf.f14829c;
                        Pj pj = new Pj(c0695gf4, ah, b38, c0385Vf, lj3, lj4, c1430xC5, b39);
                        C0484bm c0484bm = new C0484bm();
                        C1430xC b40 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 1));
                        C1430xC b41 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 0));
                        C1430xC b42 = C1430xC.b(new K1.k((InterfaceC1474yC) c0435ah4, (InterfaceC1474yC) c0484bm, (InterfaceC1474yC) c0385Vf, c1308uf.f14860x, 9));
                        C1430xC b43 = C1430xC.b(new C0388Wc(c0484bm, c0385Vf, 17));
                        C0739hf c0739hf3 = c1308uf.g;
                        C0484bm.a(c0484bm, C1430xC.b(new Dj(c1003nh, c1430xC5, c0385Vf, c0655fj2, pj, b38, c1089pf2.f13587P, b40, b41, b42, b43, C1430xC.b(new K1.k(c0739hf3, c0385Vf, pj, c0484bm, 8)), new C0281Eg(c0739hf3, c1089pf2.f13617d, 2), c1308uf.f14800B, c1308uf.f14840j, c0739hf3, b39, b23, c1308uf.f14849n0)));
                        ((Bn) c0747hn.f12394c).H3(new BinderC0748ho((Ch) b19.e(), (Qi) b27.e(), (Nh) b24.e(), (Sh) b14.e(), (Uh) b29.e(), (C1179ri) c1089pf2.f13649p1.e(), (C0480bi) b31.e(), (C0437aj) b32.e(), (C1092pi) b34.e(), (Lh) b37.e()));
                        return (Cj) c0484bm.e();
                    }
                    throw new Xl(1, "No corresponding native ad listener");
                }
                throw new Xl(2, "Unified must be used for RTB.");
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final void b(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        switch (this.f15906a) {
            case 0:
                Object obj = c0747hn.f12393b;
                try {
                    ((InterfaceC0691gb) obj).R2(c1539zq.f15942Z);
                    boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z6)).booleanValue();
                    IInterface iInterface = c0747hn.f12394c;
                    Context context = this.f15907b;
                    JSONObject jSONObject = c1539zq.f15982v;
                    if (booleanValue && c1539zq.f15953g0) {
                        ((InterfaceC0691gb) obj).U1(c1539zq.f15937U, jSONObject.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(context), new BinderC1492yn(this, c0747hn), (InterfaceC0282Fa) iInterface, ((Iq) eq.f7932a.f11062l).e);
                        return;
                    } else {
                        ((InterfaceC0691gb) obj).c1(c1539zq.f15937U, jSONObject.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(context), new BinderC1492yn(this, c0747hn), (InterfaceC0282Fa) iInterface, ((Iq) eq.f7932a.f11062l).e);
                        return;
                    }
                } catch (RemoteException e) {
                    throw new Exception(e);
                }
            case 1:
                Rq rq = (Rq) c0747hn.f12393b;
                Iq iq = (Iq) eq.f7932a.f11062l;
                String jSONObject2 = c1539zq.f15982v.toString();
                String m02 = android.support.v4.media.session.i.m0(c1539zq.f15976s);
                Context context2 = this.f15907b;
                try {
                    rq.f10023a.P1(new d2.b(context2), iq.f8777d, jSONObject2, m02, (InterfaceC0282Fa) c0747hn.f12394c);
                    return;
                } finally {
                    Exception exc = new Exception(e);
                }
            default:
                Object obj2 = c0747hn.f12393b;
                try {
                    ((InterfaceC0691gb) obj2).R2(c1539zq.f15942Z);
                    int i6 = ((E1.a) this.e).f1052m;
                    int intValue = ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14693x1)).intValue();
                    IInterface iInterface2 = c0747hn.f12394c;
                    Context context3 = this.f15907b;
                    JSONObject jSONObject3 = c1539zq.f15982v;
                    if (i6 < intValue) {
                        ((InterfaceC0691gb) obj2).n0(c1539zq.f15937U, jSONObject3.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(context3), new Jn(this, c0747hn), (InterfaceC0282Fa) iInterface2);
                        return;
                    } else {
                        ((InterfaceC0691gb) obj2).h2(c1539zq.f15937U, jSONObject3.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(context3), new Jn(this, c0747hn), (InterfaceC0282Fa) iInterface2, ((Iq) eq.f7932a.f11062l).f8780i);
                        return;
                    }
                } catch (RemoteException e4) {
                    throw new Exception(e4);
                }
        }
    }

    public C1536zn(Context context, C1089pf c1089pf, E1.a aVar) {
        this.f15907b = context;
        this.f15908c = c1089pf;
        this.e = aVar;
    }

    public C1536zn(Context context, C1528zf c1528zf) {
        this.f15907b = context;
        this.f15908c = c1528zf;
    }
}

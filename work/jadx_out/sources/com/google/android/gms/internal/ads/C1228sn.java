package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0045u0;
import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import m3.C1956d;
import org.json.JSONObject;
import u1.C2149e;

/* renamed from: com.google.android.gms.internal.ads.sn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1228sn implements InterfaceC0877kn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14152a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f14153b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14154c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f14155d;

    public /* synthetic */ C1228sn(Context context, Object obj, Executor executor, int i6) {
        this.f14152a = i6;
        this.f14153b = context;
        this.f14154c = obj;
        this.f14155d = executor;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0bb2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        Exception exc;
        Rq rq;
        InterfaceC0326Ma interfaceC0326Ma;
        C0302Ia c0302Ia;
        C0308Ja c0308Ja;
        Gj gj;
        Gj gj2;
        Fj fj;
        C0308Ja c0308Ja2;
        Fj fj2;
        Gj gj3;
        Fj fj3;
        Gj gj4;
        Fj fj4;
        Eq eq2 = eq;
        Object obj = c0747hn.f12393b;
        try {
            C0302Ia P5 = ((Rq) obj).f10023a.P();
            Rq rq2 = (Rq) obj;
            InterfaceC0261Ca interfaceC0261Ca = rq2.f10023a;
            try {
                C0308Ja W3 = interfaceC0261Ca.W();
                try {
                    InterfaceC0326Ma k5 = interfaceC0261Ca.k();
                    if (k5 != null && d(eq2, 6)) {
                        rq = rq2;
                        interfaceC0326Ma = k5;
                        c0302Ia = P5;
                        c0308Ja = W3;
                        gj2 = Gj.S(k5);
                    } else if (P5 != null && d(eq2, 6)) {
                        try {
                            Parcel f0 = P5.f0(P5.Q(), 17);
                            InterfaceC0045u0 G32 = AbstractBinderC0043t0.G3(f0.readStrongBinder());
                            f0.recycle();
                            if (G32 == null) {
                                fj4 = null;
                            } else {
                                fj4 = new Fj(G32, null);
                            }
                            Parcel f02 = P5.f0(P5.Q(), 19);
                            InterfaceC1250t8 G33 = AbstractBinderC1206s8.G3(f02.readStrongBinder());
                            f02.recycle();
                            Parcel f03 = P5.f0(P5.Q(), 18);
                            InterfaceC1722a A22 = d2.b.A2(f03.readStrongBinder());
                            f03.recycle();
                            View view = (View) Gj.B(A22);
                            Parcel f04 = P5.f0(P5.Q(), 2);
                            String readString = f04.readString();
                            f04.recycle();
                            Parcel f05 = P5.f0(P5.Q(), 3);
                            ArrayList readArrayList = f05.readArrayList(AbstractC1467y5.f15509a);
                            f05.recycle();
                            Parcel f06 = P5.f0(P5.Q(), 4);
                            String readString2 = f06.readString();
                            f06.recycle();
                            Parcel f07 = P5.f0(P5.Q(), 15);
                            Bundle bundle = (Bundle) AbstractC1467y5.a(f07, Bundle.CREATOR);
                            f07.recycle();
                            Parcel f08 = P5.f0(P5.Q(), 6);
                            String readString3 = f08.readString();
                            f08.recycle();
                            View view2 = (View) Gj.B(P5.d3());
                            Parcel f09 = P5.f0(P5.Q(), 21);
                            InterfaceC1722a A23 = d2.b.A2(f09.readStrongBinder());
                            f09.recycle();
                            Parcel f010 = P5.f0(P5.Q(), 8);
                            String readString4 = f010.readString();
                            f010.recycle();
                            Parcel f011 = P5.f0(P5.Q(), 9);
                            String readString5 = f011.readString();
                            f011.recycle();
                            Parcel f012 = P5.f0(P5.Q(), 7);
                            double readDouble = f012.readDouble();
                            f012.recycle();
                            Parcel f013 = P5.f0(P5.Q(), 5);
                            InterfaceC1470y8 G34 = BinderC1031o8.G3(f013.readStrongBinder());
                            f013.recycle();
                            gj4 = Gj.A(fj4, G33, view, readString, readArrayList, readString2, bundle, readString3, view2, A23, readString4, readString5, readDouble, G34, null, 0.0f);
                        } catch (RemoteException unused) {
                            E1.k.j(5);
                            gj4 = null;
                        }
                        gj2 = gj4;
                        rq = rq2;
                        interfaceC0326Ma = k5;
                        c0302Ia = P5;
                        c0308Ja = W3;
                    } else if (P5 != null && d(eq2, 2)) {
                        try {
                            Parcel f014 = P5.f0(P5.Q(), 17);
                            InterfaceC0045u0 G35 = AbstractBinderC0043t0.G3(f014.readStrongBinder());
                            f014.recycle();
                            if (G35 == null) {
                                fj3 = null;
                            } else {
                                fj3 = new Fj(G35, null);
                            }
                            Parcel f015 = P5.f0(P5.Q(), 19);
                            InterfaceC1250t8 G36 = AbstractBinderC1206s8.G3(f015.readStrongBinder());
                            f015.recycle();
                            Parcel f016 = P5.f0(P5.Q(), 18);
                            InterfaceC1722a A24 = d2.b.A2(f016.readStrongBinder());
                            f016.recycle();
                            try {
                                View view3 = (View) Gj.B(A24);
                                Parcel f017 = P5.f0(P5.Q(), 2);
                                String readString6 = f017.readString();
                                f017.recycle();
                                Parcel f018 = P5.f0(P5.Q(), 3);
                                ArrayList readArrayList2 = f018.readArrayList(AbstractC1467y5.f15509a);
                                f018.recycle();
                                try {
                                    rq = rq2;
                                    try {
                                        Parcel f019 = P5.f0(P5.Q(), 4);
                                        String readString7 = f019.readString();
                                        f019.recycle();
                                        Parcel f020 = P5.f0(P5.Q(), 15);
                                        Bundle bundle2 = (Bundle) AbstractC1467y5.a(f020, Bundle.CREATOR);
                                        f020.recycle();
                                        try {
                                            interfaceC0326Ma = k5;
                                            try {
                                                Parcel f021 = P5.f0(P5.Q(), 6);
                                                String readString8 = f021.readString();
                                                f021.recycle();
                                                View view4 = (View) Gj.B(P5.d3());
                                                c0308Ja = W3;
                                                try {
                                                    Parcel f022 = P5.f0(P5.Q(), 21);
                                                    InterfaceC1722a A25 = d2.b.A2(f022.readStrongBinder());
                                                    f022.recycle();
                                                    Parcel f023 = P5.f0(P5.Q(), 8);
                                                    String readString9 = f023.readString();
                                                    f023.recycle();
                                                    Parcel f024 = P5.f0(P5.Q(), 9);
                                                    String readString10 = f024.readString();
                                                    f024.recycle();
                                                    Parcel f025 = P5.f0(P5.Q(), 7);
                                                    double readDouble2 = f025.readDouble();
                                                    f025.recycle();
                                                    Parcel f026 = P5.f0(P5.Q(), 5);
                                                    InterfaceC1470y8 G37 = BinderC1031o8.G3(f026.readStrongBinder());
                                                    f026.recycle();
                                                    gj3 = new Gj();
                                                    c0302Ia = P5;
                                                    try {
                                                        gj3.f8438a = 2;
                                                        gj3.f8439b = fj3;
                                                        gj3.f8440c = G36;
                                                        gj3.f8441d = view3;
                                                        gj3.u("headline", readString6);
                                                        gj3.e = readArrayList2;
                                                        gj3.u("body", readString7);
                                                        gj3.f8443h = bundle2;
                                                        gj3.u("call_to_action", readString8);
                                                        gj3.f8450o = view4;
                                                        gj3.f8452q = A25;
                                                        gj3.u("store", readString9);
                                                        gj3.u("price", readString10);
                                                        gj3.f8453r = readDouble2;
                                                        gj3.f8454s = G37;
                                                    } catch (RemoteException unused2) {
                                                        E1.k.j(5);
                                                        gj3 = null;
                                                        eq2 = eq;
                                                        gj2 = gj3;
                                                        if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                                                        }
                                                    }
                                                } catch (RemoteException unused3) {
                                                    c0302Ia = P5;
                                                }
                                            } catch (RemoteException unused4) {
                                                c0302Ia = P5;
                                                c0308Ja = W3;
                                                E1.k.j(5);
                                                gj3 = null;
                                                eq2 = eq;
                                                gj2 = gj3;
                                                if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                                                }
                                            }
                                        } catch (RemoteException unused5) {
                                            interfaceC0326Ma = k5;
                                        }
                                    } catch (RemoteException unused6) {
                                        interfaceC0326Ma = k5;
                                        c0302Ia = P5;
                                        c0308Ja = W3;
                                        E1.k.j(5);
                                        gj3 = null;
                                        eq2 = eq;
                                        gj2 = gj3;
                                        if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                                        }
                                    }
                                } catch (RemoteException unused7) {
                                    rq = rq2;
                                }
                            } catch (RemoteException unused8) {
                                rq = rq2;
                                interfaceC0326Ma = k5;
                            }
                        } catch (RemoteException unused9) {
                            rq = rq2;
                        }
                        eq2 = eq;
                        gj2 = gj3;
                    } else {
                        rq = rq2;
                        interfaceC0326Ma = k5;
                        c0302Ia = P5;
                        eq2 = eq;
                        if (W3 != null && d(eq2, 6)) {
                            try {
                                c0308Ja2 = W3;
                            } catch (RemoteException unused10) {
                                c0308Ja2 = W3;
                            }
                            try {
                                Parcel f027 = c0308Ja2.f0(W3.Q(), 16);
                                InterfaceC0045u0 G38 = AbstractBinderC0043t0.G3(f027.readStrongBinder());
                                f027.recycle();
                                if (G38 == null) {
                                    fj2 = null;
                                } else {
                                    fj2 = new Fj(G38, null);
                                }
                                Parcel f028 = c0308Ja2.f0(c0308Ja2.Q(), 19);
                                InterfaceC1250t8 G39 = AbstractBinderC1206s8.G3(f028.readStrongBinder());
                                f028.recycle();
                                Parcel f029 = c0308Ja2.f0(c0308Ja2.Q(), 15);
                                InterfaceC1722a A26 = d2.b.A2(f029.readStrongBinder());
                                f029.recycle();
                                View view5 = (View) Gj.B(A26);
                                Parcel f030 = c0308Ja2.f0(c0308Ja2.Q(), 2);
                                String readString11 = f030.readString();
                                f030.recycle();
                                Parcel f031 = c0308Ja2.f0(c0308Ja2.Q(), 3);
                                ArrayList readArrayList3 = f031.readArrayList(AbstractC1467y5.f15509a);
                                f031.recycle();
                                Parcel f032 = c0308Ja2.f0(c0308Ja2.Q(), 4);
                                String readString12 = f032.readString();
                                f032.recycle();
                                Parcel f033 = c0308Ja2.f0(c0308Ja2.Q(), 13);
                                Bundle bundle3 = (Bundle) AbstractC1467y5.a(f033, Bundle.CREATOR);
                                f033.recycle();
                                Parcel f034 = c0308Ja2.f0(c0308Ja2.Q(), 6);
                                String readString13 = f034.readString();
                                f034.recycle();
                                View view6 = (View) Gj.B(c0308Ja2.d3());
                                Parcel f035 = c0308Ja2.f0(c0308Ja2.Q(), 21);
                                InterfaceC1722a A27 = d2.b.A2(f035.readStrongBinder());
                                f035.recycle();
                                Parcel f036 = c0308Ja2.f0(c0308Ja2.Q(), 5);
                                InterfaceC1470y8 G310 = BinderC1031o8.G3(f036.readStrongBinder());
                                f036.recycle();
                                Parcel f037 = c0308Ja2.f0(c0308Ja2.Q(), 7);
                                String readString14 = f037.readString();
                                f037.recycle();
                                gj2 = Gj.A(fj2, G39, view5, readString11, readArrayList3, readString12, bundle3, readString13, view6, A27, null, null, -1.0d, G310, readString14, 0.0f);
                            } catch (RemoteException unused11) {
                                E1.k.j(5);
                                gj2 = null;
                                c0308Ja = c0308Ja2;
                                if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                                }
                            }
                            c0308Ja = c0308Ja2;
                        } else if (W3 != null && d(eq2, 1)) {
                            try {
                                Parcel f038 = W3.f0(W3.Q(), 16);
                                InterfaceC0045u0 G311 = AbstractBinderC0043t0.G3(f038.readStrongBinder());
                                f038.recycle();
                                if (G311 == null) {
                                    fj = null;
                                } else {
                                    fj = new Fj(G311, null);
                                }
                                Parcel f039 = W3.f0(W3.Q(), 19);
                                InterfaceC1250t8 G312 = AbstractBinderC1206s8.G3(f039.readStrongBinder());
                                f039.recycle();
                                Parcel f040 = W3.f0(W3.Q(), 15);
                                InterfaceC1722a A28 = d2.b.A2(f040.readStrongBinder());
                                f040.recycle();
                                View view7 = (View) Gj.B(A28);
                                Parcel f041 = W3.f0(W3.Q(), 2);
                                String readString15 = f041.readString();
                                f041.recycle();
                                Parcel f042 = W3.f0(W3.Q(), 3);
                                ArrayList readArrayList4 = f042.readArrayList(AbstractC1467y5.f15509a);
                                f042.recycle();
                                Parcel f043 = W3.f0(W3.Q(), 4);
                                String readString16 = f043.readString();
                                f043.recycle();
                                Parcel f044 = W3.f0(W3.Q(), 13);
                                Bundle bundle4 = (Bundle) AbstractC1467y5.a(f044, Bundle.CREATOR);
                                f044.recycle();
                                Parcel f045 = W3.f0(W3.Q(), 6);
                                String readString17 = f045.readString();
                                f045.recycle();
                                View view8 = (View) Gj.B(W3.d3());
                                Parcel f046 = W3.f0(W3.Q(), 21);
                                InterfaceC1722a A29 = d2.b.A2(f046.readStrongBinder());
                                f046.recycle();
                                Parcel f047 = W3.f0(W3.Q(), 7);
                                String readString18 = f047.readString();
                                f047.recycle();
                                Parcel f048 = W3.f0(W3.Q(), 5);
                                InterfaceC1470y8 G313 = BinderC1031o8.G3(f048.readStrongBinder());
                                f048.recycle();
                                Gj gj5 = new Gj();
                                c0308Ja = W3;
                                try {
                                    gj5.f8438a = 1;
                                    gj5.f8439b = fj;
                                    gj5.f8440c = G312;
                                    gj5.f8441d = view7;
                                    gj5.u("headline", readString15);
                                    gj5.e = readArrayList4;
                                    gj5.u("body", readString16);
                                    gj5.f8443h = bundle4;
                                    gj5.u("call_to_action", readString17);
                                    gj5.f8450o = view8;
                                    gj5.f8452q = A29;
                                    gj5.u("advertiser", readString18);
                                    gj5.f8455t = G313;
                                    gj = gj5;
                                } catch (RemoteException unused12) {
                                    E1.k.j(5);
                                    gj = null;
                                    eq2 = eq;
                                    gj2 = gj;
                                    if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                                    }
                                }
                            } catch (RemoteException unused13) {
                                c0308Ja = W3;
                            }
                            eq2 = eq;
                            gj2 = gj;
                        } else {
                            throw new Xl(1, "No native ad mappers");
                        }
                    }
                    if (!((Iq) eq2.f7932a.f11062l).g.contains(Integer.toString(gj2.D()))) {
                        Qq qq = new Qq(eq2, c1539zq, c0747hn.f12392a);
                        C0922lo c0922lo = new C0922lo(27, gj2);
                        Qq qq2 = new Qq(c0308Ja, c0302Ia, interfaceC0326Ma);
                        C1089pf c1089pf = (C1089pf) this.f14154c;
                        C1089pf c1089pf2 = c1089pf.f13614c;
                        C0435ah c0435ah = new C0435ah(qq, 0);
                        C1430xC c1430xC = c1089pf2.f13665v;
                        C1308uf c1308uf = c1089pf.f13611b;
                        H5 h52 = c1308uf.f14837h0;
                        C1430xC b2 = C1430xC.b(new C1354vh(c1430xC, c0435ah, 0));
                        C1430xC b6 = C1430xC.b(new C0741hh(b2, 12));
                        int i6 = DC.f7610c;
                        ArrayList arrayList = new ArrayList(1);
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(c1089pf2.f13584N0);
                        arrayList2.add(c1089pf2.f13586O0);
                        arrayList.add(b6);
                        C1430xC b7 = C1430xC.b(new Dh(new DC(arrayList, arrayList2), 3));
                        C1430xC b8 = C1430xC.b(AbstractC0821jb.f12663p);
                        C1430xC b9 = C1430xC.b(new E7(b8, c1308uf.f14829c, 10));
                        C0435ah c0435ah2 = new C0435ah(qq, 3);
                        C0435ah c0435ah3 = new C0435ah(qq, 2);
                        C0739hf c0739hf = c1308uf.g;
                        C1430xC b10 = C1430xC.b(new C0825jf(c0739hf, 12));
                        C1430xC b11 = C1430xC.b(AbstractC0821jb.f12669v);
                        C0695gf c0695gf = c1308uf.f14814P;
                        C1430xC c1430xC2 = c1308uf.f14815Q;
                        C1430xC c1430xC3 = c1308uf.f14831d;
                        C1430xC b12 = C1430xC.b(new C0826jg(c0739hf, c1308uf.f14829c, c1430xC3, c0435ah2, c0435ah, c1089pf2.f13676z0, C1430xC.b(new C0565dg(c1308uf.f14802D, c1308uf.f14803E, c0435ah, c0435ah3, C1430xC.b(new C0565dg(c0739hf, c0695gf, b10, b11, c1430xC2, c1430xC3)), c1089pf2.e)), new Lj(2), new Lj(0), c1308uf.f14800B, c1089pf2.f13568F0, c1089pf2.e, c1089pf2.f13594S0));
                        C0741hh c0741hh = new C0741hh(b12, 1);
                        C0741hh c0741hh2 = new C0741hh(C1430xC.b(new C0388Wc(c0435ah, c1308uf.f14812N, 3)), 18);
                        ArrayList arrayList3 = new ArrayList(4);
                        ArrayList arrayList4 = new ArrayList(2);
                        arrayList3.add(c1089pf2.f13588P0);
                        arrayList4.add(c1089pf2.f13590Q0);
                        arrayList4.add(c1089pf2.f13592R0);
                        arrayList3.add(b9);
                        arrayList3.add(c0741hh);
                        arrayList3.add(c0741hh2);
                        C1430xC b13 = C1430xC.b(new Dh(new DC(arrayList3, arrayList4), 4));
                        C1430xC b14 = C1430xC.b(new C0657fl(c1308uf.g, c1308uf.f14826a0, c1308uf.f14860x, c0435ah2, c0435ah, c1308uf.f14802D, AbstractC0821jb.f12666s));
                        C1430xC b15 = C1430xC.b(new C0741hh(b14, 10));
                        C1430xC b16 = C1430xC.b(new E7(b8, c1308uf.f14829c, 9));
                        C1430xC b17 = C1430xC.b(new C0741hh(C1430xC.b(new C0827jh(c1308uf.f14821W, c1089pf2.f13617d, 0)), 8));
                        C0741hh c0741hh3 = new C0741hh(b12, 0);
                        ArrayList arrayList5 = new ArrayList(5);
                        ArrayList arrayList6 = new ArrayList(3);
                        arrayList5.add(c1089pf2.f13596T0);
                        arrayList5.add(c1089pf2.U0);
                        arrayList6.add(c1089pf2.f13599V0);
                        arrayList6.add(c1089pf2.f13601W0);
                        arrayList5.add(b15);
                        arrayList5.add(b16);
                        arrayList6.add(b17);
                        arrayList5.add(c0741hh3);
                        C1430xC b18 = C1430xC.b(new Dh(new DC(arrayList5, arrayList6), 0));
                        C1430xC b19 = C1430xC.b(new C0741hh(b14, 11));
                        C1430xC b20 = C1430xC.b(new E7(b8, c1308uf.f14829c, 12));
                        C1430xC b21 = C1430xC.b(new E7(b8, c1308uf.f14829c, 15));
                        C1430xC b22 = C1430xC.b(GA.f8271A);
                        C0655fj c0655fj = new C0655fj(b22, 6);
                        ArrayList arrayList7 = new ArrayList(2);
                        ArrayList arrayList8 = new ArrayList(1);
                        arrayList8.add(c1089pf2.f13613b1);
                        arrayList7.add(b21);
                        arrayList7.add(c0655fj);
                        C0695gf c0695gf2 = new C0695gf(C1430xC.b(new C0388Wc(new DC(arrayList7, arrayList8), c0435ah, 11)), 19);
                        C0741hh c0741hh4 = new C0741hh(b12, 3);
                        ArrayList arrayList9 = new ArrayList(6);
                        ArrayList arrayList10 = new ArrayList(2);
                        arrayList9.add(c1089pf2.f13603X0);
                        arrayList9.add(c1089pf2.f13605Y0);
                        arrayList10.add(c1089pf2.f13607Z0);
                        arrayList10.add(c1089pf2.f13610a1);
                        arrayList9.add(b19);
                        arrayList9.add(b20);
                        arrayList9.add(c0695gf2);
                        arrayList9.add(c0741hh4);
                        C1430xC b23 = C1430xC.b(new Dh(new DC(arrayList9, arrayList10), 2));
                        C0741hh c0741hh5 = new C0741hh(b12, 5);
                        ArrayList arrayList11 = new ArrayList(1);
                        ArrayList arrayList12 = new ArrayList(1);
                        arrayList12.add(c1089pf2.f13616c1);
                        arrayList11.add(c0741hh5);
                        C1430xC b24 = C1430xC.b(new Dh(new DC(arrayList11, arrayList12), 18));
                        C0695gf c0695gf3 = new C0695gf(C1430xC.b(new C1354vh(c0435ah, c1308uf.f14803E)), 29);
                        ArrayList arrayList13 = new ArrayList(1);
                        new ArrayList(1).add(c1089pf2.f13619d1);
                        arrayList13.add(c0695gf3);
                        C1430xC b25 = C1430xC.b(new E7(b8, c1308uf.f14829c, 16));
                        ArrayList arrayList14 = new ArrayList(1);
                        ArrayList arrayList15 = new ArrayList(1);
                        arrayList15.add(c1089pf2.f13621e1);
                        arrayList14.add(b25);
                        C1430xC b26 = C1430xC.b(new Dh(new DC(arrayList14, arrayList15), 19));
                        C1430xC b27 = C1430xC.b(new C0741hh(b2, 13));
                        C0741hh c0741hh6 = new C0741hh(b12, 4);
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
                        arrayList16.add(b27);
                        arrayList16.add(c0741hh6);
                        C1430xC b28 = C1430xC.b(new Dh(new DC(arrayList16, arrayList17), 5));
                        C0741hh c0741hh7 = new C0741hh(C1430xC.b(new C0695gf(b13, 18)), 7);
                        C1430xC b29 = C1430xC.b(new E7(b8, c1308uf.f14829c, 14));
                        ArrayList arrayList18 = new ArrayList(2);
                        ArrayList arrayList19 = new ArrayList(1);
                        arrayList19.add(c1089pf2.f13652q1);
                        arrayList18.add(c0741hh7);
                        arrayList18.add(b29);
                        C1430xC b30 = C1430xC.b(new Dh(new DC(arrayList18, arrayList19), 9));
                        C0385Vf c0385Vf = new C0385Vf(12, c0922lo);
                        C0388Wc c0388Wc = new C0388Wc(new C1444xj(c0385Vf, 1), c1308uf.f14829c, 14);
                        ArrayList arrayList20 = new ArrayList(1);
                        ArrayList arrayList21 = new ArrayList(1);
                        arrayList21.add(c1089pf2.f13655r1);
                        arrayList20.add(c0388Wc);
                        C1430xC b31 = C1430xC.b(new Dh(new DC(arrayList20, arrayList21), 23));
                        C1430xC b32 = C1430xC.b(new C0741hh(b14, 9));
                        ArrayList arrayList22 = new ArrayList(1);
                        List list = Collections.EMPTY_LIST;
                        arrayList22.add(b32);
                        C1430xC b33 = C1430xC.b(new Dh(new DC(arrayList22, list), 12));
                        C1430xC b34 = C1430xC.b(new E7(b8, c1308uf.f14829c, 11));
                        C0741hh c0741hh8 = new C0741hh(b12, 2);
                        ArrayList arrayList23 = new ArrayList(2);
                        ArrayList arrayList24 = new ArrayList(1);
                        arrayList24.add(c1089pf2.f13658s1);
                        arrayList23.add(b34);
                        arrayList23.add(c0741hh8);
                        Dh dh = new Dh(new DC(arrayList23, arrayList24), 1);
                        C1430xC b35 = C1430xC.b(new C0741hh(b14, 6));
                        ArrayList arrayList25 = new ArrayList(1);
                        List list2 = Collections.EMPTY_LIST;
                        arrayList25.add(b35);
                        C1430xC b36 = C1430xC.b(new C0400Yc(dh, new DC(arrayList25, list2), c1308uf.f14831d, 8));
                        C0435ah c0435ah4 = new C0435ah(qq, 1);
                        C1090pg c1090pg = new C1090pg(c0435ah, c0435ah4, c1089pf2.f13673y, c0435ah3, c1089pf2.f13622f);
                        ArrayList arrayList26 = new ArrayList(1);
                        ArrayList arrayList27 = new ArrayList(1);
                        arrayList27.add(c1089pf2.f13664u1);
                        arrayList26.add(c1089pf2.f13667v1);
                        C1003nh c1003nh = new C1003nh(c0435ah2, c0435ah, b7, b28, c1089pf2.f13661t1, c1090pg, b8, new Dh(new DC(arrayList26, arrayList27), 6), b24);
                        C0655fj c0655fj2 = new C0655fj(C1430xC.b(new C1485yg(new C0525ck(qq2, 0), new C0525ck(qq2, 1), new C0525ck(qq2, 2), b23, b18, b26, c1089pf2.f13665v, c0435ah, c1308uf.f14840j, c1089pf2.f13617d)), 7);
                        C1430xC b37 = C1430xC.b(new C1177rg(c0435ah, 1));
                        Lj lj = new Lj(3);
                        Lj lj2 = new Lj(4);
                        C1430xC b38 = C1430xC.b(new C0385Vf(11, new C1444xj(c0385Vf, 0)));
                        Ah ah = c1089pf2.f13617d;
                        C0695gf c0695gf4 = c1308uf.f14814P;
                        C1430xC c1430xC4 = c1308uf.f14829c;
                        Pj pj = new Pj(c0695gf4, ah, b37, c0385Vf, lj, lj2, c1430xC4, b38);
                        C0484bm c0484bm = new C0484bm();
                        C1430xC b39 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 1));
                        C1430xC b40 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 0));
                        C1430xC b41 = C1430xC.b(new K1.k((InterfaceC1474yC) c0435ah4, (InterfaceC1474yC) c0484bm, (InterfaceC1474yC) c0385Vf, c1308uf.f14860x, 9));
                        C1430xC b42 = C1430xC.b(new C0388Wc(c0484bm, c0385Vf, 17));
                        C0739hf c0739hf2 = c1308uf.g;
                        C0484bm.a(c0484bm, C1430xC.b(new Dj(c1003nh, c1430xC4, c0385Vf, c0655fj2, pj, b37, c1089pf2.f13587P, b39, b40, b41, b42, C1430xC.b(new K1.k(c0739hf2, c0385Vf, pj, c0484bm, 8)), new C0281Eg(c0739hf2, c1089pf2.f13617d, 2), c1308uf.f14800B, c1308uf.f14840j, c0739hf2, b38, b22, c1308uf.f14849n0)));
                        ((Bn) c0747hn.f12394c).H3(new BinderC0791io((Ch) b18.e(), (Qi) b26.e(), (Nh) b23.e(), (Sh) b13.e(), (Uh) b28.e(), (C1179ri) c1089pf2.f13649p1.e(), (C0480bi) b30.e(), (C0437aj) b31.e(), (C1092pi) b33.e(), (Lh) b36.e()));
                        ((Qh) b7.e()).f1(new C0409Zf(0, rq), this.f14155d);
                        return (Cj) c0484bm.e();
                    }
                    throw new Xl(1, "No corresponding native ad listener");
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static final boolean d(Eq eq, int i6) {
        return ((Iq) eq.f7932a.f11062l).g.contains(Integer.toString(i6));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final Object a(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        Exception exc;
        View view;
        boolean z5;
        Executor executor = this.f14155d;
        Object obj = this.f14154c;
        switch (this.f14152a) {
            case 0:
                Qq qq = new Qq(eq, c1539zq, c0747hn.f12392a);
                C0339Ob c0339Ob = new C0339Ob(15, new C1184rn(c0747hn, 0), (Object) null);
                J0.n nVar = new J0.n(c1539zq.f15944a0, 3);
                C1440xf c1440xf = (C1440xf) obj;
                C1440xf c1440xf2 = c1440xf.f15378d;
                C1352vf c1352vf = new C1352vf(c1440xf.f15375c, c1440xf2, qq, c0339Ob, nVar);
                ((Qh) c1352vf.f14995k.e()).f1(new C0409Zf(0, (Rq) c0747hn.f12393b), (Wv) executor);
                ((Bn) c0747hn.f12394c).H3(new BinderC0791io((Ch) c1352vf.f14977A.e(), (Qi) c1352vf.f14979C.e(), (Nh) c1352vf.f15007w.e(), (Sh) c1352vf.f15010z.e(), (Uh) c1352vf.f14980D.e(), (C1179ri) c1440xf2.f15384f1.e(), (C0480bi) c1352vf.f14981E.e(), (C0437aj) c1352vf.f14982F.e(), (C1092pi) c1352vf.f14983G.e(), (Lh) c1352vf.f14985I.e()));
                return c1352vf.f0();
            case 1:
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z6)).booleanValue();
                Object obj2 = c0747hn.f12393b;
                if (booleanValue && c1539zq.f15953g0) {
                    try {
                        C0289Ga i6 = ((Rq) obj2).f10023a.i();
                        if (i6 != null) {
                            try {
                                view = (View) d2.b.U2(i6.d3());
                                Parcel f0 = i6.f0(i6.Q(), 2);
                                ClassLoader classLoader = AbstractC1467y5.f15509a;
                                if (f0.readInt() != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                f0.recycle();
                                if (view != null) {
                                    if (z5) {
                                        try {
                                            view = (View) At.Z(Tv.f10353l, new Yg(this, view, c1539zq, 4), AbstractC0257Bd.e).get();
                                        } catch (InterruptedException | ExecutionException e) {
                                            throw new Exception(e);
                                        }
                                    }
                                } else {
                                    throw new Exception(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                                }
                            } catch (RemoteException e4) {
                                throw new Exception(e4);
                            }
                        } else {
                            E1.k.e("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                            throw new Exception(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
                        }
                    } finally {
                    }
                } else {
                    try {
                        view = (View) d2.b.U2(((Rq) obj2).f10023a.m());
                    } finally {
                    }
                }
                Qq qq2 = new Qq(eq, c1539zq, c0747hn.f12392a);
                Rq rq = (Rq) obj2;
                C1956d c1956d = new C1956d(view, null, new Yi(11, rq), (Aq) c1539zq.f15980u.get(0));
                C1528zf c1528zf = (C1528zf) obj;
                C1528zf c1528zf2 = c1528zf.e;
                C1484yf c1484yf = new C1484yf(c1528zf.f15837d, c1528zf2, qq2, c1956d);
                ((Pi) c1484yf.f15571J.e()).i1(view);
                ((Qh) c1484yf.f15580k.e()).f1(new C0409Zf(0, rq), executor);
                ((Bn) c0747hn.f12394c).H3(new BinderC0791io((Ch) c1484yf.f15591v.e(), (Qi) c1484yf.f15563B.e(), (Nh) c1484yf.f15594y.e(), (Sh) c1484yf.f15589t.e(), c1484yf.g0(), (C1179ri) c1528zf2.U0.e(), (C0480bi) c1484yf.f15566E.e(), (C0437aj) c1484yf.f15567F.e(), (C1092pi) c1484yf.f15568G.e(), (Lh) c1484yf.f15569H.e()));
                return c1484yf.f0();
            default:
                return c(eq, c1539zq, c0747hn);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final void b(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        Exception exc;
        B1.Y0 f6;
        switch (this.f14152a) {
            case 0:
                Rq rq = (Rq) c0747hn.f12393b;
                Iq iq = (Iq) eq.f7932a.f11062l;
                String jSONObject = c1539zq.f15982v.toString();
                Context context = this.f14153b;
                try {
                    rq.f10023a.F2(new d2.b(context), iq.f8777d, jSONObject, (InterfaceC0282Fa) c0747hn.f12394c);
                    return;
                } finally {
                }
            case 1:
                B1.Y0 y02 = ((Iq) eq.f7932a.f11062l).e;
                boolean z5 = y02.f376x;
                boolean z6 = c1539zq.f15953g0;
                Context context2 = this.f14153b;
                int i6 = y02.f364l;
                int i7 = y02.f367o;
                if (z5) {
                    C2149e c2149e = new C2149e(i7, i6);
                    c2149e.f24271d = true;
                    c2149e.e = i6;
                    f6 = new B1.Y0(context2, c2149e);
                } else {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z6)).booleanValue() && z6) {
                        C2149e c2149e2 = new C2149e(i7, i6);
                        c2149e2.f24272f = true;
                        c2149e2.g = i6;
                        f6 = new B1.Y0(context2, c2149e2);
                    } else {
                        f6 = L.f(context2, c1539zq.f15980u);
                    }
                }
                B1.Y0 y03 = f6;
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z6)).booleanValue();
                Yi yi = eq.f7932a;
                Cq cq = c1539zq.f15976s;
                JSONObject jSONObject2 = c1539zq.f15982v;
                IInterface iInterface = c0747hn.f12394c;
                Object obj = c0747hn.f12393b;
                Iq iq2 = (Iq) yi.f11062l;
                if (booleanValue && z6) {
                    Rq rq2 = (Rq) obj;
                    String jSONObject3 = jSONObject2.toString();
                    String m02 = android.support.v4.media.session.i.m0(cq);
                    try {
                        rq2.f10023a.V0(new d2.b(context2), y03, iq2.f8777d, jSONObject3, m02, (InterfaceC0282Fa) iInterface);
                        return;
                    } finally {
                    }
                }
                Rq rq3 = (Rq) obj;
                String jSONObject4 = jSONObject2.toString();
                String m03 = android.support.v4.media.session.i.m0(cq);
                try {
                    rq3.f10023a.v3(new d2.b(context2), y03, iq2.f8777d, jSONObject4, m03, (InterfaceC0282Fa) iInterface);
                    return;
                } finally {
                }
            default:
                Rq rq4 = (Rq) c0747hn.f12393b;
                Iq iq3 = (Iq) eq.f7932a.f11062l;
                String jSONObject5 = c1539zq.f15982v.toString();
                String m04 = android.support.v4.media.session.i.m0(c1539zq.f15976s);
                InterfaceC0282Fa interfaceC0282Fa = (InterfaceC0282Fa) c0747hn.f12394c;
                Iq iq4 = (Iq) eq.f7932a.f11062l;
                C1119q8 c1119q8 = iq4.f8780i;
                Context context3 = this.f14153b;
                try {
                    rq4.f10023a.w2(new d2.b(context3), iq3.f8777d, jSONObject5, m04, interfaceC0282Fa, c1119q8, iq4.g);
                    return;
                } finally {
                }
        }
    }
}

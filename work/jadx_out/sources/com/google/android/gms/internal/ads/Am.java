package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import q3.C2030b;

/* loaded from: classes.dex */
public final class Am extends AbstractBinderC1423x5 implements InterfaceC0474bc {

    /* renamed from: k, reason: collision with root package name */
    public final Context f7214k;

    /* renamed from: l, reason: collision with root package name */
    public final C0250Ad f7215l;

    /* renamed from: m, reason: collision with root package name */
    public final Cl f7216m;

    /* renamed from: n, reason: collision with root package name */
    public final C1308uf f7217n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayDeque f7218o;

    /* renamed from: p, reason: collision with root package name */
    public final RunnableC1540zr f7219p;

    public Am(Context context, C0250Ad c0250Ad, C0515ca c0515ca, C1308uf c1308uf, Cl cl, ArrayDeque arrayDeque, RunnableC1540zr runnableC1540zr) {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
        AbstractC1293u7.a(context);
        this.f7214k = context;
        this.f7215l = c0250Ad;
        this.f7216m = cl;
        this.f7217n = c1308uf;
        this.f7218o = arrayDeque;
        this.f7219p = runnableC1540zr;
    }

    public static C0925lr L3(C0925lr c0925lr, C1188rr c1188rr, C1040oa c1040oa, RunnableC1496yr runnableC1496yr, InterfaceC1320ur interfaceC1320ur) {
        A1.c a6 = c1040oa.a("AFMA_getAdDictionary", AbstractC0996na.f13248b, new Si(13, (byte) 0));
        L.U(c0925lr, interfaceC1320ur);
        C0925lr a7 = c1188rr.b(c0925lr, EnumC1057or.f13461q).o(a6).a();
        if (!((Boolean) O7.f9566c.t()).booleanValue()) {
            return a7;
        }
        Ov r5 = Ov.r(a7);
        C0339Ob c0339Ob = new C0339Ob(29, runnableC1496yr, interfaceC1320ur);
        r5.a(new Rv(0, r5, c0339Ob), AbstractC0257Bd.f7313f);
        return a7;
    }

    public static C0925lr M3(C0910lc c0910lc, C1188rr c1188rr, C2030b c2030b) {
        C1215sa c1215sa = new C1215sa(10, c2030b, c0910lc);
        return c1188rr.b(At.Q(c0910lc.f12930k), EnumC1057or.f13460p).o(c1215sa).m(new Si(12, (byte) 0)).a();
    }

    public static void O3(W2.a aVar, InterfaceC0780ic interfaceC0780ic, C0910lc c0910lc) {
        C1500yv Z5 = At.Z(aVar, new C0373Tf(12), AbstractC0257Bd.f7309a);
        C1049oj c1049oj = new C1049oj(21, interfaceC0780ic, c0910lc);
        Z5.a(new Rv(0, Z5, c1049oj), AbstractC0257Bd.f7313f);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0474bc
    public final void A0(String str, InterfaceC0780ic interfaceC0780ic) {
        O3(J3(str), interfaceC0780ic, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0474bc
    public final void B2(C0910lc c0910lc, InterfaceC0780ic interfaceC0780ic) {
        O3(G3(c0910lc, Binder.getCallingUid()), interfaceC0780ic, c0910lc);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                InterfaceC0780ic interfaceC0780ic = null;
                if (i6 != 4) {
                    if (i6 != 5) {
                        if (i6 != 6) {
                            if (i6 != 7) {
                                return false;
                            }
                            String readString = parcel.readString();
                            IBinder readStrongBinder = parcel.readStrongBinder();
                            if (readStrongBinder != null) {
                                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                                if (queryLocalInterface instanceof InterfaceC0780ic) {
                                    interfaceC0780ic = (InterfaceC0780ic) queryLocalInterface;
                                } else {
                                    interfaceC0780ic = new C0736hc(readStrongBinder);
                                }
                            }
                            AbstractC1467y5.b(parcel);
                            A0(readString, interfaceC0780ic);
                            parcel2.writeNoException();
                            return true;
                        }
                        C0910lc c0910lc = (C0910lc) AbstractC1467y5.a(parcel, C0910lc.CREATOR);
                        IBinder readStrongBinder2 = parcel.readStrongBinder();
                        if (readStrongBinder2 != null) {
                            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                            if (queryLocalInterface2 instanceof InterfaceC0780ic) {
                                interfaceC0780ic = (InterfaceC0780ic) queryLocalInterface2;
                            } else {
                                interfaceC0780ic = new C0736hc(readStrongBinder2);
                            }
                        }
                        AbstractC1467y5.b(parcel);
                        B2(c0910lc, interfaceC0780ic);
                        parcel2.writeNoException();
                        return true;
                    }
                    C0910lc c0910lc2 = (C0910lc) AbstractC1467y5.a(parcel, C0910lc.CREATOR);
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 != null) {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                        if (queryLocalInterface3 instanceof InterfaceC0780ic) {
                            interfaceC0780ic = (InterfaceC0780ic) queryLocalInterface3;
                        } else {
                            interfaceC0780ic = new C0736hc(readStrongBinder3);
                        }
                    }
                    AbstractC1467y5.b(parcel);
                    M1(c0910lc2, interfaceC0780ic);
                    parcel2.writeNoException();
                    return true;
                }
                C0910lc c0910lc3 = (C0910lc) AbstractC1467y5.a(parcel, C0910lc.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    if (queryLocalInterface4 instanceof InterfaceC0780ic) {
                        interfaceC0780ic = (InterfaceC0780ic) queryLocalInterface4;
                    } else {
                        interfaceC0780ic = new C0736hc(readStrongBinder4);
                    }
                }
                AbstractC1467y5.b(parcel);
                Y0(c0910lc3, interfaceC0780ic);
                parcel2.writeNoException();
                return true;
            }
            IBinder readStrongBinder5 = parcel.readStrongBinder();
            if (readStrongBinder5 != null) {
                IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                if (queryLocalInterface5 instanceof InterfaceC0517cc) {
                }
            }
            AbstractC1467y5.b(parcel);
            parcel2.writeNoException();
            return true;
        }
        AbstractC1467y5.b(parcel);
        parcel2.writeNoException();
        parcel2.writeInt(0);
        return true;
    }

    public final W2.a G3(final C0910lc c0910lc, int i6) {
        if (!((Boolean) AbstractC0506c8.f11604a.t()).booleanValue()) {
            return At.N(new Exception("Split request is disabled."));
        }
        Zq zq = c0910lc.f12938s;
        if (zq == null) {
            return At.N(new Exception("Pool configuration missing from request."));
        }
        if (zq.f11249n != 0 && zq.f11250o != 0) {
            C2030b c2030b = A1.r.f67A.f81p;
            E1.a b2 = E1.a.b();
            RunnableC1540zr runnableC1540zr = this.f7219p;
            Context context = this.f7214k;
            C1040oa r5 = c2030b.r(context, b2, runnableC1540zr);
            C1308uf c1308uf = this.f7217n;
            c1308uf.getClass();
            C2030b c2030b2 = new C2030b(c1308uf.f14827b, new E1.h(i6, c0910lc));
            C1188rr c1188rr = (C1188rr) ((C1430xC) c2030b2.f23490n).e();
            final C0925lr M32 = M3(c0910lc, c1188rr, c2030b2);
            RunnableC1496yr runnableC1496yr = (RunnableC1496yr) ((C1430xC) c2030b2.f23489m).e();
            final InterfaceC1320ur j6 = K.j(context, 9);
            final C0925lr L32 = L3(M32, c1188rr, r5, runnableC1496yr, j6);
            return c1188rr.a(EnumC1057or.f13453I, M32, L32).m(new Callable() { // from class: com.google.android.gms.internal.ads.vm
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Am am = Am.this;
                    C0925lr c0925lr = L32;
                    C0925lr c0925lr2 = M32;
                    C0910lc c0910lc2 = c0910lc;
                    InterfaceC1320ur interfaceC1320ur = j6;
                    am.getClass();
                    String str = ((C0954mc) c0925lr.f13031m.get()).f13123i;
                    C1491ym c1491ym = new C1491ym((C0954mc) c0925lr.f13031m.get(), (JSONObject) c0925lr2.f13031m.get(), c0910lc2.f12937r, interfaceC1320ur);
                    synchronized (am) {
                        am.N3();
                        am.f7218o.addLast(c1491ym);
                    }
                    return new ByteArrayInputStream(str.getBytes(AbstractC1498yt.f15670c));
                }
            }).a();
        }
        return At.N(new Exception("Caching is disabled."));
    }

    public final C0925lr H3(C0910lc c0910lc, int i6) {
        C1491ym K32;
        InterfaceC1320ur interfaceC1320ur;
        boolean z5;
        C0925lr a6;
        C2030b c2030b = A1.r.f67A.f81p;
        E1.a b2 = E1.a.b();
        Context context = this.f7214k;
        C1040oa r5 = c2030b.r(context, b2, this.f7219p);
        C1308uf c1308uf = this.f7217n;
        c1308uf.getClass();
        C2030b c2030b2 = new C2030b(c1308uf.f14827b, new E1.h(i6, c0910lc));
        A1.c a7 = r5.a("google.afma.response.normalize", C1535zm.f15902d, AbstractC0996na.f13249c);
        if (!((Boolean) AbstractC0506c8.f11604a.t()).booleanValue()) {
            String str = c0910lc.f12939t;
            K32 = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.E.k("Request contained a PoolKey but split request is disabled.");
            }
        } else {
            K32 = K3(c0910lc.f12937r);
            if (K32 == null) {
                com.google.android.gms.ads.internal.util.E.k("Request contained a PoolKey but no matching parameters were found.");
            }
        }
        if (K32 == null) {
            interfaceC1320ur = K.j(context, 9);
        } else {
            interfaceC1320ur = K32.f15630d;
        }
        RunnableC1496yr runnableC1496yr = (RunnableC1496yr) ((C1430xC) c2030b2.f23489m).e();
        runnableC1496yr.d(c0910lc.f12930k.getStringArrayList("ad_types"));
        Fm fm = new Fm(c0910lc.f12936q, runnableC1496yr, interfaceC1320ur);
        C0339Ob c0339Ob = new C0339Ob(23, context, c0910lc.f12931l.f1050k);
        C1188rr c1188rr = (C1188rr) ((C1430xC) c2030b2.f23490n).e();
        InterfaceC1320ur j6 = K.j(context, 11);
        EnumC1057or enumC1057or = EnumC1057or.f13465u;
        EnumC1057or enumC1057or2 = EnumC1057or.f13463s;
        if (K32 == null) {
            C0925lr M32 = M3(c0910lc, c1188rr, c2030b2);
            C0925lr L32 = L3(M32, c1188rr, r5, runnableC1496yr, interfaceC1320ur);
            InterfaceC1320ur j7 = K.j(context, 10);
            C0925lr a8 = c1188rr.a(enumC1057or2, L32, M32).m(new CallableC1398wh(L32, c0910lc, M32)).m(fm).m(new Yi(26, j7)).m(c0339Ob).a();
            L.h0(a8, runnableC1496yr, j7, false);
            L.U(a8, j6);
            a6 = c1188rr.a(enumC1057or, M32, L32, a8).m(new CallableC0566dh(c0910lc, a8, M32, L32)).o(a7).a();
            z5 = false;
        } else {
            Em em = new Em(K32.f15628b, K32.f15627a);
            InterfaceC1320ur j8 = K.j(context, 10);
            C0925lr a9 = c1188rr.b(At.Q(em), enumC1057or2).m(fm).m(new Yi(26, j8)).m(c0339Ob).a();
            z5 = false;
            L.h0(a9, runnableC1496yr, j8, false);
            Tv Q5 = At.Q(K32);
            L.U(a9, j6);
            a6 = c1188rr.a(enumC1057or, a9, Q5).m(new CallableC0808j5(7, a9, Q5)).o(a7).a();
        }
        L.h0(a6, runnableC1496yr, j6, z5);
        return a6;
    }

    public final W2.a I3(C0910lc c0910lc, int i6) {
        int i7 = 8;
        int i8 = 24;
        C2030b c2030b = A1.r.f67A.f81p;
        E1.a b2 = E1.a.b();
        Context context = this.f7214k;
        C1040oa r5 = c2030b.r(context, b2, this.f7219p);
        if (!((Boolean) AbstractC0725h8.f12348a.t()).booleanValue()) {
            return At.N(new Exception("Signal collection disabled."));
        }
        C1308uf c1308uf = this.f7217n;
        c1308uf.getClass();
        E1.h hVar = new E1.h(i6, c0910lc);
        C1308uf c1308uf2 = c1308uf.f14827b;
        C1430xC b6 = C1430xC.b(new C0484bm(c1308uf2.f14852p, 2));
        Rp rp = new Rp(hVar, 1);
        Rp rp2 = new Rp(hVar, 2);
        Rp rp3 = new Rp(hVar, 4);
        C0739hf c0739hf = c1308uf2.g;
        C1430xC c1430xC = c1308uf2.f14831d;
        C1090pg c1090pg = new C1090pg(c0739hf, c1430xC, rp, rp2, rp3);
        Rp rp4 = new Rp(hVar, 0);
        C1430xC c1430xC2 = c1308uf2.f14811M;
        K1.k kVar = new K1.k(rp, c0739hf, c1430xC2, c1430xC, rp4);
        C0825jf c0825jf = new C0825jf(c0739hf, i8);
        C0385Vf c0385Vf = new C0385Vf(23, rp4);
        C1045of c1045of = new C1045of(c1430xC, c0739hf, i7);
        Lj lj = new Lj(26);
        C1090pg c1090pg2 = new C1090pg(c1430xC2, (InterfaceC1474yC) new Rp(hVar, 3), (InterfaceC1474yC) rp3, (InterfaceC1474yC) rp4, c1430xC, 16);
        C0400Yc c0400Yc = new C0400Yc(rp4, c1430xC2, c1430xC, 24);
        Rp rp5 = new Rp(hVar, 5);
        C1430xC b7 = C1430xC.b(GA.f8275E);
        C1430xC b8 = C1430xC.b(AbstractC0821jb.f12671x);
        C1430xC b9 = C1430xC.b(AbstractC0821jb.f12672y);
        C1430xC b10 = C1430xC.b(GA.f8276F);
        int i9 = AC.f7169b;
        LinkedHashMap w5 = At.w(4);
        EnumC1057or enumC1057or = EnumC1057or.f13460p;
        Ct.n(b7, "provider");
        w5.put(enumC1057or, b7);
        EnumC1057or enumC1057or2 = EnumC1057or.f13461q;
        Ct.n(b8, "provider");
        w5.put(enumC1057or2, b8);
        EnumC1057or enumC1057or3 = EnumC1057or.f13463s;
        Ct.n(b9, "provider");
        w5.put(enumC1057or3, b9);
        EnumC1057or enumC1057or4 = EnumC1057or.f13465u;
        Ct.n(b10, "provider");
        w5.put(enumC1057or4, b10);
        C1430xC b11 = C1430xC.b(new C0400Yc(rp5, c1308uf2.g, new AbstractC1386wC(w5), 12));
        int i10 = DC.f7610c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b11);
        C1430xC b12 = C1430xC.b(new Mm(c1308uf2.f14831d, new Dh(new DC(list, arrayList), 24), 29));
        Context context2 = c1308uf2.f14825a.f12126b;
        Ct.C(context2);
        Object e = c1308uf2.f14851o0.e();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        String string = ((C0910lc) hVar.f1071l).f12930k.getString("ms");
        if (string == null) {
            string = "";
        }
        No no = new No(7, c0250Ad, string);
        C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad2);
        ArrayList arrayList2 = c0910lc.f12934o;
        Ct.C(arrayList2);
        No no2 = new No(8, c0250Ad2, arrayList2);
        InterfaceC1342vC a6 = C1430xC.a(c1090pg);
        InterfaceC1342vC a7 = C1430xC.a(kVar);
        InterfaceC1342vC a8 = C1430xC.a(c0825jf);
        C1430xC.a(c0385Vf);
        InterfaceC1342vC a9 = C1430xC.a(c1045of);
        InterfaceC1342vC a10 = C1430xC.a(lj);
        C1430xC.a(c1090pg2);
        InterfaceC1342vC a11 = C1430xC.a(c0400Yc);
        Ct.C(c0250Ad2);
        RunnableC1496yr runnableC1496yr = (RunnableC1496yr) b6.e();
        C0875kl c0875kl = (C0875kl) c1308uf2.f14860x.e();
        HashSet hashSet = new HashSet();
        hashSet.add((Qp) e);
        hashSet.add(no);
        hashSet.add(no2);
        C1161r7 c1161r7 = AbstractC1293u7.f14594f5;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            hashSet.add((Gp) a6.e());
        }
        C1161r7 c1161r72 = AbstractC1293u7.g5;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
            hashSet.add((Gp) a7.e());
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14605h5)).booleanValue()) {
            hashSet.add((Gp) a8.e());
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14618j5)).booleanValue()) {
            hashSet.add((Gp) a9.e());
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.k5)).booleanValue()) {
            hashSet.add((Gp) a10.e());
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.C2)).booleanValue()) {
            hashSet.add((Gp) a11.e());
        }
        Hp hp = new Hp(context2, c0250Ad2, hashSet, runnableC1496yr, c0875kl);
        A1.c a12 = r5.a("google.afma.request.getSignals", AbstractC0996na.f13248b, AbstractC0996na.f13249c);
        InterfaceC1320ur j6 = K.j(context, 22);
        C0679g6 o5 = ((C1188rr) b12.e()).b(At.Q(c0910lc.f12930k), EnumC1057or.f13466v).m(new Yi(26, j6)).o(new C1215sa(11, hp, c0910lc));
        EnumC1057or enumC1057or5 = EnumC1057or.f13467w;
        C0925lr a13 = ((C1188rr) o5.f12243p).b(o5.a(), enumC1057or5).o(a12).a();
        RunnableC1496yr runnableC1496yr2 = (RunnableC1496yr) b6.e();
        Bundle bundle = c0910lc.f12930k;
        runnableC1496yr2.d(bundle.getStringArrayList("ad_types"));
        runnableC1496yr2.f(bundle.getBundle("extras"));
        L.h0(a13, runnableC1496yr2, j6, true);
        if (((Boolean) V7.g.t()).booleanValue()) {
            Cl cl = this.f7216m;
            Objects.requireNonNull(cl);
            a13.a(new RunnableC1403wm(cl, 0), this.f7215l);
        }
        return a13;
    }

    public final W2.a J3(String str) {
        if (!((Boolean) AbstractC0506c8.f11604a.t()).booleanValue()) {
            return At.N(new Exception("Split request is disabled."));
        }
        InputStream inputStream = new InputStream();
        if (K3(str) == null) {
            return At.N(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str))));
        }
        return At.Q(inputStream);
    }

    public final synchronized C1491ym K3(String str) {
        Iterator it = this.f7218o.iterator();
        while (it.hasNext()) {
            C1491ym c1491ym = (C1491ym) it.next();
            if (c1491ym.f15629c.equals(str)) {
                it.remove();
                return c1491ym;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0474bc
    public final void M1(C0910lc c0910lc, InterfaceC0780ic interfaceC0780ic) {
        Bundle bundle;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (bundle = c0910lc.f12942w) != null) {
            A1.r.f67A.f75j.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        O3(I3(c0910lc, Binder.getCallingUid()), interfaceC0780ic, c0910lc);
    }

    public final synchronized void N3() {
        int intValue = ((Long) AbstractC0506c8.f11606c.t()).intValue();
        while (this.f7218o.size() >= intValue) {
            this.f7218o.removeFirst();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0474bc
    public final void Y0(C0910lc c0910lc, InterfaceC0780ic interfaceC0780ic) {
        Bundle bundle;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (bundle = c0910lc.f12942w) != null) {
            A1.r.f67A.f75j.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        C0925lr H32 = H3(c0910lc, Binder.getCallingUid());
        O3(H32, interfaceC0780ic, c0910lc);
        if (((Boolean) V7.e.t()).booleanValue()) {
            Cl cl = this.f7216m;
            Objects.requireNonNull(cl);
            H32.a(new RunnableC1403wm(cl, 0), this.f7215l);
        }
    }
}

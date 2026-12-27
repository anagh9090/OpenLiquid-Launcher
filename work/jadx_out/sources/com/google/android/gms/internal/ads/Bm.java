package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Bm extends AbstractBinderC1423x5 implements InterfaceC0604ec {

    /* renamed from: k, reason: collision with root package name */
    public final Context f7384k;

    /* renamed from: l, reason: collision with root package name */
    public final C1176rf f7385l;

    /* renamed from: m, reason: collision with root package name */
    public final C1133qf f7386m;

    /* renamed from: n, reason: collision with root package name */
    public final Cl f7387n;

    /* renamed from: o, reason: collision with root package name */
    public final C0250Ad f7388o;

    public Bm(Context context, C1176rf c1176rf, C1133qf c1133qf, Cl cl, C0250Ad c0250Ad, C0515ca c0515ca) {
        super("com.google.android.gms.ads.internal.request.IAdsService");
        this.f7384k = context;
        this.f7385l = c1176rf;
        this.f7386m = c1133qf;
        this.f7387n = cl;
        this.f7388o = c0250Ad;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0692gc interfaceC0692gc = null;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                C0405Zb c0405Zb = (C0405Zb) AbstractC1467y5.a(parcel, C0405Zb.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                    if (queryLocalInterface instanceof InterfaceC0692gc) {
                        interfaceC0692gc = (InterfaceC0692gc) queryLocalInterface;
                    } else {
                        interfaceC0692gc = new C0648fc(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                v1(c0405Zb, interfaceC0692gc);
            } else {
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                    if (queryLocalInterface2 instanceof InterfaceC0692gc) {
                    }
                }
                AbstractC1467y5.b(parcel);
            }
        } else {
            C0393Xb c0393Xb = (C0393Xb) AbstractC1467y5.a(parcel, C0393Xb.CREATOR);
            IBinder readStrongBinder3 = parcel.readStrongBinder();
            if (readStrongBinder3 != null) {
                IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                if (queryLocalInterface3 instanceof InterfaceC0692gc) {
                    interfaceC0692gc = (InterfaceC0692gc) queryLocalInterface3;
                } else {
                    interfaceC0692gc = new C0648fc(readStrongBinder3);
                }
            }
            AbstractC1467y5.b(parcel);
            o0(c0393Xb, interfaceC0692gc);
        }
        parcel2.writeNoException();
        return true;
    }

    public final C1500yv G3(C0405Zb c0405Zb) {
        W2.a Q5;
        Jt jt;
        int i6 = 1;
        HashMap hashMap = new HashMap();
        Bundle bundle = c0405Zb.f11197m;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    hashMap.put(str, string);
                }
            }
        }
        String str2 = c0405Zb.f11195k;
        int i7 = c0405Zb.f11196l;
        byte[] bArr = c0405Zb.f11198n;
        boolean z5 = c0405Zb.f11199o;
        Cm cm = new Cm(str2, i7, hashMap, bArr, "", z5);
        Cl cl = new Cl(10, c0405Zb);
        C1133qf c1133qf = this.f7386m;
        c1133qf.getClass();
        C0385Vf c0385Vf = new C0385Vf(24, cl);
        C1430xC b2 = C1430xC.b(GA.f8275E);
        C1430xC b6 = C1430xC.b(AbstractC0821jb.f12671x);
        C1430xC b7 = C1430xC.b(AbstractC0821jb.f12672y);
        C1430xC b8 = C1430xC.b(GA.f8276F);
        int i8 = AC.f7169b;
        LinkedHashMap w5 = At.w(4);
        EnumC1057or enumC1057or = EnumC1057or.f13460p;
        Ct.n(b2, "provider");
        w5.put(enumC1057or, b2);
        EnumC1057or enumC1057or2 = EnumC1057or.f13461q;
        Ct.n(b6, "provider");
        w5.put(enumC1057or2, b6);
        EnumC1057or enumC1057or3 = EnumC1057or.f13463s;
        Ct.n(b7, "provider");
        w5.put(enumC1057or3, b7);
        EnumC1057or enumC1057or4 = EnumC1057or.f13465u;
        Ct.n(b8, "provider");
        w5.put(enumC1057or4, b8);
        AbstractC1386wC abstractC1386wC = new AbstractC1386wC(w5);
        C1308uf c1308uf = c1133qf.f13840a;
        C1430xC b9 = C1430xC.b(new C0400Yc(c0385Vf, c1308uf.g, abstractC1386wC, 12));
        int i9 = DC.f7610c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b9);
        Dh dh = new Dh(new DC(list, arrayList), 24);
        C1430xC c1430xC = c1308uf.f14831d;
        C1430xC b10 = C1430xC.b(new Mm(c1430xC, dh, 29));
        C1430xC b11 = C1430xC.b(new C0484bm(c1308uf.f14852p, 2));
        C0250Ad c0250Ad = this.f7388o;
        if (z5) {
            String str3 = (String) AbstractC0506c8.f11605b.t();
            if (!TextUtils.isEmpty(str3)) {
                String host = Uri.parse(c0405Zb.f11195k).getHost();
                if (!TextUtils.isEmpty(host)) {
                    Cl q5 = Cl.q(new C1454xt(';'));
                    str3.getClass();
                    Iterator m5 = ((Kt) q5.f7545l).m(q5, str3);
                    do {
                        jt = (Jt) m5;
                        if (jt.hasNext()) {
                        }
                    } while (!host.endsWith((String) jt.next()));
                    Context context = c1308uf.f14825a.f12126b;
                    Ct.C(context);
                    C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                    Ct.C(c0250Ad2);
                    Ct.C(((C0405Zb) cl.f7545l).f11200p);
                    C1274tp c1274tp = new C1274tp(i6);
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1430xC.e();
                    RunnableC1496yr runnableC1496yr = (RunnableC1496yr) b11.e();
                    C0875kl c0875kl = (C0875kl) c1308uf.f14860x.e();
                    HashSet hashSet = new HashSet();
                    hashSet.add(new C1318up(c1274tp, 0L, scheduledExecutorService));
                    Q5 = At.X(new Hp(context, c0250Ad2, hashSet, runnableC1496yr, c0875kl).a(new JSONObject(), new Bundle()), new C0822jc(2, cm), c0250Ad);
                    C1188rr c1188rr = (C1188rr) b10.e();
                    return At.Z(c1188rr.b(Q5, enumC1057or3).m(new C0339Ob(23, this.f7384k, "")).a(), new C0373Tf(13), c0250Ad);
                }
            }
        }
        Q5 = At.Q(cm);
        C1188rr c1188rr2 = (C1188rr) b10.e();
        return At.Z(c1188rr2.b(Q5, enumC1057or3).m(new C0339Ob(23, this.f7384k, "")).a(), new C0373Tf(13), c0250Ad);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0604ec
    public final void o0(C0393Xb c0393Xb, InterfaceC0692gc interfaceC0692gc) {
        int i6 = 14;
        EnumC1057or enumC1057or = EnumC1057or.f13460p;
        E1.h hVar = new E1.h(Binder.getCallingUid(), c0393Xb);
        C1176rf c1176rf = this.f7385l;
        c1176rf.getClass();
        C1308uf c1308uf = c1176rf.f13968a;
        ?? obj = new Object();
        obj.f6659l = c1308uf;
        obj.f6658k = hVar;
        obj.f6660m = C1430xC.b(new C0484bm(c1308uf.f14852p, 2));
        C0385Vf c0385Vf = new C0385Vf(22, hVar);
        C1430xC b2 = C1430xC.b(GA.f8275E);
        C1430xC b6 = C1430xC.b(AbstractC0821jb.f12671x);
        C1430xC b7 = C1430xC.b(AbstractC0821jb.f12672y);
        C1430xC b8 = C1430xC.b(GA.f8276F);
        int i7 = AC.f7169b;
        LinkedHashMap w5 = At.w(4);
        Ct.n(b2, "provider");
        w5.put(enumC1057or, b2);
        EnumC1057or enumC1057or2 = EnumC1057or.f13461q;
        Ct.n(b6, "provider");
        w5.put(enumC1057or2, b6);
        EnumC1057or enumC1057or3 = EnumC1057or.f13463s;
        Ct.n(b7, "provider");
        w5.put(enumC1057or3, b7);
        EnumC1057or enumC1057or4 = EnumC1057or.f13465u;
        Ct.n(b8, "provider");
        w5.put(enumC1057or4, b8);
        C1430xC b9 = C1430xC.b(new C0400Yc(c0385Vf, c1308uf.g, new AbstractC1386wC(w5), 12));
        int i8 = DC.f7610c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b9);
        obj.f6661n = C1430xC.b(new Mm(c1308uf.f14831d, new Dh(new DC(list, arrayList), 24), 29));
        C1188rr c1188rr = (C1188rr) ((C1430xC) obj.f6661n).e();
        C0925lr a6 = c1188rr.b(Tv.f10353l, enumC1057or).o(new D9(i6, (Object) obj)).m(new Si(15, (byte) 0)).o(new C0373Tf(i6)).a();
        C1500yv Z5 = At.Z(Ov.r(a6), new C0373Tf(15), AbstractC0257Bd.f7309a);
        Yi yi = new Yi(9, interfaceC0692gc);
        Z5.a(new Rv(0, Z5, yi), AbstractC0257Bd.f7313f);
        if (((Boolean) V7.f10519f.t()).booleanValue()) {
            Cl cl = this.f7387n;
            Objects.requireNonNull(cl);
            a6.a(new RunnableC1403wm(cl, 1), this.f7388o);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0604ec
    public final void v1(C0405Zb c0405Zb, InterfaceC0692gc interfaceC0692gc) {
        Binder.getCallingUid();
        C1500yv Z5 = At.Z(Ov.r(G3(c0405Zb)), new C0373Tf(15), AbstractC0257Bd.f7309a);
        Yi yi = new Yi(9, interfaceC0692gc);
        Z5.a(new Rv(0, Z5, yi), AbstractC0257Bd.f7313f);
    }
}

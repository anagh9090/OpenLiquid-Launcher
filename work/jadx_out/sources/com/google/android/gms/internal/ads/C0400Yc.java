package com.google.android.gms.internal.ads;

import B1.C0016f0;
import B1.C0031n;
import a2.C0162a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Yc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0400Yc implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11045a;

    /* renamed from: b, reason: collision with root package name */
    public final CC f11046b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f11047c;

    /* renamed from: d, reason: collision with root package name */
    public final CC f11048d;

    public /* synthetic */ C0400Yc(CC cc, CC cc2, CC cc3, int i6) {
        this.f11045a = i6;
        this.f11046b = cc;
        this.f11047c = cc2;
        this.f11048d = cc3;
    }

    private final Object g() {
        Set set;
        String str = (String) ((InterfaceC1474yC) this.f11046b).e();
        Context a6 = ((C0739hf) this.f11047c).a();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        Map e = ((AC) this.f11048d).e();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14674t4)).booleanValue()) {
            C1073p6 c1073p6 = new C1073p6(new com.bumptech.glide.manager.w(a6, 4));
            synchronized (c1073p6) {
                if (c1073p6.f13515c) {
                    try {
                        C0854k7 c0854k7 = c1073p6.f13514b;
                        c0854k7.e();
                        C0898l7.x((C0898l7) c0854k7.f8546l, str);
                    } catch (NullPointerException e4) {
                        A1.r.f67A.g.i("AdMobClearcutLogger.modify", e4);
                    }
                }
            }
            set = Collections.singleton(new Oi(new C0570dl(c1073p6, e), c0250Ad));
        } else {
            set = Collections.EMPTY_SET;
        }
        Ct.C(set);
        return set;
    }

    public C0031n a() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((C1430xC) this.f11046b).e();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        C0250Ad c0250Ad2 = AbstractC0257Bd.f7310b;
        Ct.C(c0250Ad2);
        Context a6 = ((C0825jf) this.f11047c).f12678b.a();
        Ct.C(c0250Ad);
        return new C0031n(scheduledExecutorService, c0250Ad, c0250Ad2, new C0571dm(a6, c0250Ad, 1), C1430xC.a(new C1264tf(2, (C1090pg) this.f11048d)), 7);
    }

    public Uo b() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Uo(c0250Ad, ((C1430xC) this.f11046b).e(), (Object) ((Ah) this.f11047c).a(), (String) this.f11048d.e(), 3);
    }

    public Uo c() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Uo(c0250Ad, (FrameLayout) ((C0922lo) ((C0385Vf) this.f11046b).f10692b).f13024l, (Context) ((C1430xC) this.f11047c).e(), ((DC) this.f11048d).e(), 4);
    }

    public Uo d() {
        Context a6 = ((C0739hf) this.f11046b).a();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Uo(a6, c0250Ad, ((Ah) this.f11047c).a(), ((C0957mf) this.f11048d).a());
    }

    /* JADX WARN: Type inference failed for: r1v27, types: [com.google.android.gms.internal.ads.Kh, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        String bigInteger;
        switch (this.f11045a) {
            case 0:
                com.google.android.gms.ads.internal.util.H h6 = (com.google.android.gms.ads.internal.util.H) ((C1518zC) this.f11047c).f15760a;
                return new C0394Xc(h6);
            case 1:
                E1.a a6 = ((C0957mf) this.f11046b).a();
                JSONObject jSONObject = (JSONObject) ((C1430xC) this.f11047c).e();
                String str = (String) ((InterfaceC1474yC) this.f11048d).e();
                boolean equals = "native".equals(str);
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                return new C5(UUID.randomUUID().toString(), a6, str, jSONObject, equals);
            case 2:
                Iq a7 = ((Ah) this.f11046b).a();
                C1360vn d6 = ((C1090pg) this.f11047c).d();
                C1360vn a8 = ((C0565dg) this.f11048d).a();
                if (a7.a() == null) {
                    return a8;
                }
                return d6;
            case 3:
                boolean booleanValue = ((C0288Fg) this.f11046b).a().booleanValue();
                Qn b2 = ((C1485yg) this.f11047c).b();
                An a9 = ((K1.k) this.f11048d).a();
                if (true != booleanValue) {
                    return a9;
                }
                return b2;
            case 4:
                return new Ng(((C0435ah) this.f11046b).a(), (Nh) ((C1430xC) this.f11047c).e(), (Zh) ((C1430xC) this.f11048d).e());
            case 5:
                C0162a c0162a = (C0162a) ((C1430xC) this.f11046b).e();
                C1482yd e = ((C1001nf) this.f11047c).e();
                String str2 = ((Ah) this.f11048d).a().f8778f;
                C0339Ob c0339Ob = e.f15542c;
                synchronized (c0339Ob) {
                    bigInteger = ((BigInteger) c0339Ob.f9613l).toString();
                    c0339Ob.f9613l = ((BigInteger) c0339Ob.f9613l).add(BigInteger.ONE);
                    c0339Ob.f9614m = bigInteger;
                }
                return new C1174rd(c0162a, e, bigInteger, str2);
            case 6:
                return new C1222sh((Context) ((C1430xC) this.f11046b).e(), ((C0957mf) this.f11047c).a(), ((Ah) this.f11048d).a(), 0);
            case 7:
                Context context = (Context) ((C1430xC) this.f11046b).e();
                E1.a a10 = ((C0957mf) this.f11047c).a();
                C1539zq a11 = ((C0435ah) this.f11048d).a();
                String str3 = null;
                C0370Tc c0370Tc = a11.f15917A;
                if (c0370Tc == null) {
                    return null;
                }
                Cq cq = a11.f15976s;
                if (cq != null) {
                    str3 = cq.f7560b;
                }
                return new C0364Sc(context, a10, c0370Tc, str3);
            case 8:
                ?? abstractC1429xB = new AbstractC1429xB(((Dh) this.f11046b).f7776b.e());
                Set e4 = ((DC) this.f11047c).e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new Lh(abstractC1429xB, e4, c0250Ad, (ScheduledExecutorService) ((C1430xC) this.f11048d).e());
            case 9:
                return new Pi((Context) ((C1430xC) this.f11046b).e(), ((DC) this.f11047c).e(), ((C0435ah) this.f11048d).a());
            case 10:
                Gj a12 = ((C0385Vf) this.f11046b).a();
                Hj hj = (Hj) ((C0655fj) this.f11047c).f12146b.e();
                Ct.C(hj);
                Executor executor = (Executor) ((C1430xC) this.f11048d).e();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new C0438ak(a12, hj, executor, c0250Ad2);
            case 11:
                int i6 = ((Ah) this.f11048d).a().f8786o.f1772l;
                if (i6 != 0) {
                    if (i6 - 1 != 0) {
                        return ((K1.k) this.f11047c).a();
                    }
                    return ((K1.k) this.f11046b).a();
                }
                throw null;
            case 12:
                return g();
            case 13:
                return new C0963ml((C0788il) ((C1430xC) this.f11046b).e(), ((DC) this.f11047c).e(), (C0162a) this.f11048d.e());
            case 14:
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                E1.m mVar = (E1.m) this.f11046b.e();
                K1.v vVar = (K1.v) this.f11047c;
                return new C1007nl(c0250Ad3, mVar, new g2.e((Context) vVar.f1989b.e(), (E1.a) ((C0957mf) vVar.f1990c).e()), new C0016f0(2), ((C0739hf) this.f11048d).a());
            case 15:
                return new Il((Pl) ((C1430xC) this.f11046b).e(), ((Ah) this.f11047c).a(), (String) ((C1430xC) this.f11048d).e());
            case 16:
                Context a13 = ((C0739hf) this.f11046b).a();
                WeakReference weakReference = ((Cif) this.f11047c).f12511b.f12128d;
                Ct.C(weakReference);
                Ql ql = (Ql) ((C1430xC) this.f11048d).e();
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                return new Vl(a13, weakReference, ql, c0250Ad4);
            case 17:
                return a();
            case 18:
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new Uo(c0250Ad5, ((Ah) this.f11046b).a(), ((C0957mf) this.f11047c).a(), ((C1001nf) this.f11048d).e(), 2);
            case 19:
                return b();
            case 20:
                return c();
            case C0898l7.zzm /* 21 */:
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new Uo(c0250Ad6, ((Ah) this.f11046b).a(), (PackageInfo) ((C1430xC) this.f11047c).e(), ((C0695gf) this.f11048d).a(), 5);
            case 22:
                return d();
            case 23:
                return f();
            case 24:
                Ct.C(((C0910lc) ((Rp) this.f11046b).f10022b.f1071l).f12933n);
                C1394wd c1394wd = (C1394wd) ((C1430xC) this.f11047c).e();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((C1430xC) this.f11048d).e();
                C0250Ad c0250Ad7 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad7);
                return new To(c1394wd, scheduledExecutorService, c0250Ad7, 2);
            default:
                Context a14 = ((C0739hf) this.f11046b).a();
                C0250Ad c0250Ad8 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad8);
                return new Nr(a14, c0250Ad8, (E1.m) this.f11047c.e(), (RunnableC1540zr) ((C1430xC) this.f11048d).e());
        }
    }

    public Uo f() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Uo(c0250Ad, (Object) ((C0739hf) this.f11046b).a(), (Object) ((C0957mf) this.f11047c).a(), ((C0825jf) this.f11048d).b(), 7);
    }
}

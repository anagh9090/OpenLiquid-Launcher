package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.g6 */
/* loaded from: classes.dex */
public final class C0679g6 implements A1.f, InterfaceC0880kq {

    /* renamed from: k */
    public Object f12238k;

    /* renamed from: l */
    public Object f12239l;

    /* renamed from: m */
    public Object f12240m;

    /* renamed from: n */
    public Object f12241n;

    /* renamed from: o */
    public Object f12242o;

    /* renamed from: p */
    public Object f12243p;

    public C0679g6(int i6) {
        switch (i6) {
            case 7:
                this.f12238k = null;
                this.f12239l = null;
                this.f12240m = null;
                this.f12241n = null;
                this.f12242o = null;
                this.f12243p = C0974mw.f13192r;
                return;
            default:
                this.f12238k = null;
                this.f12239l = new G4(6, this);
                this.f12240m = new Object();
                return;
        }
    }

    public static boolean A(C1389wF c1389wF, Object obj, boolean z5, int i6, int i7) {
        if (c1389wF.f15144a.equals(obj)) {
            int i8 = c1389wF.f15145b;
            if (z5) {
                if (i8 == i6 && c1389wF.f15146c == i7) {
                    return true;
                }
                return false;
            }
            if (i8 == -1 && c1389wF.e == -1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String b(C0679g6 c0679g6) {
        String str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.a9);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", (Long) c0679g6.f12238k);
            jSONObject.put("eventCategory", (String) c0679g6.f12239l);
            jSONObject.putOpt("event", (String) c0679g6.f12240m);
            jSONObject.putOpt("errorCode", (Integer) c0679g6.f12241n);
            jSONObject.putOpt("rewardType", (String) c0679g6.f12242o);
            jSONObject.putOpt("rewardAmount", (Integer) c0679g6.f12243p);
        } catch (JSONException unused) {
            E1.k.h("Could not convert parameters to JSON.");
        }
        return str + "(\"h5adsEvent\"," + jSONObject.toString() + ");";
    }

    public static /* bridge */ /* synthetic */ void t(C0679g6 c0679g6) {
        synchronized (c0679g6.f12240m) {
            try {
                C0767i6 c0767i6 = (C0767i6) c0679g6.f12241n;
                if (c0767i6 == null) {
                    return;
                }
                if (c0767i6.a() || ((C0767i6) c0679g6.f12241n).f()) {
                    ((C0767i6) c0679g6.f12241n).k();
                }
                c0679g6.f12241n = null;
                c0679g6.f12243p = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C1389wF w(BD bd, AbstractC1191ru abstractC1191ru, C1389wF c1389wF, C0292Gd c0292Gd) {
        int a6;
        Object f6;
        AbstractC0519ce e12 = bd.e1();
        bd.f7297n.a();
        ZC zc = bd.f7296m;
        zc.v1();
        if (zc.f11168b0.f14240a.o()) {
            a6 = 0;
        } else {
            C1255tD c1255tD = zc.f11168b0;
            a6 = c1255tD.f14240a.a(c1255tD.f14241b.f15144a);
        }
        if (e12.o()) {
            f6 = null;
        } else {
            f6 = e12.f(a6);
        }
        if (!bd.p1() && !e12.o()) {
            C0292Gd d6 = e12.d(a6, c0292Gd, false);
            bd.l1();
            int i6 = AbstractC1230sp.f14158a;
            d6.getClass();
        }
        for (int i7 = 0; i7 < abstractC1191ru.size(); i7++) {
            C1389wF c1389wF2 = (C1389wF) abstractC1191ru.get(i7);
            if (A(c1389wF2, f6, bd.p1(), bd.i1(), bd.j1())) {
                return c1389wF2;
            }
        }
        if (!abstractC1191ru.isEmpty() || c1389wF == null || !A(c1389wF, f6, bd.p1(), bd.i1(), bd.j1())) {
            return null;
        }
        return c1389wF;
    }

    public C0925lr a() {
        C1188rr c1188rr = (C1188rr) this.f12243p;
        Object obj = this.f12240m;
        String str = (String) this.f12238k;
        if (str == null) {
            c1188rr.getClass();
            str = ((EnumC1057or) obj).f13471k;
        }
        C0925lr c0925lr = new C0925lr(obj, str, (W2.a) this.f12242o);
        c1188rr.f14025c.g1(new Yi(25, c0925lr));
        Ym ym = new Ym(8, this, c0925lr);
        C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
        ((W2.a) this.f12239l).a(ym, c0250Ad);
        c0925lr.a(new Rv(0, c0925lr, new C0339Ob(this, c0925lr, 28, false)), c0250Ad);
        return c0925lr;
    }

    public void c(int i6) {
        if (i6 != 16 && i6 != 24 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i6)));
        }
        this.f12238k = Integer.valueOf(i6);
    }

    public C0723h6 d(C0809j6 c0809j6) {
        synchronized (this.f12240m) {
            if (((C0853k6) this.f12243p) == null) {
                return new C0723h6();
            }
            try {
                if (((C0767i6) this.f12241n).C()) {
                    C0853k6 c0853k6 = (C0853k6) this.f12243p;
                    Parcel Q5 = c0853k6.Q();
                    AbstractC1467y5.c(Q5, c0809j6);
                    Parcel f0 = c0853k6.f0(Q5, 2);
                    C0723h6 c0723h6 = (C0723h6) AbstractC1467y5.a(f0, C0723h6.CREATOR);
                    f0.recycle();
                    return c0723h6;
                }
                C0853k6 c0853k62 = (C0853k6) this.f12243p;
                Parcel Q6 = c0853k62.Q();
                AbstractC1467y5.c(Q6, c0809j6);
                Parcel f02 = c0853k62.f0(Q6, 1);
                C0723h6 c0723h62 = (C0723h6) AbstractC1467y5.a(f02, C0723h6.CREATOR);
                f02.recycle();
                return c0723h62;
            } catch (RemoteException unused) {
                E1.k.f();
                return new C0723h6();
            }
        }
    }

    @Override // A1.f
    /* renamed from: e */
    public void mo8e() {
        if (((AtomicBoolean) this.f12243p).get()) {
            ((Ch) this.f12238k).y();
        }
    }

    @Override // A1.f
    public void f() {
        if (((AtomicBoolean) this.f12243p).get()) {
            ((Nh) this.f12239l).f();
            ((Ti) this.f12240m).f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public W2.a g(final C0339Ob c0339Ob, final Yi yi) {
        synchronized (this) {
            C1396wf K5 = yi.K((InterfaceC0836jq) c0339Ob.f9614m);
            C0618eq c0618eq = new C0618eq((String) this.f12241n);
            switch (K5.f15184a) {
                case 0:
                    K5.f15187d = c0618eq;
                    break;
                default:
                    K5.f15187d = c0618eq;
                    break;
            }
            final InterfaceC1442xh interfaceC1442xh = (InterfaceC1442xh) K5.c();
            interfaceC1442xh.h();
            interfaceC1442xh.h();
            B1.V0 v02 = interfaceC1442xh.h().f8777d;
            if (v02.f338C == null && v02.f343H == null) {
                Iq h6 = interfaceC1442xh.h();
                final C0574dq c0574dq = new C0574dq(yi, c0339Ob, h6.f8777d, h6.f8778f, (Wv) this.f12243p, h6.f8781j, null);
                return At.Z(Ov.r(((Qq) this.f12239l).s(c0339Ob, yi, interfaceC1442xh)), new Gv() { // from class: com.google.android.gms.internal.ads.cq
                    @Override // com.google.android.gms.internal.ads.Gv
                    public final W2.a k(Object obj) {
                        C0755hv a6;
                        C0679g6 c0679g6 = C0679g6.this;
                        C0339Ob c0339Ob2 = c0339Ob;
                        C0574dq c0574dq2 = c0574dq;
                        Yi yi2 = yi;
                        InterfaceC1442xh interfaceC1442xh2 = interfaceC1442xh;
                        C0662fq c0662fq = (C0662fq) obj;
                        if (c0662fq != null) {
                            c0679g6.getClass();
                            C0574dq c0574dq3 = new C0574dq(c0574dq2.f11903a, c0574dq2.f11904b, c0574dq2.f11905c, c0574dq2.f11906d, c0574dq2.e, c0574dq2.f11907f, c0662fq.f12183a);
                            if (c0662fq.f12185c != null) {
                                c0679g6.f12242o = null;
                                ((C1039oG) c0679g6.f12240m).e(c0574dq3);
                                return c0679g6.q(c0662fq.f12185c, c0339Ob2);
                            }
                            C1039oG c1039oG = (C1039oG) c0679g6.f12240m;
                            synchronized (c1039oG) {
                                c1039oG.f13366k = 2;
                                if (c1039oG.g()) {
                                    a6 = null;
                                } else {
                                    a6 = ((Vr) c1039oG.f13370o).a(c0574dq3);
                                }
                            }
                            if (a6 != null) {
                                c0679g6.f12242o = null;
                                return At.Z(a6, new D9(18, c0679g6), (Wv) c0679g6.f12243p);
                            }
                            ((C1039oG) c0679g6.f12240m).e(c0574dq3);
                            c0339Ob2 = new C0339Ob((InterfaceC0836jq) c0339Ob2.f9614m, c0662fq.f12184b, 27, false);
                        }
                        W2.a o5 = ((C1049oj) c0679g6.f12238k).o(c0339Ob2, yi2, interfaceC1442xh2);
                        c0679g6.f12242o = interfaceC1442xh2;
                        return o5;
                    }
                }, (Wv) this.f12243p);
            }
            this.f12242o = interfaceC1442xh;
            return ((C1049oj) this.f12238k).o(c0339Ob, yi, interfaceC1442xh);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public boolean h(B1.V0 v02, String str, K k5, Fo fo) {
        final int i6 = 1;
        final int i7 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        A1.r rVar = A1.r.f67A;
        com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
        Context context = (Context) this.f12242o;
        boolean f6 = com.google.android.gms.ads.internal.util.J.f(context);
        C1308uf c1308uf = (C1308uf) this.f12239l;
        if (f6 && v02.f338C == null) {
            E1.k.e("Failed to load the ad because app ID is missing.");
            c1308uf.a().execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.Ho

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0679g6 f8639l;

                {
                    this.f8639l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            Qq qq = (Qq) this.f8639l.f12240m;
                            ((Eo) qq.f9902n).z0(K.G(4, null, null));
                            return;
                        default:
                            Qq qq2 = (Qq) this.f8639l.f12240m;
                            ((Eo) qq2.f9902n).z0(K.G(6, null, null));
                            return;
                    }
                }
            });
            return false;
        }
        if (str == null) {
            E1.k.e("Ad unit ID should not be null for NativeAdLoader.");
            c1308uf.a().execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.Ho

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0679g6 f8639l;

                {
                    this.f8639l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i6) {
                        case 0:
                            Qq qq = (Qq) this.f8639l.f12240m;
                            ((Eo) qq.f9902n).z0(K.G(4, null, null));
                            return;
                        default:
                            Qq qq2 = (Qq) this.f8639l.f12240m;
                            ((Eo) qq2.f9902n).z0(K.G(6, null, null));
                            return;
                    }
                }
            });
            return false;
        }
        L.o(context, v02.f351p);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue() && v02.f351p) {
            ((Pl) c1308uf.f14858v.e()).e(true);
        }
        rVar.f75j.getClass();
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        Bundle g = L.g(new Pair("api-call", valueOf), new Pair("dynamite-enter", valueOf));
        Hq hq = (Hq) this.f12238k;
        hq.f8645a = v02;
        hq.f8662t = g;
        hq.f8655m = ((Go) k5).f8471b;
        Iq a6 = hq.a();
        InterfaceC1320ur u4 = K.u(context, L.c0(a6), 8, v02);
        Qq qq = (Qq) this.f12240m;
        Ao ao = (Ao) qq.f9901m;
        B1.O o5 = a6.f8785n;
        if (o5 != null) {
            ao.w(o5);
        }
        C1308uf c1308uf2 = c1308uf.f14827b;
        ?? obj = new Object();
        obj.f15890a = context;
        obj.f15891b = a6;
        C1530zh c1530zh = new C1530zh(obj);
        Ai ai = new Ai();
        ai.c(ao, c1308uf.a());
        Bi bi = new Bi(ai);
        RunnableC1496yr runnableC1496yr = null;
        C1089pf c1089pf = new C1089pf(c1308uf2, new C0922lo(19, null), new C1049oj(0, (Kj) qq.f9900l, ao.e()), bi, c1530zh, new Yi(), null, null);
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            runnableC1496yr = (RunnableC1496yr) c1089pf.e.e();
            runnableC1496yr.i(8);
            runnableC1496yr.b(v02.f361z);
            runnableC1496yr.f(v02.f358w);
        }
        ((Sq) c1308uf.f14806H.e()).b(1);
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1308uf.f14831d.e();
        C0653fh c0653fh = (C0653fh) c1089pf.f13582M0.e();
        C0925lr a7 = c0653fh.a(c0653fh.b());
        Zg zg = new Zg(c0250Ad, scheduledExecutorService, a7);
        this.f12243p = zg;
        a7.a(new Rv(objArr == true ? 1 : 0, a7, new C0339Ob(zg, new C0031n(this, (Yi) fo, runnableC1496yr, u4, c1089pf, 9, false), 14, objArr2 == true ? 1 : 0)), c0250Ad);
        return true;
    }

    public void i(int i6) {
        if (i6 >= 16) {
            this.f12239l = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i6)));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public Object j() {
        InterfaceC1442xh interfaceC1442xh;
        synchronized (this) {
            interfaceC1442xh = (InterfaceC1442xh) this.f12242o;
        }
        return interfaceC1442xh;
    }

    public synchronized C0767i6 k(C0922lo c0922lo, O4 o42) {
        return new C0767i6((Context) this.f12242o, A1.r.f67A.f83r.e(), c0922lo, o42);
    }

    public void l(int i6) {
        if (i6 >= 12 && i6 <= 16) {
            this.f12240m = Integer.valueOf(i6);
            return;
        }
        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i6)));
    }

    public C0679g6 m(InterfaceC0837jr interfaceC0837jr) {
        return o(new D9(20, interfaceC0837jr));
    }

    public void n(int i6) {
        if (i6 >= 10) {
            this.f12241n = Integer.valueOf(i6);
            return;
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i6)));
    }

    public C0679g6 o(Gv gv) {
        C1500yv Z5 = At.Z((W2.a) this.f12242o, gv, ((C1188rr) this.f12243p).f14023a);
        return new C0679g6((C1188rr) this.f12243p, this.f12240m, (String) this.f12238k, (W2.a) this.f12239l, (List) this.f12241n, Z5);
    }

    @Override // A1.f
    public synchronized void p(View view) {
        if (!((AtomicBoolean) this.f12243p).compareAndSet(false, true)) {
            return;
        }
        ((C1046og) this.f12242o).s();
        ((Pi) this.f12241n).i1(view);
    }

    public W2.a q(C0445ar c0445ar, C0339Ob c0339Ob) {
        InterfaceC1442xh interfaceC1442xh = c0445ar.f11362a;
        this.f12242o = interfaceC1442xh;
        if (c0445ar.f11364c != null) {
            if (interfaceC1442xh.c() != null) {
                Vp vp = c0445ar.f11364c.e;
                InterfaceC0793iq c6 = c0445ar.f11362a.c();
                vp.getClass();
                vp.f10733r = (Vp) c6;
            }
            return At.Q(c0445ar.f11364c);
        }
        interfaceC1442xh.e().g = c0445ar.f11363b;
        return ((C1049oj) this.f12238k).o(c0339Ob, null, c0445ar.f11362a);
    }

    public Hw r() {
        if (((Integer) this.f12238k) != null) {
            if (((Integer) this.f12239l) != null) {
                if (((Integer) this.f12240m) != null) {
                    Integer num = (Integer) this.f12241n;
                    if (num != null) {
                        if (((Gw) this.f12242o) != null) {
                            int intValue = num.intValue();
                            Gw gw = (Gw) this.f12242o;
                            if (gw == Gw.f8483m) {
                                if (intValue > 20) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
                                }
                            } else if (gw == Gw.f8484n) {
                                if (intValue > 28) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
                                }
                            } else if (gw == Gw.f8485o) {
                                if (intValue > 32) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
                                }
                            } else if (gw == Gw.f8486p) {
                                if (intValue > 48) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
                                }
                            } else if (gw == Gw.f8487q) {
                                if (intValue > 64) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
                                }
                            } else {
                                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                            }
                            return new Hw(((Integer) this.f12238k).intValue(), ((Integer) this.f12239l).intValue(), ((Integer) this.f12240m).intValue(), ((Integer) this.f12241n).intValue(), (C0974mw) this.f12243p, (Gw) this.f12242o);
                        }
                        throw new GeneralSecurityException("hash type is not set");
                    }
                    throw new GeneralSecurityException("tag size is not set");
                }
                throw new GeneralSecurityException("iv size is not set");
            }
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        throw new GeneralSecurityException("AES key size is not set");
    }

    public C0755hv s(C0910lc c0910lc, InterfaceC1183rm interfaceC1183rm, InterfaceC1183rm interfaceC1183rm2, Gv gv) {
        W2.a L5;
        String str = c0910lc.f12933n;
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        boolean c6 = com.google.android.gms.ads.internal.util.J.c(str);
        C0250Ad c0250Ad = (C0250Ad) this.f12238k;
        if (c6) {
            L5 = At.N(new Xl(1));
        } else {
            L5 = At.L(interfaceC1183rm.c(c0910lc), ExecutionException.class, new C0373Tf(7), c0250Ad);
        }
        return At.L(At.Z(At.Z(Ov.r(L5), new C0373Tf(6), c0250Ad), gv, c0250Ad), C1008nm.class, new A1.c(this, interfaceC1183rm2, c0910lc, gv, 3), c0250Ad);
    }

    public C0679g6 u(long j6) {
        W2.a a02 = At.a0((W2.a) this.f12242o, j6, TimeUnit.SECONDS, ((C1188rr) this.f12243p).f14024b);
        return new C0679g6((C1188rr) this.f12243p, this.f12240m, (String) this.f12238k, (W2.a) this.f12239l, (List) this.f12241n, a02);
    }

    public void v(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f12240m) {
            try {
                if (((Context) this.f12242o) != null) {
                    return;
                }
                this.f12242o = context.getApplicationContext();
                C1161r7 c1161r7 = AbstractC1293u7.f14481M3;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    y();
                } else {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14475L3)).booleanValue()) {
                        A1.r.f67A.f72f.n(new C0635f6(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x(O3 o32, C1389wF c1389wF, AbstractC0519ce abstractC0519ce) {
        if (c1389wF != null) {
            if (abstractC0519ce.a(c1389wF.f15144a) != -1) {
                o32.c(c1389wF, abstractC0519ce);
                return;
            }
            AbstractC0519ce abstractC0519ce2 = (AbstractC0519ce) ((Nu) this.f12240m).get(c1389wF);
            if (abstractC0519ce2 != null) {
                o32.c(c1389wF, abstractC0519ce2);
            }
        }
    }

    public void y() {
        synchronized (this.f12240m) {
            try {
                if (((Context) this.f12242o) != null && ((C0767i6) this.f12241n) == null) {
                    C0767i6 k5 = k(new C0922lo(7, this), new O4(10, this));
                    this.f12241n = k5;
                    k5.n();
                }
            } finally {
            }
        }
    }

    public void z(AbstractC0519ce abstractC0519ce) {
        O3 o32 = new O3(4);
        if (((AbstractC1191ru) this.f12239l).isEmpty()) {
            x(o32, (C1389wF) this.f12242o, abstractC0519ce);
            if (!Ct.u((C1389wF) this.f12243p, (C1389wF) this.f12242o)) {
                x(o32, (C1389wF) this.f12243p, abstractC0519ce);
            }
            if (!Ct.u((C1389wF) this.f12241n, (C1389wF) this.f12242o) && !Ct.u((C1389wF) this.f12241n, (C1389wF) this.f12243p)) {
                x(o32, (C1389wF) this.f12241n, abstractC0519ce);
            }
        } else {
            for (int i6 = 0; i6 < ((AbstractC1191ru) this.f12239l).size(); i6++) {
                x(o32, (C1389wF) ((AbstractC1191ru) this.f12239l).get(i6), abstractC0519ce);
            }
            if (!((AbstractC1191ru) this.f12239l).contains((C1389wF) this.f12241n)) {
                x(o32, (C1389wF) this.f12241n, abstractC0519ce);
            }
        }
        this.f12240m = o32.n();
    }

    public C0679g6(C1049oj c1049oj, Qq qq, C1039oG c1039oG, String str, Wv wv) {
        this.f12238k = c1049oj;
        this.f12239l = qq;
        this.f12240m = c1039oG;
        this.f12241n = str;
        this.f12243p = wv;
    }

    public C0679g6(C1188rr c1188rr, Object obj, String str, W2.a aVar, List list, W2.a aVar2) {
        this.f12243p = c1188rr;
        this.f12240m = obj;
        this.f12238k = str;
        this.f12239l = aVar;
        this.f12241n = list;
        this.f12242o = aVar2;
    }

    public /* synthetic */ C0679g6(String str) {
        this.f12239l = str;
    }
}

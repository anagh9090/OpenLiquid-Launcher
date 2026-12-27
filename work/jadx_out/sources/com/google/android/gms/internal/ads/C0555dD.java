package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.dD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0555dD implements Handler.Callback, InterfaceC1301uF, InterfaceC1299uD {

    /* renamed from: b0, reason: collision with root package name */
    public static final long f11778b0 = AbstractC1230sp.x(10000);

    /* renamed from: A, reason: collision with root package name */
    public final C0948mD f11779A;

    /* renamed from: B, reason: collision with root package name */
    public final P2.m f11780B;

    /* renamed from: C, reason: collision with root package name */
    public final long f11781C;

    /* renamed from: D, reason: collision with root package name */
    public final OD f11782D;

    /* renamed from: E, reason: collision with root package name */
    public AD f11783E;

    /* renamed from: F, reason: collision with root package name */
    public C1255tD f11784F;

    /* renamed from: G, reason: collision with root package name */
    public x1.c f11785G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f11786H;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11788J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f11789K;

    /* renamed from: M, reason: collision with root package name */
    public boolean f11791M;

    /* renamed from: P, reason: collision with root package name */
    public boolean f11794P;

    /* renamed from: Q, reason: collision with root package name */
    public int f11795Q;

    /* renamed from: R, reason: collision with root package name */
    public C0511cD f11796R;

    /* renamed from: S, reason: collision with root package name */
    public long f11797S;

    /* renamed from: T, reason: collision with root package name */
    public long f11798T;

    /* renamed from: U, reason: collision with root package name */
    public int f11799U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f11800V;

    /* renamed from: W, reason: collision with root package name */
    public PC f11801W;

    /* renamed from: Y, reason: collision with root package name */
    public SC f11803Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Cl f11804Z;

    /* renamed from: a0, reason: collision with root package name */
    public final MC f11805a0;

    /* renamed from: k, reason: collision with root package name */
    public final VE[] f11806k;

    /* renamed from: l, reason: collision with root package name */
    public final Set f11807l;

    /* renamed from: m, reason: collision with root package name */
    public final VE[] f11808m;

    /* renamed from: n, reason: collision with root package name */
    public final C0863kG f11809n;

    /* renamed from: o, reason: collision with root package name */
    public final C1039oG f11810o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0686gD f11811p;

    /* renamed from: q, reason: collision with root package name */
    public final C1258tG f11812q;

    /* renamed from: r, reason: collision with root package name */
    public final C0530cp f11813r;

    /* renamed from: s, reason: collision with root package name */
    public final HandlerThread f11814s;

    /* renamed from: t, reason: collision with root package name */
    public final Looper f11815t;

    /* renamed from: u, reason: collision with root package name */
    public final C0353Qd f11816u;

    /* renamed from: v, reason: collision with root package name */
    public final C0292Gd f11817v;

    /* renamed from: w, reason: collision with root package name */
    public final long f11818w;

    /* renamed from: x, reason: collision with root package name */
    public final C1538zp f11819x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f11820y;

    /* renamed from: z, reason: collision with root package name */
    public final C1537zo f11821z;

    /* renamed from: N, reason: collision with root package name */
    public int f11792N = 0;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11793O = false;

    /* renamed from: I, reason: collision with root package name */
    public boolean f11787I = false;

    /* renamed from: X, reason: collision with root package name */
    public long f11802X = -9223372036854775807L;

    /* renamed from: L, reason: collision with root package name */
    public long f11790L = -9223372036854775807L;

    public C0555dD(VE[] veArr, C0863kG c0863kG, C1039oG c1039oG, InterfaceC0686gD interfaceC0686gD, C1258tG c1258tG, HD hd, AD ad, MC mc, long j6, Looper looper, C1537zo c1537zo, Cl cl, OD od, SC sc) {
        this.f11804Z = cl;
        this.f11806k = veArr;
        this.f11809n = c0863kG;
        this.f11810o = c1039oG;
        this.f11811p = interfaceC0686gD;
        this.f11812q = c1258tG;
        this.f11783E = ad;
        this.f11805a0 = mc;
        this.f11781C = j6;
        this.f11821z = c1537zo;
        this.f11782D = od;
        this.f11803Y = sc;
        this.f11818w = interfaceC0686gD.e();
        C1306ud c1306ud = AbstractC0519ce.f11622a;
        C1255tD g = C1255tD.g(c1039oG);
        this.f11784F = g;
        this.f11785G = new x1.c(g);
        int length = veArr.length;
        this.f11808m = new VE[2];
        c0863kG.getClass();
        for (int i6 = 0; i6 < 2; i6++) {
            VE ve = veArr[i6];
            ve.f10587o = i6;
            ve.f10589p = od;
            ve.f10591q = c1537zo;
            ve.o0();
            VE[] veArr2 = this.f11808m;
            VE ve2 = veArr[i6];
            ve2.getClass();
            veArr2[i6] = ve2;
            VE ve3 = this.f11808m[i6];
            synchronized (ve3.f10579k) {
                ve3.f10539A = c0863kG;
            }
        }
        this.f11819x = new C1538zp(this);
        this.f11820y = new ArrayList();
        this.f11807l = Collections.newSetFromMap(new IdentityHashMap());
        this.f11816u = new C0353Qd();
        this.f11817v = new C0292Gd();
        c0863kG.f12782a = this;
        c0863kG.f12783b = c1258tG;
        this.f11800V = true;
        C0530cp a6 = c1537zo.a(looper, null);
        this.f11779A = new C0948mD(hd, a6, new C1103pt(11, this), sc);
        this.f11780B = new P2.m(this, hd, a6, od);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f11814s = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f11815t = looper2;
        this.f11813r = c1537zo.a(looper2, this);
    }

    public static boolean C(VE ve) {
        if (ve.f10593r != 0) {
            return true;
        }
        return false;
    }

    public static final void G(C1387wD c1387wD) {
        synchronized (c1387wD) {
        }
        try {
            c1387wD.f15125a.a(c1387wD.f15127c, c1387wD.f15128d);
        } finally {
            c1387wD.b(true);
        }
    }

    public static int H(C0353Qd c0353Qd, C0292Gd c0292Gd, int i6, boolean z5, Object obj, AbstractC0519ce abstractC0519ce, AbstractC0519ce abstractC0519ce2) {
        C0353Qd c0353Qd2 = c0353Qd;
        AbstractC0519ce abstractC0519ce3 = abstractC0519ce;
        Object obj2 = abstractC0519ce3.e(abstractC0519ce3.n(obj, c0292Gd).f8333c, c0353Qd, 0L).f9840a;
        for (int i7 = 0; i7 < abstractC0519ce2.c(); i7++) {
            if (abstractC0519ce2.e(i7, c0353Qd, 0L).f9840a.equals(obj2)) {
                return i7;
            }
        }
        int a6 = abstractC0519ce3.a(obj);
        int b2 = abstractC0519ce3.b();
        int i8 = 0;
        int i9 = -1;
        while (true) {
            if (i8 >= b2 || i9 != -1) {
                break;
            }
            AbstractC0519ce abstractC0519ce4 = abstractC0519ce3;
            int i10 = abstractC0519ce4.i(a6, c0292Gd, c0353Qd2, i6, z5);
            if (i10 == -1) {
                i9 = -1;
                break;
            }
            i9 = abstractC0519ce2.a(abstractC0519ce4.f(i10));
            i8++;
            abstractC0519ce3 = abstractC0519ce4;
            a6 = i10;
            c0353Qd2 = c0353Qd;
        }
        if (i9 == -1) {
            return -1;
        }
        return abstractC0519ce2.d(i9, c0292Gd, false).f8333c;
    }

    public static Pair M(AbstractC0519ce abstractC0519ce, C0511cD c0511cD, int i6, boolean z5, C0353Qd c0353Qd, C0292Gd c0292Gd) {
        AbstractC0519ce abstractC0519ce2;
        AbstractC0519ce abstractC0519ce3 = c0511cD.f11613a;
        if (!abstractC0519ce.o()) {
            if (true == abstractC0519ce3.o()) {
                abstractC0519ce2 = abstractC0519ce;
            } else {
                abstractC0519ce2 = abstractC0519ce3;
            }
            try {
                Pair l2 = abstractC0519ce2.l(c0353Qd, c0292Gd, c0511cD.f11614b, c0511cD.f11615c);
                if (!abstractC0519ce.equals(abstractC0519ce2)) {
                    if (abstractC0519ce.a(l2.first) != -1) {
                        if (abstractC0519ce2.n(l2.first, c0292Gd).e && abstractC0519ce2.e(c0292Gd.f8333c, c0353Qd, 0L).f9848k == abstractC0519ce2.a(l2.first)) {
                            return abstractC0519ce.l(c0353Qd, c0292Gd, abstractC0519ce.n(l2.first, c0292Gd).f8333c, c0511cD.f11615c);
                        }
                    } else {
                        int H5 = H(c0353Qd, c0292Gd, i6, z5, l2.first, abstractC0519ce2, abstractC0519ce);
                        if (H5 != -1) {
                            return abstractC0519ce.l(c0353Qd, c0292Gd, H5, -9223372036854775807L);
                        }
                        return null;
                    }
                }
                return l2;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }

    public final synchronized void A(Cl cl, long j6) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j6;
        boolean z5 = false;
        while (!((C0555dD) cl.f7545l).f11786H && j6 > 0) {
            try {
                wait(j6);
            } catch (InterruptedException unused) {
                z5 = true;
            }
            j6 = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    public final boolean B() {
        long f6;
        C0860kD c0860kD = this.f11779A.f13105j;
        if (c0860kD != null) {
            if (!c0860kD.f12769d) {
                f6 = 0;
            } else {
                f6 = c0860kD.f12766a.f();
            }
            if (f6 == Long.MIN_VALUE) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean D() {
        C0860kD c0860kD = this.f11779A.f13103h;
        long j6 = c0860kD.f12770f.e;
        if (c0860kD.f12769d) {
            if (j6 == -9223372036854775807L || this.f11784F.f14254q < j6 || !E()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean E() {
        C1255tD c1255tD = this.f11784F;
        if (c1255tD.f14249l && c1255tD.f14250m == 0) {
            return true;
        }
        return false;
    }

    public final boolean F(AbstractC0519ce abstractC0519ce, C1389wF c1389wF) {
        if (!c1389wF.b() && !abstractC0519ce.o()) {
            int i6 = abstractC0519ce.n(c1389wF.f15144a, this.f11817v).f8333c;
            C0353Qd c0353Qd = this.f11816u;
            abstractC0519ce.e(i6, c0353Qd, 0L);
            if (c0353Qd.b() && c0353Qd.g && c0353Qd.f9843d != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final synchronized boolean I() {
        if (!this.f11786H && this.f11815t.getThread().isAlive()) {
            this.f11813r.c(7);
            A(new Cl(24, this), this.f11781C);
            return this.f11786H;
        }
        return true;
    }

    public final long J(AbstractC0519ce abstractC0519ce, Object obj, long j6) {
        long elapsedRealtime;
        int i6 = abstractC0519ce.n(obj, this.f11817v).f8333c;
        C0353Qd c0353Qd = this.f11816u;
        abstractC0519ce.e(i6, c0353Qd, 0L);
        if (c0353Qd.f9843d == -9223372036854775807L || !c0353Qd.b() || !c0353Qd.g) {
            return -9223372036854775807L;
        }
        long j7 = c0353Qd.e;
        if (j7 == -9223372036854775807L) {
            elapsedRealtime = System.currentTimeMillis();
        } else {
            elapsedRealtime = j7 + SystemClock.elapsedRealtime();
        }
        return AbstractC1230sp.u(elapsedRealtime - c0353Qd.f9843d) - j6;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    public final long K(C1389wF c1389wF, long j6, boolean z5, boolean z6) {
        long j7;
        long j8;
        C0860kD c0860kD;
        v();
        z(false, true);
        if (z6 || this.f11784F.e == 3) {
            s(2);
        }
        C0948mD c0948mD = this.f11779A;
        C0860kD c0860kD2 = c0948mD.f13103h;
        C0860kD c0860kD3 = c0860kD2;
        while (c0860kD3 != null && !c1389wF.equals(c0860kD3.f12770f.f12918a)) {
            c0860kD3 = c0860kD3.f12775l;
        }
        if (z5 || c0860kD2 != c0860kD3 || (c0860kD3 != null && j6 + c0860kD3.f12778o < 0)) {
            VE[] veArr = this.f11806k;
            int length = veArr.length;
            for (int i6 = 0; i6 < 2; i6++) {
                O(veArr[i6]);
            }
            if (c0860kD3 != null) {
                while (c0948mD.f13103h != c0860kD3) {
                    c0948mD.g();
                }
                c0948mD.r(c0860kD3);
                c0860kD3.f12778o = 1000000000000L;
                a();
            }
        }
        if (c0860kD3 != null) {
            c0948mD.r(c0860kD3);
            if (!c0860kD3.f12769d) {
                C0904lD c0904lD = c0860kD3.f12770f;
                if (j6 == c0904lD.f12919b) {
                    c0860kD = c0860kD3;
                    j8 = j6;
                } else {
                    c0860kD = c0860kD3;
                    j8 = j6;
                    c0904lD = new C0904lD(c0904lD.f12918a, j8, c0904lD.f12920c, c0904lD.f12921d, c0904lD.e, c0904lD.f12922f, c0904lD.g, c0904lD.f12923h);
                }
                c0860kD.f12770f = c0904lD;
            } else {
                C0860kD c0860kD4 = c0860kD3;
                j8 = j6;
                if (c0860kD4.e) {
                    ?? r12 = c0860kD4.f12766a;
                    j7 = r12.a(j8);
                    r12.h(j7 - this.f11818w);
                    n(j7);
                    h();
                }
            }
            j7 = j8;
            n(j7);
            h();
        } else {
            c0948mD.o();
            n(j6);
            j7 = j6;
        }
        d(false);
        this.f11813r.c(2);
        return j7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        r4.f8335f.getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair L(AbstractC0519ce abstractC0519ce) {
        int i6;
        long j6 = 0;
        if (abstractC0519ce.o()) {
            return Pair.create(C1255tD.f14239s, 0L);
        }
        Pair l2 = abstractC0519ce.l(this.f11816u, this.f11817v, abstractC0519ce.g(this.f11793O), -9223372036854775807L);
        C1389wF n2 = this.f11779A.n(abstractC0519ce, l2.first);
        long longValue = ((Long) l2.second).longValue();
        if (n2.b()) {
            Object obj = n2.f15144a;
            C0292Gd c0292Gd = this.f11817v;
            abstractC0519ce.n(obj, c0292Gd);
            C0410a a6 = c0292Gd.f8335f.a(-1);
            int i7 = 0;
            while (true) {
                int[] iArr = a6.f11281d;
                if (i7 >= iArr.length || (i6 = iArr[i7]) == 0 || i6 == 1) {
                    break;
                }
                i7++;
            }
        } else {
            j6 = longValue;
        }
        return Pair.create(n2, Long.valueOf(j6));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1255tD N(C1389wF c1389wF, long j6, long j7, long j8, boolean z5, int i6) {
        boolean z6;
        VF vf;
        C1039oG c1039oG;
        List list;
        VF vf2;
        C1039oG c1039oG2;
        Iu iu;
        VF vf3;
        C1039oG c1039oG3;
        C0860kD c0860kD;
        int i7;
        boolean z7 = false;
        if (this.f11800V || j6 != this.f11784F.f14254q || !c1389wF.equals(this.f11784F.f14241b)) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f11800V = z6;
        m();
        C1255tD c1255tD = this.f11784F;
        VF vf4 = c1255tD.f14245h;
        C1039oG c1039oG4 = c1255tD.f14246i;
        List list2 = c1255tD.f14247j;
        if (this.f11780B.f2465a) {
            C0860kD c0860kD2 = this.f11779A.f13103h;
            if (c0860kD2 == null) {
                vf2 = VF.f10611d;
            } else {
                vf2 = c0860kD2.f12776m;
            }
            if (c0860kD2 == null) {
                c1039oG2 = this.f11810o;
            } else {
                c1039oG2 = c0860kD2.f12777n;
            }
            InterfaceC0951mG[] interfaceC0951mGArr = (InterfaceC0951mG[]) c1039oG2.f13368m;
            ?? abstractC0928lu = new AbstractC0928lu(4);
            boolean z8 = false;
            for (InterfaceC0951mG interfaceC0951mG : interfaceC0951mGArr) {
                if (interfaceC0951mG != null) {
                    C1471y9 c1471y9 = interfaceC0951mG.c(0).f7128k;
                    if (c1471y9 == null) {
                        abstractC0928lu.a(new C1471y9(-9223372036854775807L, new InterfaceC1032o9[0]));
                    } else {
                        abstractC0928lu.a(c1471y9);
                        z8 = true;
                    }
                }
            }
            if (z8) {
                iu = abstractC0928lu.f();
            } else {
                C1104pu c1104pu = AbstractC1191ru.f14031l;
                iu = Iu.f8795o;
            }
            Iu iu2 = iu;
            if (c0860kD2 != null) {
                C0904lD c0904lD = c0860kD2.f12770f;
                long j9 = c0904lD.f12920c;
                if (j9 != j7) {
                    if (j7 == j9) {
                        vf3 = vf2;
                        c1039oG3 = c1039oG2;
                    } else {
                        vf3 = vf2;
                        c1039oG3 = c1039oG2;
                        c0904lD = new C0904lD(c0904lD.f12918a, c0904lD.f12919b, j7, c0904lD.f12921d, c0904lD.e, c0904lD.f12922f, c0904lD.g, c0904lD.f12923h);
                    }
                    c0860kD2.f12770f = c0904lD;
                    c0860kD = this.f11779A.f13103h;
                    if (c0860kD != null) {
                        C1039oG c1039oG5 = c0860kD.f12777n;
                        int i8 = 0;
                        while (true) {
                            int length = this.f11806k.length;
                            if (i8 >= 2) {
                                break;
                            }
                            if (c1039oG5.d(i8)) {
                                i7 = 1;
                                if (this.f11806k[i8].f10581l != 1) {
                                    break;
                                }
                                ((C1519zD[]) c1039oG5.f13367l)[i8].getClass();
                            } else {
                                i7 = 1;
                            }
                            i8 += i7;
                        }
                    }
                    list = iu2;
                    vf = vf3;
                    c1039oG = c1039oG3;
                }
            }
            vf3 = vf2;
            c1039oG3 = c1039oG2;
            c0860kD = this.f11779A.f13103h;
            if (c0860kD != null) {
            }
            list = iu2;
            vf = vf3;
            c1039oG = c1039oG3;
        } else {
            if (!c1389wF.equals(c1255tD.f14241b)) {
                c1039oG4 = this.f11810o;
                vf4 = VF.f10611d;
                list2 = Iu.f8795o;
            }
            vf = vf4;
            c1039oG = c1039oG4;
            list = list2;
        }
        if (z5) {
            x1.c cVar = this.f11785G;
            if (cVar.f25023d && cVar.f25022c != 5) {
                if (i6 == 5) {
                    z7 = true;
                }
                K.M(z7);
            } else {
                cVar.f25020a = true;
                cVar.f25023d = true;
                cVar.f25022c = i6;
            }
        }
        C1255tD c1255tD2 = this.f11784F;
        long j10 = c1255tD2.f14252o;
        C0860kD c0860kD3 = this.f11779A.f13105j;
        long j11 = 0;
        if (c0860kD3 != null) {
            j11 = Math.max(0L, j10 - (this.f11797S - c0860kD3.f12778o));
        }
        return c1255tD2.b(c1389wF, j6, j7, j8, j11, vf, c1039oG, list);
    }

    public final void O(VE ve) {
        boolean z5;
        if (!C(ve)) {
            return;
        }
        C1538zp c1538zp = this.f11819x;
        boolean z6 = true;
        if (ve == ((VE) c1538zp.f15915o)) {
            c1538zp.f15916p = null;
            c1538zp.f15915o = null;
            c1538zp.f15911k = true;
        }
        int i6 = ve.f10593r;
        if (i6 == 2) {
            if (i6 == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.W(z5);
            ve.f10593r = 1;
            ve.h();
        }
        if (ve.f10593r != 1) {
            z6 = false;
        }
        K.W(z6);
        C0620es c0620es = ve.f10583m;
        c0620es.f12062l = null;
        c0620es.f12061k = null;
        ve.f10593r = 0;
        ve.f10595s = null;
        ve.f10597t = null;
        ve.f10605x = false;
        ve.m0();
        this.f11795Q--;
    }

    public final void a() {
        int length = this.f11806k.length;
        b(new boolean[2], this.f11779A.f13104i.c());
    }

    public final void b(boolean[] zArr, long j6) {
        VE[] veArr;
        int i6;
        Set set;
        C0948mD c0948mD;
        boolean z5;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        InterfaceC0816jD interfaceC0816jD;
        C0948mD c0948mD2 = this.f11779A;
        C0860kD c0860kD = c0948mD2.f13104i;
        C1039oG c1039oG = c0860kD.f12777n;
        int i8 = 0;
        while (true) {
            veArr = this.f11806k;
            int length = veArr.length;
            set = this.f11807l;
            if (i8 >= 2) {
                break;
            }
            if (!c1039oG.d(i8) && set.remove(veArr[i8])) {
                veArr[i8].l();
            }
            i8++;
        }
        int i9 = 0;
        for (i6 = 2; i9 < i6; i6 = 2) {
            if (c1039oG.d(i9)) {
                boolean z9 = zArr[i9];
                VE ve = veArr[i9];
                if (!C(ve)) {
                    C0860kD c0860kD2 = c0948mD2.f13104i;
                    if (c0860kD2 == c0948mD2.f13103h) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    C1039oG c1039oG2 = c0860kD2.f12777n;
                    C1519zD c1519zD = ((C1519zD[]) c1039oG2.f13367l)[i9];
                    InterfaceC0951mG interfaceC0951mG = ((InterfaceC0951mG[]) c1039oG2.f13368m)[i9];
                    if (interfaceC0951mG != null) {
                        i7 = interfaceC0951mG.f();
                    } else {
                        i7 = 0;
                    }
                    A0[] a0Arr = new A0[i7];
                    for (int i10 = 0; i10 < i7; i10++) {
                        a0Arr[i10] = interfaceC0951mG.c(i10);
                    }
                    if (E() && this.f11784F.e == 3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z9 && z6) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.f11795Q++;
                    set.add(ve);
                    PF pf = c0860kD2.f12768c[i9];
                    long j7 = c0860kD2.f12778o;
                    if (ve.f10593r == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    K.W(z8);
                    ve.f10585n = c1519zD;
                    ve.f10593r = 1;
                    ve.n0(z7, z5);
                    c0948mD = c0948mD2;
                    boolean z10 = true;
                    boolean z11 = z5;
                    ve.k(a0Arr, pf, j6, j7);
                    ve.f10605x = false;
                    ve.f10601v = j6;
                    ve.f10603w = j6;
                    ve.p0(j6, z7);
                    ve.a(11, new Object());
                    C1538zp c1538zp = this.f11819x;
                    c1538zp.getClass();
                    InterfaceC0816jD h02 = ve.h0();
                    if (h02 != null && h02 != (interfaceC0816jD = (InterfaceC0816jD) c1538zp.f15916p)) {
                        if (interfaceC0816jD == null) {
                            c1538zp.f15916p = h02;
                            c1538zp.f15915o = ve;
                            ((C1388wE) h02).c(((CD) c1538zp.f15913m).f7453n);
                        } else {
                            throw new PC(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                    }
                    if (z6 && z11) {
                        if (ve.f10593r != 1) {
                            z10 = false;
                        }
                        K.W(z10);
                        ve.f10593r = 2;
                        ve.g();
                        i9++;
                        c0948mD2 = c0948mD;
                    }
                    i9++;
                    c0948mD2 = c0948mD;
                }
            }
            c0948mD = c0948mD2;
            i9++;
            c0948mD2 = c0948mD;
        }
        c0860kD.g = true;
    }

    public final void c(int i6, IOException iOException) {
        PC pc = new PC(0, iOException, i6);
        C0860kD c0860kD = this.f11779A.f13103h;
        if (c0860kD != null) {
            pc = pc.a(c0860kD.f12770f.f12918a);
        }
        AbstractC0821jb.s("Playback error", pc);
        u(false, false);
        this.f11784F = this.f11784F.d(pc);
    }

    public final void d(boolean z5) {
        C1389wF c1389wF;
        long b2;
        C0860kD c0860kD = this.f11779A.f13105j;
        if (c0860kD == null) {
            c1389wF = this.f11784F.f14241b;
        } else {
            c1389wF = c0860kD.f12770f.f12918a;
        }
        boolean equals = this.f11784F.f14248k.equals(c1389wF);
        if (!equals) {
            this.f11784F = this.f11784F.a(c1389wF);
        }
        C1255tD c1255tD = this.f11784F;
        if (c0860kD == null) {
            b2 = c1255tD.f14254q;
        } else {
            b2 = c0860kD.b();
        }
        c1255tD.f14252o = b2;
        C1255tD c1255tD2 = this.f11784F;
        long j6 = c1255tD2.f14252o;
        C0860kD c0860kD2 = this.f11779A.f13105j;
        long j7 = 0;
        if (c0860kD2 != null) {
            j7 = Math.max(0L, j6 - (this.f11797S - c0860kD2.f12778o));
        }
        c1255tD2.f14253p = j7;
        if ((!equals || z5) && c0860kD != null && c0860kD.f12769d) {
            C1039oG c1039oG = c0860kD.f12777n;
            AbstractC0519ce abstractC0519ce = this.f11784F.f14240a;
            InterfaceC0951mG[] interfaceC0951mGArr = (InterfaceC0951mG[]) c1039oG.f13368m;
            this.f11811p.b(this.f11782D, this.f11806k, interfaceC0951mGArr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:229:0x020a, code lost:
    
        r4.f8335f.getClass();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x034e  */
    /* JADX WARN: Type inference failed for: r15v14, types: [com.google.android.gms.internal.ads.cD] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r2v55, types: [com.google.android.gms.internal.ads.mD] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v34, types: [com.google.android.gms.internal.ads.ce] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(AbstractC0519ce abstractC0519ce, boolean z5) {
        long j6;
        boolean z6;
        long j7;
        C1389wF c1389wF;
        C0292Gd c0292Gd;
        boolean z7;
        long j8;
        long j9;
        int i6;
        int i7;
        Object obj;
        boolean z8;
        boolean z9;
        boolean z10;
        int i8;
        boolean z11;
        boolean z12;
        AbstractC0519ce abstractC0519ce2;
        long j10;
        C0292Gd c0292Gd2;
        Object obj2;
        long j11;
        C1389wF n2;
        boolean z13;
        long j12;
        boolean z14;
        boolean z15;
        long j13;
        boolean z16;
        int i9;
        int i10;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        char c6;
        long j14;
        ?? r15;
        int i11;
        AbstractC0519ce abstractC0519ce3;
        C1389wF c1389wF2;
        long j15;
        Object obj3;
        long j16;
        int i12;
        char c7;
        boolean z22;
        AbstractC0519ce abstractC0519ce4;
        AbstractC0519ce abstractC0519ce5;
        long j17;
        long j18;
        C0948mD c0948mD;
        C0511cD c0511cD;
        long j19;
        Object obj4;
        boolean z23;
        long j20;
        AbstractC0519ce abstractC0519ce6;
        C1389wF c1389wF3;
        long j21;
        int i13;
        boolean z24;
        long j22;
        C1255tD c1255tD = this.f11784F;
        C0511cD c0511cD2 = this.f11796R;
        int i14 = this.f11792N;
        boolean z25 = this.f11793O;
        if (abstractC0519ce.o()) {
            abstractC0519ce2 = abstractC0519ce;
            n2 = C1255tD.f14239s;
            z14 = true;
            z16 = false;
            z15 = false;
            j13 = 0;
            j12 = -9223372036854775807L;
            z20 = false;
            j6 = -9223372036854775807L;
        } else {
            C0292Gd c0292Gd3 = this.f11817v;
            C1389wF c1389wF4 = c1255tD.f14241b;
            Object obj5 = c1389wF4.f15144a;
            AbstractC0519ce abstractC0519ce7 = c1255tD.f14240a;
            if (!abstractC0519ce7.o()) {
                j6 = -9223372036854775807L;
                if (!abstractC0519ce7.n(c1389wF4.f15144a, c0292Gd3).e) {
                    z6 = false;
                    if (c1255tD.f14241b.b() && !z6) {
                        j7 = c1255tD.f14254q;
                    } else {
                        j7 = c1255tD.f14242c;
                    }
                    Object obj6 = obj5;
                    C0353Qd c0353Qd = this.f11816u;
                    if (c0511cD2 == null) {
                        c1389wF = c1389wF4;
                        Pair M5 = M(abstractC0519ce, c0511cD2, i14, z25, c0353Qd, c0292Gd3);
                        if (M5 == null) {
                            i10 = abstractC0519ce.g(z25);
                            j9 = j7;
                            z17 = false;
                            z18 = false;
                            z19 = true;
                        } else {
                            if (c0511cD2.f11615c == j6) {
                                i10 = abstractC0519ce.n(M5.first, c0292Gd3).f8333c;
                                j9 = j7;
                                z17 = false;
                            } else {
                                Object obj7 = M5.first;
                                j9 = ((Long) M5.second).longValue();
                                obj6 = obj7;
                                i10 = -1;
                                z17 = true;
                            }
                            if (c1255tD.e == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            z19 = false;
                        }
                        z8 = z19;
                        j8 = j7;
                        i6 = i10;
                        c0292Gd = c0292Gd3;
                        z10 = z17;
                        z9 = z18;
                        i7 = -1;
                        z7 = false;
                    } else {
                        c1389wF = c1389wF4;
                        if (c1255tD.f14240a.o()) {
                            i6 = abstractC0519ce.g(z25);
                            c0292Gd = c0292Gd3;
                            j9 = j7;
                            j8 = j9;
                            i7 = -1;
                            z8 = false;
                            z12 = false;
                        } else if (abstractC0519ce.a(obj6) == -1) {
                            c0292Gd = c0292Gd3;
                            z7 = false;
                            int H5 = H(c0353Qd, c0292Gd, i14, z25, obj6, c1255tD.f14240a, abstractC0519ce);
                            c0353Qd = c0353Qd;
                            obj6 = obj6;
                            if (H5 == -1) {
                                i8 = abstractC0519ce.g(z25);
                                z11 = true;
                            } else {
                                i8 = H5;
                                z11 = false;
                            }
                            i6 = i8;
                            j8 = j7;
                            i7 = -1;
                            z9 = false;
                            z10 = false;
                            z8 = z11;
                            j9 = j8;
                        } else {
                            c0292Gd = c0292Gd3;
                            z7 = false;
                            z12 = false;
                            if (j7 == j6) {
                                i6 = abstractC0519ce.n(obj6, c0292Gd).f8333c;
                                j9 = j7;
                                j8 = j9;
                                i7 = -1;
                            } else if (z6) {
                                c1255tD.f14240a.n(c1389wF.f15144a, c0292Gd);
                                j8 = j7;
                                if (c1255tD.f14240a.e(c0292Gd.f8333c, c0353Qd, 0L).f9848k == c1255tD.f14240a.a(c1389wF.f15144a)) {
                                    Pair l2 = abstractC0519ce.l(c0353Qd, c0292Gd, abstractC0519ce.n(obj6, c0292Gd).f8333c, j8);
                                    c0353Qd = c0353Qd;
                                    c0292Gd = c0292Gd;
                                    obj = l2.first;
                                    j9 = ((Long) l2.second).longValue();
                                } else {
                                    obj = obj6;
                                    j9 = j8;
                                }
                                obj6 = obj;
                                i6 = -1;
                                i7 = -1;
                                z8 = false;
                                z9 = false;
                                z10 = true;
                            } else {
                                j8 = j7;
                                j9 = j8;
                                i6 = -1;
                                i7 = -1;
                            }
                            z8 = false;
                        }
                        z9 = false;
                        z10 = false;
                        z7 = z12;
                    }
                    if (i6 == i7) {
                        c0292Gd2 = c0292Gd;
                        int i15 = i6;
                        abstractC0519ce2 = abstractC0519ce;
                        Pair l5 = abstractC0519ce2.l(c0353Qd, c0292Gd2, i15, -9223372036854775807L);
                        Object obj8 = l5.first;
                        j10 = ((Long) l5.second).longValue();
                        obj2 = obj8;
                        j11 = j6;
                    } else {
                        abstractC0519ce2 = abstractC0519ce;
                        j10 = j9;
                        c0292Gd2 = c0292Gd;
                        obj2 = obj6;
                        j11 = j10;
                    }
                    n2 = this.f11779A.n(abstractC0519ce2, obj2);
                    if (!c1389wF.f15144a.equals(obj2) && !c1389wF.b() && !n2.b()) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    C0292Gd n5 = abstractC0519ce2.n(obj2, c0292Gd2);
                    if (!z6 && j8 == j11 && c1389wF.f15144a.equals(n2.f15144a)) {
                        if (c1389wF.b()) {
                            n5.c(c1389wF.f15145b);
                        }
                        if (n2.b()) {
                            n5.c(-1);
                        }
                    }
                    if (true == z13) {
                        n2 = c1389wF;
                    }
                    if (n2.b()) {
                        if (n2.equals(c1389wF)) {
                            j10 = c1255tD.f14254q;
                        } else {
                            abstractC0519ce2.n(n2.f15144a, c0292Gd2);
                            int i16 = n2.f15146c;
                            C0410a a6 = c0292Gd2.f8335f.a(n2.f15145b);
                            int i17 = 0;
                            while (true) {
                                int[] iArr = a6.f11281d;
                                if (i17 >= iArr.length || (i9 = iArr[i17]) == 0 || i9 == 1) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                            j10 = 0;
                        }
                    }
                    j12 = j11;
                    z14 = z8;
                    z15 = z10;
                    j13 = j10;
                    z16 = z9;
                    z20 = z7;
                }
            } else {
                j6 = -9223372036854775807L;
            }
            z6 = true;
            if (c1255tD.f14241b.b()) {
            }
            j7 = c1255tD.f14242c;
            Object obj62 = obj5;
            C0353Qd c0353Qd2 = this.f11816u;
            if (c0511cD2 == null) {
            }
            if (i6 == i7) {
            }
            n2 = this.f11779A.n(abstractC0519ce2, obj2);
            if (!c1389wF.f15144a.equals(obj2)) {
            }
            z13 = false;
            C0292Gd n52 = abstractC0519ce2.n(obj2, c0292Gd2);
            if (!z6) {
                if (c1389wF.b()) {
                }
                if (n2.b()) {
                }
            }
            if (true == z13) {
            }
            if (n2.b()) {
            }
            j12 = j11;
            z14 = z8;
            z15 = z10;
            j13 = j10;
            z16 = z9;
            z20 = z7;
        }
        if (!this.f11784F.f14241b.equals(n2) || j13 != this.f11784F.f14254q) {
            z21 = true;
        } else {
            z21 = false;
        }
        if (z14) {
            try {
                if (this.f11784F.e != 1) {
                    c6 = 4;
                    try {
                        s(4);
                    } catch (Throwable th) {
                        th = th;
                        j14 = j12;
                        i11 = 2;
                        r15 = 0;
                        abstractC0519ce3 = abstractC0519ce2;
                        c1389wF2 = n2;
                        C1255tD c1255tD2 = this.f11784F;
                        AbstractC0519ce abstractC0519ce8 = c1255tD2.f14240a;
                        C1389wF c1389wF5 = c1255tD2.f14241b;
                        boolean z26 = true;
                        if (true == z15) {
                        }
                        C1389wF c1389wF6 = c1389wF2;
                        y(abstractC0519ce3, c1389wF6, abstractC0519ce8, c1389wF5, j15, false);
                        if (!z21) {
                        }
                        C1255tD c1255tD3 = this.f11784F;
                        obj3 = c1255tD3.f14241b.f15144a;
                        AbstractC0519ce abstractC0519ce9 = c1255tD3.f14240a;
                        if (z21) {
                        }
                        z26 = false;
                        long j23 = this.f11784F.f14243d;
                        if (abstractC0519ce3.a(obj3) != -1) {
                        }
                        this.f11784F = N(c1389wF6, j16, j14, j23, z26, i12);
                        m();
                        o(abstractC0519ce3, this.f11784F.f14240a);
                        this.f11784F = this.f11784F.f(abstractC0519ce3);
                        if (!abstractC0519ce3.o()) {
                        }
                        d(false);
                        this.f11813r.c(i11);
                        throw th;
                    }
                } else {
                    c6 = 4;
                }
                l(z20, z20, z20, true);
                c7 = c6;
            } catch (Throwable th2) {
                th = th2;
                j14 = j12;
                i11 = 2;
                r15 = 0;
                abstractC0519ce3 = abstractC0519ce2;
                c1389wF2 = n2;
                C1255tD c1255tD22 = this.f11784F;
                AbstractC0519ce abstractC0519ce82 = c1255tD22.f14240a;
                C1389wF c1389wF52 = c1255tD22.f14241b;
                boolean z262 = true;
                if (true == z15) {
                }
                C1389wF c1389wF62 = c1389wF2;
                y(abstractC0519ce3, c1389wF62, abstractC0519ce82, c1389wF52, j15, false);
                if (!z21) {
                }
                C1255tD c1255tD32 = this.f11784F;
                obj3 = c1255tD32.f14241b.f15144a;
                AbstractC0519ce abstractC0519ce92 = c1255tD32.f14240a;
                if (z21) {
                }
                z262 = false;
                long j232 = this.f11784F.f14243d;
                if (abstractC0519ce3.a(obj3) != -1) {
                }
                this.f11784F = N(c1389wF62, j16, j14, j232, z262, i12);
                m();
                o(abstractC0519ce3, this.f11784F.f14240a);
                this.f11784F = this.f11784F.f(abstractC0519ce3);
                if (!abstractC0519ce3.o()) {
                }
                d(false);
                this.f11813r.c(i11);
                throw th;
            }
        } else {
            c7 = 4;
        }
        VE[] veArr = this.f11806k;
        int length = veArr.length;
        int i18 = 0;
        ?? r7 = c7;
        while (i18 < 2) {
            VE ve = veArr[i18];
            if (!AbstractC1230sp.c(ve.f10609z, abstractC0519ce2)) {
                ve.f10609z = abstractC0519ce2;
            }
            i18++;
            r7 = 4;
        }
        try {
            if (!z21) {
                try {
                    C0948mD c0948mD2 = this.f11779A;
                    long j24 = this.f11797S;
                    C0860kD c0860kD = c0948mD2.f13104i;
                    if (c0860kD == null) {
                        abstractC0519ce5 = abstractC0519ce;
                        j18 = j24;
                        j17 = 0;
                    } else {
                        long j25 = c0860kD.f12778o;
                        if (c0860kD.f12769d) {
                            long j26 = j25;
                            int i19 = 0;
                            while (true) {
                                try {
                                    VE[] veArr2 = this.f11806k;
                                    int length2 = veArr2.length;
                                    if (i19 < 2) {
                                        if (C(veArr2[i19])) {
                                            VE ve2 = this.f11806k[i19];
                                            if (ve2.f10595s == c0860kD.f12768c[i19]) {
                                                c0948mD = c0948mD2;
                                                long j27 = ve2.f10603w;
                                                if (j27 == Long.MIN_VALUE) {
                                                    abstractC0519ce5 = abstractC0519ce;
                                                    c0948mD2 = c0948mD;
                                                    j17 = Long.MIN_VALUE;
                                                    break;
                                                } else {
                                                    j26 = Math.max(j27, j26);
                                                    i19++;
                                                    c0948mD2 = c0948mD;
                                                }
                                            }
                                        }
                                        c0948mD = c0948mD2;
                                        i19++;
                                        c0948mD2 = c0948mD;
                                    } else {
                                        abstractC0519ce5 = abstractC0519ce;
                                        j17 = j26;
                                        break;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c1389wF2 = n2;
                                    j14 = j12;
                                    i11 = 2;
                                    r15 = 0;
                                    abstractC0519ce3 = abstractC0519ce;
                                    C1255tD c1255tD222 = this.f11784F;
                                    AbstractC0519ce abstractC0519ce822 = c1255tD222.f14240a;
                                    C1389wF c1389wF522 = c1255tD222.f14241b;
                                    boolean z2622 = true;
                                    if (true == z15) {
                                    }
                                    C1389wF c1389wF622 = c1389wF2;
                                    y(abstractC0519ce3, c1389wF622, abstractC0519ce822, c1389wF522, j15, false);
                                    if (!z21) {
                                    }
                                    C1255tD c1255tD322 = this.f11784F;
                                    obj3 = c1255tD322.f14241b.f15144a;
                                    AbstractC0519ce abstractC0519ce922 = c1255tD322.f14240a;
                                    if (z21) {
                                    }
                                    z2622 = false;
                                    long j2322 = this.f11784F.f14243d;
                                    if (abstractC0519ce3.a(obj3) != -1) {
                                    }
                                    this.f11784F = N(c1389wF622, j16, j14, j2322, z2622, i12);
                                    m();
                                    o(abstractC0519ce3, this.f11784F.f14240a);
                                    this.f11784F = this.f11784F.f(abstractC0519ce3);
                                    if (!abstractC0519ce3.o()) {
                                    }
                                    d(false);
                                    this.f11813r.c(i11);
                                    throw th;
                                }
                            }
                        } else {
                            abstractC0519ce5 = abstractC0519ce;
                            j17 = j25;
                        }
                        j18 = j24;
                    }
                    z20 = false;
                    c0511cD = null;
                    c0511cD = null;
                    try {
                        if (!c0948mD2.t(abstractC0519ce5, j18, j17)) {
                            q(false);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r7 = abstractC0519ce5;
                        c1389wF2 = n2;
                        abstractC0519ce4 = r7;
                        z22 = z20;
                        j14 = j12;
                        i11 = 2;
                        abstractC0519ce3 = abstractC0519ce4;
                        r15 = z22;
                        C1255tD c1255tD2222 = this.f11784F;
                        AbstractC0519ce abstractC0519ce8222 = c1255tD2222.f14240a;
                        C1389wF c1389wF5222 = c1255tD2222.f14241b;
                        boolean z26222 = true;
                        if (true == z15) {
                        }
                        C1389wF c1389wF6222 = c1389wF2;
                        y(abstractC0519ce3, c1389wF6222, abstractC0519ce8222, c1389wF5222, j15, false);
                        if (!z21) {
                        }
                        C1255tD c1255tD3222 = this.f11784F;
                        obj3 = c1255tD3222.f14241b.f15144a;
                        AbstractC0519ce abstractC0519ce9222 = c1255tD3222.f14240a;
                        if (z21) {
                        }
                        z26222 = false;
                        long j23222 = this.f11784F.f14243d;
                        if (abstractC0519ce3.a(obj3) != -1) {
                        }
                        this.f11784F = N(c1389wF6222, j16, j14, j23222, z26222, i12);
                        m();
                        o(abstractC0519ce3, this.f11784F.f14240a);
                        this.f11784F = this.f11784F.f(abstractC0519ce3);
                        if (!abstractC0519ce3.o()) {
                        }
                        d(false);
                        this.f11813r.c(i11);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r7 = abstractC0519ce;
                    z20 = false;
                }
            } else {
                r7 = abstractC0519ce2;
                c0511cD = null;
                c0511cD = null;
                z22 = false;
                z20 = false;
                if (!r7.o()) {
                    try {
                        for (C0860kD c0860kD2 = this.f11779A.f13103h; c0860kD2 != null; c0860kD2 = c0860kD2.f12775l) {
                            if (c0860kD2.f12770f.f12918a.equals(n2)) {
                                C0904lD m5 = this.f11779A.m(r7, c0860kD2.f12770f);
                                c0860kD2.f12770f = m5;
                                Object obj9 = c0860kD2.f12766a;
                                if (obj9 instanceof C0644fF) {
                                    long j28 = m5.f12921d;
                                    if (j28 == j6) {
                                        j28 = Long.MIN_VALUE;
                                    }
                                    ((C0644fF) obj9).f12116o = j28;
                                }
                            }
                        }
                        C0948mD c0948mD3 = this.f11779A;
                        if (c0948mD3.f13103h != c0948mD3.f13104i) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        c1389wF2 = n2;
                        j22 = j13;
                    } catch (Throwable th6) {
                        th = th6;
                        c1389wF2 = n2;
                        abstractC0519ce4 = r7;
                        z22 = z20;
                        j14 = j12;
                        i11 = 2;
                        abstractC0519ce3 = abstractC0519ce4;
                        r15 = z22;
                        C1255tD c1255tD22222 = this.f11784F;
                        AbstractC0519ce abstractC0519ce82222 = c1255tD22222.f14240a;
                        C1389wF c1389wF52222 = c1255tD22222.f14241b;
                        boolean z262222 = true;
                        if (true == z15) {
                            j15 = j6;
                        } else {
                            j15 = j13;
                        }
                        C1389wF c1389wF62222 = c1389wF2;
                        y(abstractC0519ce3, c1389wF62222, abstractC0519ce82222, c1389wF52222, j15, false);
                        if (!z21 || j14 != this.f11784F.f14242c) {
                            C1255tD c1255tD32222 = this.f11784F;
                            obj3 = c1255tD32222.f14241b.f15144a;
                            AbstractC0519ce abstractC0519ce92222 = c1255tD32222.f14240a;
                            if (z21 || !z5 || abstractC0519ce92222.o() || abstractC0519ce92222.n(obj3, this.f11817v).e) {
                                z262222 = false;
                            }
                            long j232222 = this.f11784F.f14243d;
                            if (abstractC0519ce3.a(obj3) != -1) {
                                j16 = j13;
                                i12 = 4;
                            } else {
                                j16 = j13;
                                i12 = 3;
                            }
                            this.f11784F = N(c1389wF62222, j16, j14, j232222, z262222, i12);
                        }
                        m();
                        o(abstractC0519ce3, this.f11784F.f14240a);
                        this.f11784F = this.f11784F.f(abstractC0519ce3);
                        if (!abstractC0519ce3.o()) {
                            this.f11796R = r15;
                        }
                        d(false);
                        this.f11813r.c(i11);
                        throw th;
                    }
                    try {
                        j13 = K(c1389wF2, j22, z24, z16);
                        C1255tD c1255tD4 = this.f11784F;
                        AbstractC0519ce abstractC0519ce10 = c1255tD4.f14240a;
                        C1389wF c1389wF7 = c1255tD4.f14241b;
                        if (true == z15) {
                            j19 = j6;
                        } else {
                            j19 = j13;
                        }
                        C1389wF c1389wF8 = c1389wF2;
                        y(abstractC0519ce, c1389wF8, abstractC0519ce10, c1389wF7, j19, false);
                        if (z21 && j12 == this.f11784F.f14242c) {
                            abstractC0519ce6 = abstractC0519ce;
                        } else {
                            C1255tD c1255tD5 = this.f11784F;
                            obj4 = c1255tD5.f14241b.f15144a;
                            AbstractC0519ce abstractC0519ce11 = c1255tD5.f14240a;
                            if (!z21 && z5 && !abstractC0519ce11.o() && !abstractC0519ce11.n(obj4, this.f11817v).e) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            long j29 = this.f11784F.f14243d;
                            if (abstractC0519ce.a(obj4) != -1) {
                                j20 = j12;
                                abstractC0519ce6 = abstractC0519ce;
                                c1389wF3 = c1389wF8;
                                j21 = j13;
                                i13 = 4;
                            } else {
                                j20 = j12;
                                abstractC0519ce6 = abstractC0519ce;
                                c1389wF3 = c1389wF8;
                                j21 = j13;
                                i13 = 3;
                            }
                            this.f11784F = N(c1389wF3, j21, j20, j29, z23, i13);
                        }
                        m();
                        o(abstractC0519ce6, this.f11784F.f14240a);
                        this.f11784F = this.f11784F.f(abstractC0519ce6);
                        if (!abstractC0519ce6.o()) {
                            this.f11796R = c0511cD;
                        }
                        d(false);
                        this.f11813r.c(2);
                    } catch (Throwable th7) {
                        th = th7;
                        j13 = j22;
                        abstractC0519ce4 = r7;
                        j14 = j12;
                        i11 = 2;
                        abstractC0519ce3 = abstractC0519ce4;
                        r15 = z22;
                        C1255tD c1255tD222222 = this.f11784F;
                        AbstractC0519ce abstractC0519ce822222 = c1255tD222222.f14240a;
                        C1389wF c1389wF522222 = c1255tD222222.f14241b;
                        boolean z2622222 = true;
                        if (true == z15) {
                        }
                        C1389wF c1389wF622222 = c1389wF2;
                        y(abstractC0519ce3, c1389wF622222, abstractC0519ce822222, c1389wF522222, j15, false);
                        if (!z21) {
                        }
                        C1255tD c1255tD322222 = this.f11784F;
                        obj3 = c1255tD322222.f14241b.f15144a;
                        AbstractC0519ce abstractC0519ce922222 = c1255tD322222.f14240a;
                        if (z21) {
                        }
                        z2622222 = false;
                        long j2322222 = this.f11784F.f14243d;
                        if (abstractC0519ce3.a(obj3) != -1) {
                        }
                        this.f11784F = N(c1389wF622222, j16, j14, j2322222, z2622222, i12);
                        m();
                        o(abstractC0519ce3, this.f11784F.f14240a);
                        this.f11784F = this.f11784F.f(abstractC0519ce3);
                        if (!abstractC0519ce3.o()) {
                        }
                        d(false);
                        this.f11813r.c(i11);
                        throw th;
                    }
                }
            }
            c1389wF2 = n2;
            C1255tD c1255tD42 = this.f11784F;
            AbstractC0519ce abstractC0519ce102 = c1255tD42.f14240a;
            C1389wF c1389wF72 = c1255tD42.f14241b;
            if (true == z15) {
            }
            C1389wF c1389wF82 = c1389wF2;
            y(abstractC0519ce, c1389wF82, abstractC0519ce102, c1389wF72, j19, false);
            if (z21) {
            }
            C1255tD c1255tD52 = this.f11784F;
            obj4 = c1255tD52.f14241b.f15144a;
            AbstractC0519ce abstractC0519ce112 = c1255tD52.f14240a;
            if (!z21) {
            }
            z23 = false;
            long j292 = this.f11784F.f14243d;
            if (abstractC0519ce.a(obj4) != -1) {
            }
            this.f11784F = N(c1389wF3, j21, j20, j292, z23, i13);
            m();
            o(abstractC0519ce6, this.f11784F.f14240a);
            this.f11784F = this.f11784F.f(abstractC0519ce6);
            if (!abstractC0519ce6.o()) {
            }
            d(false);
            this.f11813r.c(2);
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final void f(C0398Ya c0398Ya, float f6, boolean z5, boolean z6) {
        C0398Ya c0398Ya2;
        int i6;
        if (z5) {
            if (z6) {
                this.f11785G.a(1);
            }
            C1255tD c1255tD = this.f11784F;
            C1255tD c1255tD2 = new C1255tD(c1255tD.f14240a, c1255tD.f14241b, c1255tD.f14242c, c1255tD.f14243d, c1255tD.e, c1255tD.f14244f, c1255tD.g, c1255tD.f14245h, c1255tD.f14246i, c1255tD.f14247j, c1255tD.f14248k, c1255tD.f14249l, c1255tD.f14250m, c0398Ya, c1255tD.f14252o, c1255tD.f14253p, c1255tD.f14254q, c1255tD.f14255r);
            c0398Ya2 = c0398Ya;
            this.f11784F = c1255tD2;
        } else {
            c0398Ya2 = c0398Ya;
        }
        float f7 = c0398Ya2.f11040a;
        C0860kD c0860kD = this.f11779A.f13103h;
        while (true) {
            i6 = 0;
            if (c0860kD == null) {
                break;
            }
            InterfaceC0951mG[] interfaceC0951mGArr = (InterfaceC0951mG[]) c0860kD.f12777n.f13368m;
            int length = interfaceC0951mGArr.length;
            while (i6 < length) {
                InterfaceC0951mG interfaceC0951mG = interfaceC0951mGArr[i6];
                i6++;
            }
            c0860kD = c0860kD.f12775l;
        }
        VE[] veArr = this.f11806k;
        int length2 = veArr.length;
        while (i6 < 2) {
            VE ve = veArr[i6];
            if (ve != null) {
                ve.m(f6, c0398Ya2.f11040a);
            }
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final /* bridge */ /* synthetic */ void g(QF qf) {
        this.f11813r.a(9, (InterfaceC1345vF) qf).a();
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, com.google.android.gms.internal.ads.hD] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    public final void h() {
        long f6;
        long max;
        long j6;
        boolean d6;
        boolean z5;
        boolean z6;
        long j7 = -9223372036854775807L;
        boolean z7 = false;
        if (!B()) {
            d6 = false;
        } else {
            C0860kD c0860kD = this.f11779A.f13105j;
            if (!c0860kD.f12769d) {
                f6 = 0;
            } else {
                f6 = c0860kD.f12766a.f();
            }
            C0860kD c0860kD2 = this.f11779A.f13105j;
            if (c0860kD2 == null) {
                max = 0;
            } else {
                max = Math.max(0L, f6 - (this.f11797S - c0860kD2.f12778o));
            }
            C0860kD c0860kD3 = this.f11779A.f13103h;
            if (F(this.f11784F.f14240a, c0860kD.f12770f.f12918a)) {
                j6 = this.f11805a0.f9295h;
            } else {
                j6 = -9223372036854775807L;
            }
            OD od = this.f11782D;
            AbstractC0519ce abstractC0519ce = this.f11784F.f14240a;
            float f7 = this.f11819x.f().f11040a;
            boolean z8 = this.f11784F.f14249l;
            C0642fD c0642fD = new C0642fD(od, max, f7, this.f11789K, j6);
            d6 = this.f11811p.d(c0642fD);
            C0860kD c0860kD4 = this.f11779A.f13103h;
            if (!d6 && c0860kD4.f12769d && max < 500000 && this.f11818w > 0) {
                c0860kD4.f12766a.h(this.f11784F.f14254q);
                d6 = this.f11811p.d(c0642fD);
            }
        }
        this.f11791M = d6;
        if (d6) {
            C0860kD c0860kD5 = this.f11779A.f13105j;
            long j8 = this.f11797S;
            float f8 = this.f11819x.f().f11040a;
            long j9 = this.f11790L;
            if (c0860kD5.f12775l == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.W(z5);
            long j10 = j8 - c0860kD5.f12778o;
            ?? obj = new Object();
            obj.f12355b = -3.4028235E38f;
            obj.f12356c = -9223372036854775807L;
            obj.f12354a = j10;
            if (f8 > 0.0f || f8 == -3.4028235E38f) {
                z6 = true;
            } else {
                z6 = false;
            }
            K.M(z6);
            obj.f12355b = f8;
            if (j9 < 0) {
                if (j9 != -9223372036854775807L) {
                    j7 = j9;
                    K.M(z7);
                    obj.f12356c = j7;
                    c0860kD5.f12766a.l(new C0774iD(obj));
                }
            } else {
                j7 = j9;
            }
            z7 = true;
            K.M(z7);
            obj.f12356c = j7;
            c0860kD5.f12766a.l(new C0774iD(obj));
        }
        w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:380:0x08ee, code lost:
    
        if (r2.a(new com.google.android.gms.internal.ads.C0642fD(r4, r29, r5, r1.f11789K, r6)) != false) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x092c, code lost:
    
        if (r3 == false) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0398, code lost:
    
        r1.f11817v.f8335f.getClass();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0664 A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x06be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x06ec A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06f7 A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0745 A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0758 A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x076d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x09d7 A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x09ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x09ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x08fd A[Catch: RuntimeException -> 0x0023, IOException -> 0x0026, ot -> 0x0029, ua -> 0x002c, AE -> 0x002f, PC -> 0x0032, TryCatch #11 {RuntimeException -> 0x0023, blocks: (B:3:0x0008, B:4:0x000d, B:7:0x0011, B:11:0x0035, B:12:0x004c, B:13:0x0053, B:14:0x005a, B:17:0x0061, B:19:0x006a, B:21:0x0078, B:23:0x007f, B:24:0x0089, B:25:0x009c, B:26:0x00b4, B:27:0x00be, B:28:0x00bf, B:30:0x00ce, B:31:0x00d6, B:32:0x00e3, B:34:0x00f0, B:35:0x0106, B:36:0x0115, B:37:0x0120, B:39:0x0130, B:40:0x013a, B:41:0x014c, B:43:0x0156, B:46:0x0161, B:47:0x0168, B:48:0x0175, B:51:0x017c, B:53:0x0184, B:55:0x0188, B:57:0x018e, B:59:0x0196, B:61:0x019e, B:63:0x01a1, B:68:0x01a6, B:76:0x01b2, B:78:0x01b3, B:81:0x01ba, B:83:0x01c8, B:84:0x01cb, B:86:0x01d0, B:88:0x01e0, B:89:0x01e3, B:90:0x01e8, B:91:0x01ed, B:93:0x01f7, B:97:0x0200, B:99:0x0204, B:102:0x020b, B:104:0x0212, B:106:0x021a, B:108:0x021f, B:110:0x0229, B:114:0x0232, B:116:0x025e, B:117:0x027e, B:660:0x02a9, B:662:0x02ad, B:663:0x02b0, B:671:0x02ba, B:119:0x02cd, B:120:0x02d2, B:121:0x02da, B:505:0x02f9, B:508:0x0327, B:516:0x0466, B:517:0x0429, B:541:0x0425, B:568:0x047c, B:569:0x0484, B:589:0x034b, B:592:0x0361, B:594:0x0365, B:596:0x0373, B:597:0x0387, B:599:0x038c, B:602:0x0393, B:606:0x0398, B:610:0x03a5, B:122:0x048a, B:124:0x04a9, B:126:0x04b6, B:128:0x04be, B:131:0x04c5, B:133:0x04cc, B:135:0x04d4, B:137:0x04dc, B:139:0x04e8, B:141:0x04fd, B:142:0x0502, B:143:0x0505, B:145:0x0509, B:146:0x0516, B:150:0x063d, B:152:0x0645, B:154:0x064d, B:157:0x0653, B:158:0x065f, B:160:0x0664, B:162:0x066c, B:167:0x067c, B:169:0x0680, B:171:0x0688, B:172:0x068e, B:174:0x0693, B:176:0x069c, B:179:0x06b0, B:181:0x06b6, B:166:0x06bb, B:188:0x06c0, B:190:0x06c4, B:233:0x076e, B:234:0x0773, B:239:0x077f, B:241:0x0787, B:242:0x078c, B:244:0x0798, B:245:0x07b1, B:247:0x07b6, B:249:0x07be, B:251:0x07c7, B:254:0x07d0, B:258:0x07df, B:263:0x07ec, B:265:0x07f2, B:272:0x0804, B:274:0x080c, B:283:0x0816, B:285:0x081c, B:289:0x0824, B:291:0x082c, B:293:0x0830, B:294:0x083b, B:296:0x0841, B:297:0x0962, B:300:0x096a, B:302:0x096f, B:304:0x0977, B:306:0x0985, B:308:0x0991, B:312:0x0995, B:314:0x099b, B:316:0x09a4, B:318:0x09aa, B:320:0x09b0, B:321:0x09d1, B:323:0x09d7, B:326:0x09e0, B:329:0x09fb, B:334:0x09f4, B:336:0x09f8, B:338:0x09b7, B:341:0x09c5, B:342:0x09cc, B:343:0x09cd, B:344:0x084a, B:346:0x0850, B:348:0x0854, B:351:0x08f0, B:353:0x08fd, B:355:0x090e, B:356:0x0917, B:359:0x0860, B:361:0x0864, B:363:0x0878, B:364:0x0881, B:366:0x088b, B:369:0x0894, B:371:0x089e, B:376:0x08a9, B:379:0x08cf, B:381:0x08be, B:385:0x091b, B:387:0x0921, B:389:0x0925, B:392:0x092e, B:394:0x093e, B:396:0x0946, B:398:0x0952, B:400:0x0957, B:402:0x095a, B:403:0x095f, B:405:0x080f, B:192:0x06cc, B:194:0x06d0, B:196:0x06d8, B:198:0x06dc, B:200:0x06e6, B:203:0x06ec, B:204:0x06ef, B:206:0x06f7, B:208:0x0709, B:210:0x0711, B:212:0x0719, B:215:0x0722, B:217:0x0745, B:218:0x0748, B:219:0x0753, B:221:0x0758, B:223:0x075e, B:225:0x0765, B:231:0x076d, B:412:0x0524, B:414:0x0528, B:416:0x0532, B:419:0x053d, B:421:0x0542, B:424:0x0550, B:429:0x0557, B:433:0x055a, B:435:0x0560, B:437:0x056a, B:439:0x059e, B:441:0x05a8, B:443:0x05b1, B:445:0x05b9, B:447:0x05bc, B:450:0x05bf, B:452:0x05c5, B:454:0x05d4, B:456:0x05d9, B:458:0x05e3, B:460:0x05eb, B:462:0x0600, B:466:0x0606, B:465:0x0610, B:472:0x0613, B:474:0x0619, B:477:0x061e, B:479:0x0623, B:481:0x062b, B:483:0x0631, B:485:0x0637, B:487:0x063a, B:492:0x0513, B:494:0x0a00, B:497:0x0a07, B:499:0x0a0f, B:502:0x0a2f, B:675:0x02bb, B:677:0x02bf, B:678:0x02c2, B:682:0x02c9, B:686:0x02cc), top: B:2:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v160, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v60, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v141, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v167, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v204, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v78, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v72, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        int i8;
        C0860kD k5;
        C0511cD c0511cD;
        long j6;
        Pair M5;
        long longValue;
        long j7;
        long j8;
        C1389wF n2;
        boolean z7;
        boolean z8;
        int i9;
        C1389wF c1389wF;
        long j9;
        long j10;
        long j11;
        boolean z9;
        long j12;
        boolean z10;
        long K5;
        boolean z11;
        C1255tD c1255tD;
        C1389wF c1389wF2;
        AbstractC0519ce abstractC0519ce;
        long j13;
        C1389wF c1389wF3;
        long j14;
        long j15;
        C1255tD c1255tD2;
        int i10;
        C1255tD N5;
        int i11;
        boolean z12;
        long j16;
        int i12;
        boolean z13;
        boolean z14;
        long j17;
        boolean z15;
        boolean z16;
        long max;
        boolean z17;
        int i13;
        boolean z18;
        boolean z19;
        boolean z20;
        int i14;
        C0860kD k6;
        boolean z21;
        C0860kD j18;
        C0860kD c0860kD;
        C0860kD g;
        boolean z22;
        int i15;
        int i16;
        int i17;
        C0904lD l2;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        long j19;
        boolean z29;
        C0555dD c0555dD = this;
        try {
            try {
                try {
                } catch (RuntimeException e) {
                    if ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) {
                        i7 = 1004;
                    } else {
                        i7 = 1000;
                    }
                    PC pc = new PC(2, e, i7);
                    AbstractC0821jb.s("Playback error", pc);
                    c0555dD.u(true, false);
                    c0555dD.f11784F = c0555dD.f11784F.d(pc);
                }
            } catch (PC e4) {
                e = e4;
            }
        } catch (AE e6) {
            c0555dD.c(e6.f7173k, e6);
        } catch (C1059ot e7) {
            c0555dD.c(e7.f13475k, e7);
        } catch (C1303ua e8) {
            if (e8.f14785l == 1) {
                if (true != e8.f14784k) {
                    i6 = 3003;
                } else {
                    i6 = 3001;
                }
            } else {
                i6 = 1000;
            }
            c0555dD.c(i6, e8);
        } catch (IOException e9) {
            c0555dD.c(2000, e9);
        }
        switch (message.what) {
            case 0:
                c0555dD.f11785G.a(1);
                c0555dD.l(false, false, false, true);
                c0555dD.f11811p.g(c0555dD.f11782D);
                if (true != c0555dD.f11784F.f14240a.o()) {
                    i11 = 2;
                } else {
                    i11 = 4;
                }
                c0555dD.s(i11);
                c0555dD.f11780B.e(c0555dD.f11812q);
                c0555dD.f11813r.c(2);
                z5 = true;
                c0555dD.j();
                return z5;
            case 1:
                if (message.arg1 != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c0555dD.r(message.arg2, 1, z12, true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 2:
                long uptimeMillis = SystemClock.uptimeMillis();
                c0555dD.f11813r.f11659a.removeMessages(2);
                if (c0555dD.f11784F.f14240a.o() || !c0555dD.f11780B.g()) {
                    j16 = -9223372036854775807L;
                    i12 = 3;
                } else {
                    C0948mD c0948mD = c0555dD.f11779A;
                    long j20 = c0555dD.f11797S;
                    C0860kD c0860kD2 = c0948mD.f13105j;
                    if (c0860kD2 != null) {
                        if (c0860kD2.f12775l == null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        K.W(z23);
                        if (c0860kD2.f12769d) {
                            c0860kD2.f12766a.b(j20 - c0860kD2.f12778o);
                        }
                    }
                    if (c0555dD.f11779A.s() && (l2 = c0555dD.f11779A.l(c0555dD.f11797S, c0555dD.f11784F)) != null) {
                        C0860kD i18 = c0555dD.f11779A.i(l2);
                        i18.f12766a.m(c0555dD, l2.f12919b);
                        if (c0555dD.f11779A.j() == i18) {
                            c0555dD.n(l2.f12919b);
                        }
                        c0555dD.d(false);
                    }
                    if (c0555dD.f11791M) {
                        c0555dD.f11791M = c0555dD.B();
                        c0555dD.w();
                    } else {
                        c0555dD.h();
                    }
                    C0860kD k7 = c0555dD.f11779A.k();
                    if (k7 != null) {
                        if (k7.f12775l == null || c0555dD.f11788J) {
                            j16 = -9223372036854775807L;
                            i14 = -1;
                            i12 = 3;
                            if (k7.f12770f.f12923h || c0555dD.f11788J) {
                                int i19 = 0;
                                while (true) {
                                    VE[] veArr = c0555dD.f11806k;
                                    int length = veArr.length;
                                    if (i19 < 2) {
                                        VE ve = veArr[i19];
                                        PF pf = k7.f12768c[i19];
                                        if (pf != null && ve.j0() == pf && ve.n()) {
                                            ve.f10605x = true;
                                        }
                                        i19++;
                                    }
                                }
                            }
                            k6 = c0555dD.f11779A.k();
                            if (k6 != null && c0555dD.f11779A.j() != k6 && !k6.g) {
                                C0860kD k8 = c0555dD.f11779A.k();
                                C1039oG d6 = k8.d();
                                boolean z30 = false;
                                i16 = 0;
                                while (true) {
                                    VE[] veArr2 = c0555dD.f11806k;
                                    int length2 = veArr2.length;
                                    if (i16 >= 2) {
                                        VE ve2 = veArr2[i16];
                                        if (C(ve2)) {
                                            PF j02 = ve2.j0();
                                            PF pf2 = k8.f12768c[i16];
                                            if (!d6.d(i16) || j02 != pf2) {
                                                if (!ve2.f10605x) {
                                                    InterfaceC0951mG interfaceC0951mG = ((InterfaceC0951mG[]) d6.f13368m)[i16];
                                                    if (interfaceC0951mG != null) {
                                                        i17 = interfaceC0951mG.f();
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                    A0[] a0Arr = new A0[i17];
                                                    for (int i20 = 0; i20 < i17; i20++) {
                                                        a0Arr[i20] = interfaceC0951mG.c(i20);
                                                    }
                                                    ve2.k(a0Arr, k8.f12768c[i16], k8.c(), k8.f12778o);
                                                } else if (ve2.q()) {
                                                    c0555dD.O(ve2);
                                                } else {
                                                    z30 = true;
                                                }
                                            }
                                        }
                                        i16++;
                                    } else if (!z30) {
                                        c0555dD.a();
                                    }
                                }
                            }
                            z21 = false;
                            while (c0555dD.E() && !c0555dD.f11788J && (j18 = c0555dD.f11779A.j()) != null && (c0860kD = j18.f12775l) != null && c0555dD.f11797S >= c0860kD.c() && c0860kD.g) {
                                if (z21) {
                                    c0555dD.j();
                                }
                                g = c0555dD.f11779A.g();
                                if (g == null) {
                                    if (c0555dD.f11784F.f14241b.f15144a.equals(g.f12770f.f12918a.f15144a)) {
                                        C1389wF c1389wF4 = c0555dD.f11784F.f14241b;
                                        if (c1389wF4.f15145b == i14) {
                                            C1389wF c1389wF5 = g.f12770f.f12918a;
                                            if (c1389wF5.f15145b == i14 && c1389wF4.e != c1389wF5.e) {
                                                z22 = true;
                                                C0904lD c0904lD = g.f12770f;
                                                boolean z31 = z22;
                                                C1389wF c1389wF6 = c0904lD.f12918a;
                                                long j21 = c0904lD.f12919b;
                                                c0555dD.f11784F = c0555dD.N(c1389wF6, j21, c0904lD.f12920c, j21, !z31, 0);
                                                c0555dD.m();
                                                c0555dD.x();
                                                if (c0555dD.f11784F.e == i12) {
                                                    c0555dD.t();
                                                }
                                                C1039oG d7 = c0555dD.f11779A.j().d();
                                                i15 = 0;
                                                while (true) {
                                                    int length3 = c0555dD.f11806k.length;
                                                    if (i15 >= 2) {
                                                        if (d7.d(i15)) {
                                                            c0555dD.f11806k[i15].l0();
                                                        }
                                                        i15++;
                                                    }
                                                }
                                                z21 = true;
                                            }
                                        }
                                    }
                                    z22 = false;
                                    C0904lD c0904lD2 = g.f12770f;
                                    boolean z312 = z22;
                                    C1389wF c1389wF62 = c0904lD2.f12918a;
                                    long j212 = c0904lD2.f12919b;
                                    c0555dD.f11784F = c0555dD.N(c1389wF62, j212, c0904lD2.f12920c, j212, !z312, 0);
                                    c0555dD.m();
                                    c0555dD.x();
                                    if (c0555dD.f11784F.e == i12) {
                                    }
                                    C1039oG d72 = c0555dD.f11779A.j().d();
                                    i15 = 0;
                                    while (true) {
                                        int length32 = c0555dD.f11806k.length;
                                        if (i15 >= 2) {
                                            break;
                                        }
                                        i15++;
                                    }
                                    z21 = true;
                                } else {
                                    throw null;
                                }
                            }
                            c0555dD.f11803Y.getClass();
                        } else {
                            C0860kD k9 = c0555dD.f11779A.k();
                            if (k9.f12769d) {
                                int i21 = 0;
                                while (true) {
                                    VE[] veArr3 = c0555dD.f11806k;
                                    int length4 = veArr3.length;
                                    if (i21 < 2) {
                                        VE ve3 = veArr3[i21];
                                        PF pf3 = k9.f12768c[i21];
                                        if (ve3.j0() == pf3 && (pf3 == null || ve3.n())) {
                                            i21++;
                                        }
                                    } else {
                                        C0860kD c0860kD3 = k7.f12775l;
                                        if (c0860kD3.f12769d || c0555dD.f11797S >= c0860kD3.c()) {
                                            C1039oG d8 = k7.d();
                                            C0860kD h6 = c0555dD.f11779A.h();
                                            C1039oG d9 = h6.d();
                                            AbstractC0519ce abstractC0519ce2 = c0555dD.f11784F.f14240a;
                                            j16 = -9223372036854775807L;
                                            c0555dD.y(abstractC0519ce2, h6.f12770f.f12918a, abstractC0519ce2, k7.f12770f.f12918a, -9223372036854775807L, false);
                                            if (h6.f12769d && h6.f12766a.j() != -9223372036854775807L) {
                                                h6.c();
                                                VE[] veArr4 = c0555dD.f11806k;
                                                int length5 = veArr4.length;
                                                for (int i22 = 0; i22 < 2; i22++) {
                                                    VE ve4 = veArr4[i22];
                                                    if (ve4.j0() != null) {
                                                        ve4.f10605x = true;
                                                    }
                                                }
                                                if (!h6.h()) {
                                                    c0555dD.f11779A.r(h6);
                                                    c0555dD.d(false);
                                                    c0555dD.h();
                                                }
                                            } else {
                                                int i23 = 0;
                                                while (true) {
                                                    int length6 = c0555dD.f11806k.length;
                                                    if (i23 < 2) {
                                                        boolean d10 = d8.d(i23);
                                                        boolean d11 = d9.d(i23);
                                                        if (d10 && !c0555dD.f11806k[i23].f10605x) {
                                                            c0555dD.f11808m[i23].getClass();
                                                            C1519zD c1519zD = ((C1519zD[]) d8.f13367l)[i23];
                                                            C1519zD c1519zD2 = ((C1519zD[]) d9.f13367l)[i23];
                                                            if (!d11 || !c1519zD2.equals(c1519zD)) {
                                                                VE ve5 = c0555dD.f11806k[i23];
                                                                h6.c();
                                                                ve5.f10605x = true;
                                                            }
                                                        }
                                                        i23++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    j16 = -9223372036854775807L;
                    i14 = -1;
                    i12 = 3;
                    k6 = c0555dD.f11779A.k();
                    if (k6 != null) {
                        C0860kD k82 = c0555dD.f11779A.k();
                        C1039oG d62 = k82.d();
                        boolean z302 = false;
                        i16 = 0;
                        while (true) {
                            VE[] veArr22 = c0555dD.f11806k;
                            int length22 = veArr22.length;
                            if (i16 >= 2) {
                            }
                            i16++;
                        }
                    }
                    z21 = false;
                    while (c0555dD.E()) {
                        if (z21) {
                        }
                        g = c0555dD.f11779A.g();
                        if (g == null) {
                        }
                    }
                    c0555dD.f11803Y.getClass();
                }
                int i24 = c0555dD.f11784F.e;
                z5 = true;
                if (i24 != 1) {
                    if (i24 != 4) {
                        C0860kD j22 = c0555dD.f11779A.j();
                        if (j22 == null) {
                            c0555dD.p(uptimeMillis);
                        } else {
                            Trace.beginSection("doSomeWork");
                            c0555dD.x();
                            if (j22.f12769d) {
                                c0555dD.f11798T = AbstractC1230sp.u(SystemClock.elapsedRealtime());
                                j22.f12766a.h(c0555dD.f11784F.f14254q - c0555dD.f11818w);
                                z13 = true;
                                z14 = true;
                                int i25 = 0;
                                while (true) {
                                    VE[] veArr5 = c0555dD.f11806k;
                                    int length7 = veArr5.length;
                                    if (i25 < 2) {
                                        VE ve6 = veArr5[i25];
                                        if (C(ve6)) {
                                            ve6.p(c0555dD.f11797S, c0555dD.f11798T);
                                            if (z13 && ve6.q()) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (j22.f12768c[i25] != ve6.j0()) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            if (!z18 && ve6.n()) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z18 || z19 || ve6.r() || ve6.q()) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            if (z14 && z20) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (!z20) {
                                                PF pf4 = ve6.f10595s;
                                                pf4.getClass();
                                                pf4.j();
                                            }
                                        }
                                        i25++;
                                    }
                                }
                            } else {
                                j22.f12766a.c();
                                z13 = true;
                                z14 = true;
                            }
                            long j23 = j22.f12770f.e;
                            if (z13 && j22.f12769d && (j23 == j16 || j23 <= c0555dD.f11784F.f14254q)) {
                                if (c0555dD.f11788J) {
                                    c0555dD.f11788J = false;
                                    c0555dD.r(c0555dD.f11784F.f14250m, 5, false, false);
                                }
                                if (j22.f12770f.f12923h) {
                                    c0555dD.s(4);
                                    c0555dD.v();
                                    int i26 = 2;
                                    if (c0555dD.f11784F.e == 2) {
                                        int i27 = 0;
                                        while (true) {
                                            VE[] veArr6 = c0555dD.f11806k;
                                            int length8 = veArr6.length;
                                            if (i27 < i26) {
                                                if (C(veArr6[i27]) && c0555dD.f11806k[i27].j0() == j22.f12768c[i27]) {
                                                    PF pf5 = c0555dD.f11806k[i27].f10595s;
                                                    pf5.getClass();
                                                    pf5.j();
                                                }
                                                i27++;
                                                i26 = 2;
                                            } else {
                                                C1255tD c1255tD3 = c0555dD.f11784F;
                                                if (!c1255tD3.g && c1255tD3.f14253p < 500000 && c0555dD.B()) {
                                                    if (c0555dD.f11802X == j16) {
                                                        c0555dD.f11802X = SystemClock.elapsedRealtime();
                                                    } else if (SystemClock.elapsedRealtime() - c0555dD.f11802X >= 4000) {
                                                        throw new IllegalStateException("Playback stuck buffering and not loading");
                                                    }
                                                    if (!c0555dD.E() && c0555dD.f11784F.e == i12) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = false;
                                                    }
                                                    c0555dD.f11784F.getClass();
                                                    i13 = c0555dD.f11784F.e;
                                                    if (i13 != 4 && (z17 || i13 == 2 || (i13 == i12 && c0555dD.f11795Q != 0))) {
                                                        c0555dD.p(uptimeMillis);
                                                    }
                                                    Trace.endSection();
                                                }
                                            }
                                        }
                                    }
                                    c0555dD.f11802X = j16;
                                    if (!c0555dD.E()) {
                                    }
                                    z17 = false;
                                    c0555dD.f11784F.getClass();
                                    i13 = c0555dD.f11784F.e;
                                    if (i13 != 4) {
                                        c0555dD.p(uptimeMillis);
                                    }
                                    Trace.endSection();
                                }
                            }
                            C1255tD c1255tD4 = c0555dD.f11784F;
                            if (c1255tD4.e == 2) {
                                if (c0555dD.f11795Q == 0) {
                                    if (c0555dD.D()) {
                                        c0555dD.s(i12);
                                        c0555dD.f11801W = null;
                                        if (c0555dD.E()) {
                                            c0555dD.z(false, false);
                                            C1538zp c1538zp = c0555dD.f11819x;
                                            c1538zp.f15912l = true;
                                            CD cd = (CD) c1538zp.f15913m;
                                            if (!cd.f7450k) {
                                                cd.f7452m = SystemClock.elapsedRealtime();
                                                cd.f7450k = true;
                                            }
                                            c0555dD.t();
                                        }
                                    }
                                } else if (z14) {
                                    if (c1255tD4.g) {
                                        if (c0555dD.F(c0555dD.f11784F.f14240a, c0555dD.f11779A.j().f12770f.f12918a)) {
                                            j17 = c0555dD.f11805a0.a();
                                        } else {
                                            j17 = j16;
                                        }
                                        C0860kD c0860kD4 = c0555dD.f11779A.f13105j;
                                        if (c0860kD4.h() && c0860kD4.f12770f.f12923h) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        if (c0860kD4.f12770f.f12918a.b() && !c0860kD4.f12769d) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        if (!z15 && !z16) {
                                            InterfaceC0686gD interfaceC0686gD = c0555dD.f11811p;
                                            OD od = c0555dD.f11782D;
                                            C1255tD c1255tD5 = c0555dD.f11784F;
                                            AbstractC0519ce abstractC0519ce3 = c1255tD5.f14240a;
                                            long j24 = c1255tD5.f14252o;
                                            C0860kD c0860kD5 = c0555dD.f11779A.f13105j;
                                            if (c0860kD5 == null) {
                                                max = 0;
                                            } else {
                                                max = Math.max(0L, j24 - (c0555dD.f11797S - c0860kD5.f12778o));
                                            }
                                            float f6 = c0555dD.f11819x.f().f11040a;
                                            boolean z32 = c0555dD.f11784F.f14249l;
                                            break;
                                        }
                                    }
                                    c0555dD.s(i12);
                                    c0555dD.f11801W = null;
                                    if (c0555dD.E()) {
                                    }
                                }
                                int i262 = 2;
                                if (c0555dD.f11784F.e == 2) {
                                }
                                c0555dD.f11802X = j16;
                                if (!c0555dD.E()) {
                                }
                                z17 = false;
                                c0555dD.f11784F.getClass();
                                i13 = c0555dD.f11784F.e;
                                if (i13 != 4) {
                                }
                                Trace.endSection();
                            }
                            if (c0555dD.f11784F.e == i12) {
                                if (c0555dD.f11795Q == 0) {
                                    if (!c0555dD.D()) {
                                        c0555dD.z(c0555dD.E(), false);
                                        c0555dD.s(2);
                                        if (c0555dD.f11789K) {
                                            for (C0860kD j25 = c0555dD.f11779A.j(); j25 != null; j25 = j25.f12775l) {
                                                for (InterfaceC0951mG interfaceC0951mG2 : (InterfaceC0951mG[]) j25.d().f13368m) {
                                                }
                                            }
                                            c0555dD.f11805a0.b();
                                        }
                                        c0555dD.v();
                                    }
                                }
                            }
                            int i2622 = 2;
                            if (c0555dD.f11784F.e == 2) {
                            }
                            c0555dD.f11802X = j16;
                            if (!c0555dD.E()) {
                            }
                            z17 = false;
                            c0555dD.f11784F.getClass();
                            i13 = c0555dD.f11784F.e;
                            if (i13 != 4) {
                            }
                            Trace.endSection();
                        }
                    }
                    z5 = true;
                }
                c0555dD.j();
                return z5;
            case 3:
                try {
                    c0511cD = (C0511cD) message.obj;
                    c0555dD.f11785G.a(1);
                    j6 = -9223372036854775807L;
                    M5 = M(c0555dD.f11784F.f14240a, c0511cD, c0555dD.f11792N, c0555dD.f11793O, c0555dD.f11816u, c0555dD.f11817v);
                    if (M5 == null) {
                        Pair L5 = c0555dD.L(c0555dD.f11784F.f14240a);
                        n2 = (C1389wF) L5.first;
                        longValue = ((Long) L5.second).longValue();
                        z8 = !c0555dD.f11784F.f14240a.o();
                        j7 = 0;
                    } else {
                        Object obj = M5.first;
                        longValue = ((Long) M5.second).longValue();
                        j7 = 0;
                        if (c0511cD.f11615c == -9223372036854775807L) {
                            j8 = -9223372036854775807L;
                        } else {
                            j8 = longValue;
                        }
                        n2 = c0555dD.f11779A.n(c0555dD.f11784F.f14240a, obj);
                        if (n2.b()) {
                            c0555dD.f11784F.f14240a.n(n2.f15144a, c0555dD.f11817v);
                            C0410a a6 = c0555dD.f11817v.f8335f.a(-1);
                            int i28 = 0;
                            while (true) {
                                int[] iArr = a6.f11281d;
                                if (i28 < iArr.length && (i9 = iArr[i28]) != 0 && i9 != 1) {
                                    i28++;
                                }
                            }
                            j6 = j8;
                            longValue = 0;
                            z8 = true;
                        } else {
                            if (c0511cD.f11615c == -9223372036854775807L) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            n2 = n2;
                            j6 = j8;
                            z8 = z7;
                        }
                    }
                    try {
                    } catch (Throwable th) {
                        th = th;
                        c1389wF = n2;
                    }
                } catch (PC e10) {
                    e = e10;
                    if (e.f9696m == 1 && (k5 = c0555dD.f11779A.k()) != null) {
                        e = e.a(k5.f12770f.f12918a);
                    }
                    if (e.f9702s && (c0555dD.f11801W == null || (i8 = e.f9166k) == 5004 || i8 == 5003)) {
                        AbstractC0821jb.A("Recoverable renderer error", e);
                        PC pc2 = c0555dD.f11801W;
                        if (pc2 != null) {
                            pc2.addSuppressed(e);
                            e = c0555dD.f11801W;
                        } else {
                            c0555dD.f11801W = e;
                        }
                        C0530cp c0530cp = c0555dD.f11813r;
                        Ro a7 = c0530cp.a(25, e);
                        Message message2 = a7.f10020a;
                        message2.getClass();
                        c0530cp.f11659a.sendMessageAtFrontOfQueue(message2);
                        a7.f10020a = null;
                        C0530cp.d(a7);
                        z5 = true;
                        c0555dD.j();
                        return z5;
                    }
                    PC pc3 = c0555dD.f11801W;
                    if (pc3 != null) {
                        pc3.addSuppressed(e);
                        e = c0555dD.f11801W;
                    }
                    AbstractC0821jb.s("Playback error", e);
                    z5 = true;
                    if (e.f9696m == 1) {
                        C0948mD c0948mD2 = c0555dD.f11779A;
                        if (c0948mD2.j() != c0948mD2.k()) {
                            while (true) {
                                C0948mD c0948mD3 = c0555dD.f11779A;
                                if (c0948mD3.j() != c0948mD3.k()) {
                                    c0555dD.f11779A.g();
                                } else {
                                    C0860kD j26 = c0555dD.f11779A.j();
                                    j26.getClass();
                                    C0904lD c0904lD3 = j26.f12770f;
                                    C1389wF c1389wF7 = c0904lD3.f12918a;
                                    long j27 = c0904lD3.f12919b;
                                    c0555dD.f11784F = c0555dD.N(c1389wF7, j27, c0904lD3.f12920c, j27, true, 0);
                                }
                            }
                        }
                        z6 = false;
                        z5 = true;
                    } else {
                        z6 = false;
                    }
                    c0555dD.u(z5, z6);
                    c0555dD.f11784F = c0555dD.f11784F.d(e);
                    c0555dD.j();
                    return z5;
                }
                if (c0555dD.f11784F.f14240a.o()) {
                    c0555dD.f11796R = c0511cD;
                } else if (M5 == null) {
                    if (c0555dD.f11784F.e != 1) {
                        c0555dD.s(4);
                    }
                    c0555dD.l(false, true, false, true);
                } else {
                    try {
                        try {
                            try {
                                try {
                                    if (n2.equals(c0555dD.f11784F.f14241b)) {
                                        C0860kD j28 = c0555dD.f11779A.j();
                                        if (j28 != null && j28.f12769d && longValue != j7) {
                                            j11 = j28.f12766a.n(longValue, c0555dD.f11783E);
                                        } else {
                                            j11 = longValue;
                                        }
                                        if (AbstractC1230sp.x(j11) != AbstractC1230sp.x(c0555dD.f11784F.f14254q) || ((i10 = (c1255tD2 = c0555dD.f11784F).e) != 2 && i10 != 3)) {
                                            c1389wF = n2;
                                        }
                                        long j29 = c1255tD2.f14254q;
                                        N5 = c0555dD.N(n2, j29, j6, j29, z8, 2);
                                        c0555dD.f11784F = N5;
                                        z5 = true;
                                        c0555dD.j();
                                        return z5;
                                    }
                                    c1389wF = n2;
                                    j11 = longValue;
                                    c0555dD.y(abstractC0519ce, c1389wF2, abstractC0519ce, c1255tD.f14241b, j13, true);
                                    c1389wF3 = c1389wF2;
                                    j14 = j13;
                                    j15 = K5;
                                    c0555dD = this;
                                    N5 = c0555dD.N(c1389wF3, j15, j14, j15, z8, 2);
                                    c0555dD.f11784F = N5;
                                    z5 = true;
                                    c0555dD.j();
                                    return z5;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c1389wF = c1389wF2;
                                    j9 = j13;
                                    j10 = K5;
                                    c0555dD.f11784F = c0555dD.N(c1389wF, j10, j9, j10, z8, 2);
                                    throw th;
                                }
                                abstractC0519ce = c1255tD.f14240a;
                                j13 = j6;
                            } catch (Throwable th3) {
                                th = th3;
                                c1389wF = c1389wF2;
                                j9 = j6;
                                j10 = K5;
                                c0555dD.f11784F = c0555dD.N(c1389wF, j10, j9, j10, z8, 2);
                                throw th;
                            }
                            c1255tD = c0555dD.f11784F;
                            c1389wF2 = c1389wF;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (c0555dD.f11784F.e == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        C0948mD c0948mD4 = c0555dD.f11779A;
                        if (c0948mD4.f13103h != c0948mD4.f13104i) {
                            j12 = j11;
                            z10 = true;
                        } else {
                            j12 = j11;
                            z10 = false;
                        }
                        K5 = c0555dD.K(c1389wF, j12, z10, z9);
                        if (longValue != K5) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z8 |= z11;
                    } catch (Throwable th5) {
                        th = th5;
                        j9 = j6;
                        j10 = longValue;
                        c0555dD.f11784F = c0555dD.N(c1389wF, j10, j9, j10, z8, 2);
                        throw th;
                    }
                }
                c1389wF3 = n2;
                j15 = longValue;
                j14 = j6;
                c0555dD = this;
                N5 = c0555dD.N(c1389wF3, j15, j14, j15, z8, 2);
                c0555dD.f11784F = N5;
                z5 = true;
                c0555dD.j();
                return z5;
            case 4:
                C0398Ya c0398Ya = (C0398Ya) message.obj;
                c0555dD.f11813r.f11659a.removeMessages(16);
                c0555dD.f11819x.c(c0398Ya);
                C0398Ya f7 = c0555dD.f11819x.f();
                c0555dD.f(f7, f7.f11040a, true, true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 5:
                c0555dD.f11783E = (AD) message.obj;
                z5 = true;
                c0555dD.j();
                return z5;
            case 6:
                c0555dD.u(false, true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 7:
                try {
                    c0555dD.l(true, false, true, false);
                    int i29 = 0;
                    while (true) {
                        int length9 = c0555dD.f11806k.length;
                        if (i29 < 2) {
                            c0555dD.f11808m[i29].k0();
                            c0555dD.f11806k[i29].j();
                            i29++;
                        } else {
                            c0555dD.f11811p.f(c0555dD.f11782D);
                            c0555dD.s(1);
                            HandlerThread handlerThread = c0555dD.f11814s;
                            if (handlerThread != null) {
                                handlerThread.quit();
                            }
                            synchronized (this) {
                                c0555dD.f11786H = true;
                                c0555dD.notifyAll();
                            }
                            return true;
                        }
                    }
                } catch (Throwable th6) {
                    HandlerThread handlerThread2 = c0555dD.f11814s;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                    }
                    synchronized (this) {
                        c0555dD.f11786H = true;
                        c0555dD.notifyAll();
                        throw th6;
                    }
                }
            case 8:
                InterfaceC1345vF interfaceC1345vF = (InterfaceC1345vF) message.obj;
                C0860kD c0860kD6 = c0555dD.f11779A.f13105j;
                if (c0860kD6 != null && c0860kD6.f12766a == interfaceC1345vF) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (z24) {
                    float f8 = c0555dD.f11819x.f().f11040a;
                    c0860kD6.f(c0555dD.f11784F.f14240a);
                    C1039oG d12 = c0860kD6.d();
                    AbstractC0519ce abstractC0519ce4 = c0555dD.f11784F.f14240a;
                    c0555dD.f11811p.b(c0555dD.f11782D, c0555dD.f11806k, (InterfaceC0951mG[]) d12.f13368m);
                    if (c0860kD6 == c0555dD.f11779A.j()) {
                        c0555dD.n(c0860kD6.f12770f.f12919b);
                        c0555dD.a();
                        C1255tD c1255tD6 = c0555dD.f11784F;
                        C1389wF c1389wF8 = c1255tD6.f14241b;
                        long j30 = c0860kD6.f12770f.f12919b;
                        c0555dD.f11784F = c0555dD.N(c1389wF8, j30, c1255tD6.f14242c, j30, false, 5);
                    }
                    c0555dD.h();
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 9:
                InterfaceC1345vF interfaceC1345vF2 = (InterfaceC1345vF) message.obj;
                C0860kD c0860kD7 = c0555dD.f11779A.f13105j;
                if (c0860kD7 != null && c0860kD7.f12766a == interfaceC1345vF2) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                if (z25) {
                    long j31 = c0555dD.f11797S;
                    if (c0860kD7 != null) {
                        if (c0860kD7.f12775l == null) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        K.W(z26);
                        if (c0860kD7.f12769d) {
                            c0860kD7.f12766a.b(j31 - c0860kD7.f12778o);
                        }
                    }
                    c0555dD.h();
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 10:
                c0555dD.k();
                z5 = true;
                c0555dD.j();
                return z5;
            case 11:
                int i30 = message.arg1;
                c0555dD.f11792N = i30;
                if (!c0555dD.f11779A.u(c0555dD.f11784F.f14240a, i30)) {
                    c0555dD.q(true);
                }
                c0555dD.d(false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 12:
                if (message.arg1 != 0) {
                    z27 = true;
                } else {
                    z27 = false;
                }
                c0555dD.f11793O = z27;
                if (!c0555dD.f11779A.v(c0555dD.f11784F.f14240a, z27)) {
                    c0555dD.q(true);
                }
                c0555dD.d(false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 13:
                if (message.arg1 != 0) {
                    z28 = true;
                } else {
                    z28 = false;
                }
                AtomicBoolean atomicBoolean = (AtomicBoolean) message.obj;
                if (c0555dD.f11794P != z28) {
                    c0555dD.f11794P = z28;
                    if (!z28) {
                        VE[] veArr7 = c0555dD.f11806k;
                        int length10 = veArr7.length;
                        for (int i31 = 0; i31 < 2; i31++) {
                            VE ve7 = veArr7[i31];
                            if (!C(ve7) && c0555dD.f11807l.remove(ve7)) {
                                ve7.l();
                            }
                        }
                    }
                }
                if (atomicBoolean != null) {
                    synchronized (this) {
                        atomicBoolean.set(true);
                        c0555dD.notifyAll();
                    }
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 14:
                C1387wD c1387wD = (C1387wD) message.obj;
                if (c1387wD.e == c0555dD.f11815t) {
                    G(c1387wD);
                    int i32 = c0555dD.f11784F.e;
                    if (i32 == 3 || i32 == 2) {
                        c0555dD.f11813r.c(2);
                    }
                } else {
                    c0555dD.f11813r.a(15, c1387wD).a();
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 15:
                C1387wD c1387wD2 = (C1387wD) message.obj;
                Looper looper = c1387wD2.e;
                if (!looper.getThread().isAlive()) {
                    AbstractC0821jb.x("Trying to send message on a dead thread.");
                    c1387wD2.b(false);
                } else {
                    c0555dD.f11821z.a(looper, null).b(new RunnableC0746hm(17, c1387wD2));
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 16:
                C0398Ya c0398Ya2 = (C0398Ya) message.obj;
                c0555dD.f(c0398Ya2, c0398Ya2.f11040a, true, false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 17:
                C0468bD c0468bD = (C0468bD) message.obj;
                c0555dD.f11785G.a(1);
                if (c0468bD.f11461b != -1) {
                    C1475yD c1475yD = new C1475yD(c0468bD.f11460a, c0468bD.f11463d);
                    int i33 = c0468bD.f11461b;
                    j19 = c0468bD.f11462c;
                    c0555dD.f11796R = new C0511cD(c1475yD, i33, j19);
                }
                c0555dD.e(c0555dD.f11780B.j(c0468bD.f11460a, c0468bD.f11463d), false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 18:
                C0468bD c0468bD2 = (C0468bD) message.obj;
                int i34 = message.arg1;
                c0555dD.f11785G.a(1);
                P2.m mVar = c0555dD.f11780B;
                if (i34 == -1) {
                    i34 = ((ArrayList) mVar.f2467c).size();
                }
                c0555dD.e(mVar.h(i34, c0468bD2.f11460a, c0468bD2.f11463d), false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 19:
                AbstractC1854a.s(message.obj);
                c0555dD.f11785G.a(1);
                throw null;
            case 20:
                int i35 = message.arg1;
                int i36 = message.arg2;
                RF rf = (RF) message.obj;
                c0555dD.f11785G.a(1);
                c0555dD.e(c0555dD.f11780B.i(i35, i36, rf), false);
                z5 = true;
                c0555dD.j();
                return z5;
            case C0898l7.zzm /* 21 */:
                RF rf2 = (RF) message.obj;
                c0555dD.f11785G.a(1);
                c0555dD.e(c0555dD.f11780B.k(rf2), false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 22:
                c0555dD.e(c0555dD.f11780B.c(), true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 23:
                if (message.arg1 != 0) {
                    z29 = true;
                } else {
                    z29 = false;
                }
                c0555dD.f11787I = z29;
                c0555dD.m();
                if (c0555dD.f11788J && c0555dD.f11779A.k() != c0555dD.f11779A.j()) {
                    c0555dD.q(true);
                    c0555dD.d(false);
                }
                z5 = true;
                c0555dD.j();
                return z5;
            case 24:
            default:
                return false;
            case 25:
                c0555dD.k();
                c0555dD.q(true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 26:
                c0555dD.k();
                c0555dD.q(true);
                z5 = true;
                c0555dD.j();
                return z5;
            case 27:
                int i37 = message.arg1;
                int i38 = message.arg2;
                List list = (List) message.obj;
                c0555dD.f11785G.a(1);
                c0555dD.e(c0555dD.f11780B.d(i37, i38, list), false);
                z5 = true;
                c0555dD.j();
                return z5;
            case 28:
                SC sc = (SC) message.obj;
                c0555dD.f11803Y = sc;
                C0948mD c0948mD5 = c0555dD.f11779A;
                AbstractC0519ce abstractC0519ce5 = c0555dD.f11784F.f14240a;
                c0948mD5.q(sc);
                z5 = true;
                c0555dD.j();
                return z5;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final void i(InterfaceC1345vF interfaceC1345vF) {
        this.f11813r.a(8, interfaceC1345vF).a();
    }

    public final void j() {
        boolean z5;
        x1.c cVar = this.f11785G;
        C1255tD c1255tD = this.f11784F;
        boolean z6 = cVar.f25020a;
        if (((C1255tD) cVar.f25024f) != c1255tD) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z7 = z6 | z5;
        cVar.f25020a = z7;
        cVar.f25024f = c1255tD;
        if (z7) {
            ZC zc = (ZC) this.f11804Z.f7545l;
            zc.getClass();
            zc.f11179t.b(new Ym(14, zc, cVar));
            this.f11785G = new x1.c(this.f11784F);
        }
    }

    public final void k() {
        C1039oG c1039oG;
        int i6;
        int i7;
        boolean z5;
        float f6 = this.f11819x.f().f11040a;
        C0948mD c0948mD = this.f11779A;
        C0860kD c0860kD = c0948mD.f13103h;
        C0860kD c0860kD2 = c0948mD.f13104i;
        C1039oG c1039oG2 = null;
        C0860kD c0860kD3 = c0860kD;
        boolean z6 = true;
        while (c0860kD3 != null && c0860kD3.f12769d) {
            C1039oG e = c0860kD3.e(this.f11784F.f14240a);
            if (c0860kD3 == this.f11779A.f13103h) {
                c1039oG = e;
            } else {
                c1039oG = c1039oG2;
            }
            C1039oG c1039oG3 = c0860kD3.f12777n;
            boolean z7 = false;
            if (c1039oG3 != null) {
                if (((InterfaceC0951mG[]) c1039oG3.f13368m).length == ((InterfaceC0951mG[]) e.f13368m).length) {
                    for (int i8 = 0; i8 < ((InterfaceC0951mG[]) e.f13368m).length; i8++) {
                        if (e.b(c1039oG3, i8)) {
                        }
                    }
                    if (c0860kD3 != c0860kD2) {
                        z7 = true;
                    }
                    z6 &= z7;
                    c0860kD3 = c0860kD3.f12775l;
                    c1039oG2 = c1039oG;
                }
            }
            if (z6) {
                C0948mD c0948mD2 = this.f11779A;
                C0860kD c0860kD4 = c0948mD2.f13103h;
                boolean r5 = c0948mD2.r(c0860kD4);
                int length = this.f11806k.length;
                boolean[] zArr = new boolean[2];
                c1039oG.getClass();
                long a6 = c0860kD4.a(c1039oG, this.f11784F.f14254q, r5, zArr);
                C1255tD c1255tD = this.f11784F;
                if (c1255tD.e != 4 && a6 != c1255tD.f14254q) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                C1255tD c1255tD2 = this.f11784F;
                i6 = 4;
                i7 = 2;
                this.f11784F = N(c1255tD2.f14241b, a6, c1255tD2.f14242c, c1255tD2.f14243d, z5, 5);
                if (z5) {
                    n(a6);
                }
                int length2 = this.f11806k.length;
                boolean[] zArr2 = new boolean[2];
                int i9 = 0;
                while (true) {
                    VE[] veArr = this.f11806k;
                    int length3 = veArr.length;
                    if (i9 >= 2) {
                        break;
                    }
                    VE ve = veArr[i9];
                    boolean C2 = C(ve);
                    zArr2[i9] = C2;
                    PF pf = c0860kD4.f12768c[i9];
                    if (C2) {
                        if (pf != ve.f10595s) {
                            O(ve);
                        } else if (zArr[i9]) {
                            long j6 = this.f11797S;
                            ve.f10605x = false;
                            ve.f10601v = j6;
                            ve.f10603w = j6;
                            ve.p0(j6, false);
                        }
                    }
                    i9++;
                }
                b(zArr2, this.f11797S);
            } else {
                i6 = 4;
                i7 = 2;
                this.f11779A.r(c0860kD3);
                if (c0860kD3.f12769d) {
                    c0860kD3.a(e, Math.max(c0860kD3.f12770f.f12919b, this.f11797S - c0860kD3.f12778o), false, new boolean[2]);
                }
            }
            d(true);
            if (this.f11784F.e != i6) {
                h();
                x();
                this.f11813r.c(i7);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z5, boolean z6, boolean z7, boolean z8) {
        long j6;
        long j7;
        long j8;
        boolean z9;
        AbstractC0519ce abstractC0519ce;
        C1389wF c1389wF;
        AbstractC0519ce abstractC0519ce2;
        VF vf;
        C1039oG c1039oG;
        List list;
        this.f11813r.f11659a.removeMessages(2);
        PC pc = null;
        this.f11801W = null;
        z(false, true);
        C1538zp c1538zp = this.f11819x;
        c1538zp.f15912l = false;
        CD cd = (CD) c1538zp.f15913m;
        if (cd.f7450k) {
            cd.a(cd.b());
            cd.f7450k = false;
        }
        this.f11797S = 1000000000000L;
        VE[] veArr = this.f11806k;
        int length = veArr.length;
        for (int i6 = 0; i6 < 2; i6++) {
            try {
                O(veArr[i6]);
            } catch (PC | RuntimeException e) {
                AbstractC0821jb.s("Disable failed.", e);
            }
        }
        if (z5) {
            VE[] veArr2 = this.f11806k;
            int length2 = veArr2.length;
            for (int i7 = 0; i7 < 2; i7++) {
                VE ve = veArr2[i7];
                if (this.f11807l.remove(ve)) {
                    try {
                        ve.l();
                    } catch (RuntimeException e4) {
                        AbstractC0821jb.s("Reset failed.", e4);
                    }
                }
            }
        }
        this.f11795Q = 0;
        C1255tD c1255tD = this.f11784F;
        C1389wF c1389wF2 = c1255tD.f14241b;
        long j9 = c1255tD.f14254q;
        if (!this.f11784F.f14241b.b()) {
            C1255tD c1255tD2 = this.f11784F;
            C0292Gd c0292Gd = this.f11817v;
            C1389wF c1389wF3 = c1255tD2.f14241b;
            AbstractC0519ce abstractC0519ce3 = c1255tD2.f14240a;
            if (!abstractC0519ce3.o() && !abstractC0519ce3.n(c1389wF3.f15144a, c0292Gd).e) {
                j6 = this.f11784F.f14254q;
                if (z6) {
                    this.f11796R = null;
                    Pair L5 = L(this.f11784F.f14240a);
                    c1389wF2 = (C1389wF) L5.first;
                    j9 = ((Long) L5.second).longValue();
                    j6 = -9223372036854775807L;
                    if (!c1389wF2.equals(this.f11784F.f14241b)) {
                        j7 = j9;
                        j8 = -9223372036854775807L;
                        z9 = true;
                        this.f11779A.o();
                        this.f11791M = false;
                        abstractC0519ce = this.f11784F.f14240a;
                        if (!z7 && (abstractC0519ce instanceof C1475yD)) {
                            C1475yD c1475yD = (C1475yD) abstractC0519ce;
                            RF rf = (RF) this.f11780B.f2474l;
                            AbstractC0519ce[] abstractC0519ceArr = c1475yD.f15528h;
                            AbstractC0519ce[] abstractC0519ceArr2 = new AbstractC0519ce[abstractC0519ceArr.length];
                            for (int i8 = 0; i8 < abstractC0519ceArr.length; i8++) {
                                abstractC0519ceArr2[i8] = new C1431xD(abstractC0519ceArr[i8]);
                            }
                            C1475yD c1475yD2 = new C1475yD(abstractC0519ceArr2, c1475yD.f15529i, rf);
                            if (c1389wF2.f15145b != -1) {
                                c1475yD2.n(c1389wF2.f15144a, this.f11817v);
                                C0292Gd c0292Gd2 = this.f11817v;
                                C0353Qd c0353Qd = this.f11816u;
                                c1475yD2.e(c0292Gd2.f8333c, c0353Qd, 0L);
                                if (c0353Qd.b()) {
                                    abstractC0519ce2 = c1475yD2;
                                    c1389wF = new C1389wF(c1389wF2.f15147d, c1389wF2.f15144a);
                                }
                            }
                            abstractC0519ce2 = c1475yD2;
                            c1389wF = c1389wF2;
                        } else {
                            c1389wF = c1389wF2;
                            abstractC0519ce2 = abstractC0519ce;
                        }
                        C1255tD c1255tD3 = this.f11784F;
                        int i9 = c1255tD3.e;
                        if (!z8) {
                            pc = c1255tD3.f14244f;
                        }
                        PC pc2 = pc;
                        if (z9) {
                            vf = VF.f10611d;
                        } else {
                            vf = c1255tD3.f14245h;
                        }
                        VF vf2 = vf;
                        if (z9) {
                            c1039oG = this.f11810o;
                        } else {
                            c1039oG = c1255tD3.f14246i;
                        }
                        C1039oG c1039oG2 = c1039oG;
                        if (z9) {
                            C1104pu c1104pu = AbstractC1191ru.f14031l;
                            list = Iu.f8795o;
                        } else {
                            list = c1255tD3.f14247j;
                        }
                        this.f11784F = new C1255tD(abstractC0519ce2, c1389wF, j8, j7, i9, pc2, false, vf2, c1039oG2, list, c1389wF, c1255tD3.f14249l, c1255tD3.f14250m, c1255tD3.f14251n, j7, 0L, j7, 0L);
                        if (z7) {
                            this.f11779A.p();
                            P2.m mVar = this.f11780B;
                            HashMap hashMap = (HashMap) mVar.g;
                            for (C1167rD c1167rD : hashMap.values()) {
                                try {
                                    c1167rD.f13945a.l(c1167rD.f13946b);
                                } catch (RuntimeException e6) {
                                    AbstractC0821jb.s("Failed to release child source.", e6);
                                }
                                AbstractC0557dF abstractC0557dF = c1167rD.f13945a;
                                C1064oy c1064oy = c1167rD.f13947c;
                                abstractC0557dF.o(c1064oy);
                                c1167rD.f13945a.n(c1064oy);
                            }
                            hashMap.clear();
                            ((HashSet) mVar.f2470h).clear();
                            mVar.f2465a = false;
                            return;
                        }
                        return;
                    }
                }
                j7 = j9;
                j8 = j6;
                z9 = false;
                this.f11779A.o();
                this.f11791M = false;
                abstractC0519ce = this.f11784F.f14240a;
                if (!z7) {
                }
                c1389wF = c1389wF2;
                abstractC0519ce2 = abstractC0519ce;
                C1255tD c1255tD32 = this.f11784F;
                int i92 = c1255tD32.e;
                if (!z8) {
                }
                PC pc22 = pc;
                if (z9) {
                }
                VF vf22 = vf;
                if (z9) {
                }
                C1039oG c1039oG22 = c1039oG;
                if (z9) {
                }
                this.f11784F = new C1255tD(abstractC0519ce2, c1389wF, j8, j7, i92, pc22, false, vf22, c1039oG22, list, c1389wF, c1255tD32.f14249l, c1255tD32.f14250m, c1255tD32.f14251n, j7, 0L, j7, 0L);
                if (z7) {
                }
            }
        }
        j6 = this.f11784F.f14242c;
        if (z6) {
        }
        j7 = j9;
        j8 = j6;
        z9 = false;
        this.f11779A.o();
        this.f11791M = false;
        abstractC0519ce = this.f11784F.f14240a;
        if (!z7) {
        }
        c1389wF = c1389wF2;
        abstractC0519ce2 = abstractC0519ce;
        C1255tD c1255tD322 = this.f11784F;
        int i922 = c1255tD322.e;
        if (!z8) {
        }
        PC pc222 = pc;
        if (z9) {
        }
        VF vf222 = vf;
        if (z9) {
        }
        C1039oG c1039oG222 = c1039oG;
        if (z9) {
        }
        this.f11784F = new C1255tD(abstractC0519ce2, c1389wF, j8, j7, i922, pc222, false, vf222, c1039oG222, list, c1389wF, c1255tD322.f14249l, c1255tD322.f14250m, c1255tD322.f14251n, j7, 0L, j7, 0L);
        if (z7) {
        }
    }

    public final void m() {
        C0860kD c0860kD = this.f11779A.f13103h;
        boolean z5 = false;
        if (c0860kD != null && c0860kD.f12770f.g && this.f11787I) {
            z5 = true;
        }
        this.f11788J = z5;
    }

    public final void n(long j6) {
        long j7;
        C0860kD c0860kD = this.f11779A.f13103h;
        if (c0860kD == null) {
            j7 = 1000000000000L;
        } else {
            j7 = c0860kD.f12778o;
        }
        long j8 = j6 + j7;
        this.f11797S = j8;
        ((CD) this.f11819x.f15913m).a(j8);
        VE[] veArr = this.f11806k;
        int length = veArr.length;
        for (int i6 = 0; i6 < 2; i6++) {
            VE ve = veArr[i6];
            if (C(ve)) {
                long j9 = this.f11797S;
                ve.f10605x = false;
                ve.f10601v = j9;
                ve.f10603w = j9;
                ve.p0(j9, false);
            }
        }
        for (C0860kD c0860kD2 = r0.f13103h; c0860kD2 != null; c0860kD2 = c0860kD2.f12775l) {
            for (InterfaceC0951mG interfaceC0951mG : (InterfaceC0951mG[]) c0860kD2.f12777n.f13368m) {
            }
        }
    }

    public final void o(AbstractC0519ce abstractC0519ce, AbstractC0519ce abstractC0519ce2) {
        if (abstractC0519ce.o() && abstractC0519ce2.o()) {
            return;
        }
        ArrayList arrayList = this.f11820y;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
            return;
        }
        throw AbstractC1854a.l(size, arrayList);
    }

    public final void p(long j6) {
        long j7;
        if (this.f11784F.e == 3 && !E()) {
            j7 = 1000;
        } else {
            j7 = f11778b0;
        }
        this.f11813r.f11659a.sendEmptyMessageAtTime(2, j6 + j7);
    }

    public final void q(boolean z5) {
        C1389wF c1389wF = this.f11779A.f13103h.f12770f.f12918a;
        long K5 = K(c1389wF, this.f11784F.f14254q, true, false);
        if (K5 != this.f11784F.f14254q) {
            C1255tD c1255tD = this.f11784F;
            this.f11784F = N(c1389wF, K5, c1255tD.f14242c, c1255tD.f14243d, z5, 5);
        }
    }

    public final void r(int i6, int i7, boolean z5, boolean z6) {
        this.f11785G.a(z6 ? 1 : 0);
        x1.c cVar = this.f11785G;
        cVar.f25020a = true;
        cVar.g = true;
        cVar.e = i7;
        this.f11784F = this.f11784F.c(i6, z5);
        z(false, false);
        for (C0860kD c0860kD = this.f11779A.f13103h; c0860kD != null; c0860kD = c0860kD.f12775l) {
            for (InterfaceC0951mG interfaceC0951mG : (InterfaceC0951mG[]) c0860kD.f12777n.f13368m) {
            }
        }
        if (!E()) {
            v();
            x();
            return;
        }
        int i8 = this.f11784F.e;
        C0530cp c0530cp = this.f11813r;
        if (i8 == 3) {
            C1538zp c1538zp = this.f11819x;
            c1538zp.f15912l = true;
            CD cd = (CD) c1538zp.f15913m;
            if (!cd.f7450k) {
                cd.f7452m = SystemClock.elapsedRealtime();
                cd.f7450k = true;
            }
            t();
            c0530cp.c(2);
            return;
        }
        if (i8 == 2) {
            c0530cp.c(2);
        }
    }

    public final void s(int i6) {
        C1255tD c1255tD = this.f11784F;
        if (c1255tD.e != i6) {
            if (i6 != 2) {
                this.f11802X = -9223372036854775807L;
            }
            this.f11784F = c1255tD.e(i6);
        }
    }

    public final void t() {
        C0860kD c0860kD = this.f11779A.f13103h;
        if (c0860kD != null) {
            C1039oG c1039oG = c0860kD.f12777n;
            int i6 = 0;
            while (true) {
                VE[] veArr = this.f11806k;
                int length = veArr.length;
                if (i6 < 2) {
                    if (c1039oG.d(i6)) {
                        VE ve = veArr[i6];
                        int i7 = ve.f10593r;
                        boolean z5 = true;
                        if (i7 == 1) {
                            if (i7 != 1) {
                                z5 = false;
                            }
                            K.W(z5);
                            ve.f10593r = 2;
                            ve.g();
                        }
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u(boolean z5, boolean z6) {
        boolean z7;
        if (z5 || !this.f11794P) {
            z7 = true;
        } else {
            z7 = false;
        }
        l(z7, false, true, false);
        this.f11785G.a(z6 ? 1 : 0);
        this.f11811p.c(this.f11782D);
        s(1);
    }

    public final void v() {
        int i6;
        boolean z5;
        C1538zp c1538zp = this.f11819x;
        c1538zp.f15912l = false;
        CD cd = (CD) c1538zp.f15913m;
        if (cd.f7450k) {
            cd.a(cd.b());
            cd.f7450k = false;
        }
        VE[] veArr = this.f11806k;
        int length = veArr.length;
        for (int i7 = 0; i7 < 2; i7++) {
            VE ve = veArr[i7];
            if (C(ve) && (i6 = ve.f10593r) == 2) {
                if (i6 == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                ve.f10593r = 1;
                ve.h();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    public final void w() {
        boolean z5;
        C0860kD c0860kD = this.f11779A.f13105j;
        if (this.f11791M || (c0860kD != null && c0860kD.f12766a.p())) {
            z5 = true;
        } else {
            z5 = false;
        }
        C1255tD c1255tD = this.f11784F;
        if (z5 != c1255tD.g) {
            this.f11784F = new C1255tD(c1255tD.f14240a, c1255tD.f14241b, c1255tD.f14242c, c1255tD.f14243d, c1255tD.e, c1255tD.f14244f, z5, c1255tD.f14245h, c1255tD.f14246i, c1255tD.f14247j, c1255tD.f14248k, c1255tD.f14249l, c1255tD.f14250m, c1255tD.f14251n, c1255tD.f14252o, c1255tD.f14253p, c1255tD.f14254q, c1255tD.f14255r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    public final void x() {
        long j6;
        long j7;
        boolean z5;
        long b2;
        ?? r15;
        long max;
        char c6;
        long max2;
        float f6;
        long j8;
        long max3;
        C0860kD c0860kD = this.f11779A.f13103h;
        if (c0860kD != null) {
            if (c0860kD.f12769d) {
                j6 = c0860kD.f12766a.j();
            } else {
                j6 = -9223372036854775807L;
            }
            if (j6 != -9223372036854775807L) {
                if (!c0860kD.h()) {
                    this.f11779A.r(c0860kD);
                    d(false);
                    h();
                }
                n(j6);
                if (j6 != this.f11784F.f14254q) {
                    C1255tD c1255tD = this.f11784F;
                    j7 = -9223372036854775807L;
                    this.f11784F = N(c1255tD.f14241b, j6, c1255tD.f14242c, j6, true, 5);
                } else {
                    j7 = -9223372036854775807L;
                }
            } else {
                j7 = -9223372036854775807L;
                C1538zp c1538zp = this.f11819x;
                if (c0860kD != this.f11779A.f13104i) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                VE ve = (VE) c1538zp.f15915o;
                CD cd = (CD) c1538zp.f15913m;
                if (ve != null && !ve.q() && ((!z5 || ((VE) c1538zp.f15915o).f10593r == 2) && (((VE) c1538zp.f15915o).r() || (!z5 && !((VE) c1538zp.f15915o).n())))) {
                    InterfaceC0816jD interfaceC0816jD = (InterfaceC0816jD) c1538zp.f15916p;
                    interfaceC0816jD.getClass();
                    long b6 = interfaceC0816jD.b();
                    if (c1538zp.f15911k) {
                        if (b6 < cd.b()) {
                            if (cd.f7450k) {
                                cd.a(cd.b());
                                cd.f7450k = false;
                            }
                        } else {
                            c1538zp.f15911k = false;
                            if (c1538zp.f15912l && !cd.f7450k) {
                                cd.f7452m = SystemClock.elapsedRealtime();
                                cd.f7450k = true;
                            }
                        }
                    }
                    cd.a(b6);
                    C0398Ya f7 = interfaceC0816jD.f();
                    if (!f7.equals(cd.f7453n)) {
                        cd.c(f7);
                        ((C0555dD) c1538zp.f15914n).f11813r.a(16, f7).a();
                    }
                } else {
                    c1538zp.f15911k = true;
                    if (c1538zp.f15912l && !cd.f7450k) {
                        cd.f7452m = SystemClock.elapsedRealtime();
                        cd.f7450k = true;
                    }
                }
                if (c1538zp.f15911k) {
                    b2 = cd.b();
                } else {
                    InterfaceC0816jD interfaceC0816jD2 = (InterfaceC0816jD) c1538zp.f15916p;
                    interfaceC0816jD2.getClass();
                    b2 = interfaceC0816jD2.b();
                }
                this.f11797S = b2;
                long j9 = b2 - c0860kD.f12778o;
                long j10 = this.f11784F.f14254q;
                if (!this.f11820y.isEmpty() && !this.f11784F.f14241b.b()) {
                    if (this.f11800V) {
                        this.f11800V = false;
                    }
                    C1255tD c1255tD2 = this.f11784F;
                    c1255tD2.f14240a.a(c1255tD2.f14241b.f15144a);
                    int min = Math.min(this.f11799U, this.f11820y.size());
                    if (min > 0 && this.f11820y.get(min - 1) != null) {
                        throw new ClassCastException();
                    }
                    if (min < this.f11820y.size() && this.f11820y.get(min) != null) {
                        throw new ClassCastException();
                    }
                    this.f11799U = min;
                }
                if (this.f11819x.i()) {
                    boolean z6 = !this.f11785G.f25023d;
                    C1255tD c1255tD3 = this.f11784F;
                    this.f11784F = N(c1255tD3.f14241b, j9, c1255tD3.f14242c, j9, z6, 6);
                } else {
                    C1255tD c1255tD4 = this.f11784F;
                    c1255tD4.f14254q = j9;
                    c1255tD4.f14255r = SystemClock.elapsedRealtime();
                }
            }
            this.f11784F.f14252o = this.f11779A.f13105j.b();
            C1255tD c1255tD5 = this.f11784F;
            long j11 = c1255tD5.f14252o;
            C0860kD c0860kD2 = this.f11779A.f13105j;
            if (c0860kD2 == null) {
                max = 0;
                r15 = 0;
            } else {
                r15 = 0;
                max = Math.max(0L, j11 - (this.f11797S - c0860kD2.f12778o));
            }
            c1255tD5.f14253p = max;
            C1255tD c1255tD6 = this.f11784F;
            if (c1255tD6.f14249l && c1255tD6.e == 3 && F(c1255tD6.f14240a, c1255tD6.f14241b)) {
                C1255tD c1255tD7 = this.f11784F;
                if (c1255tD7.f14251n.f11040a == 1.0f) {
                    MC mc = this.f11805a0;
                    long J2 = J(c1255tD7.f14240a, c1255tD7.f14241b.f15144a, c1255tD7.f14254q);
                    long j12 = this.f11784F.f14252o;
                    C0860kD c0860kD3 = this.f11779A.f13105j;
                    if (c0860kD3 == null) {
                        max2 = 0;
                        c6 = 1;
                    } else {
                        c6 = 1;
                        max2 = Math.max(0L, j12 - (this.f11797S - c0860kD3.f12778o));
                    }
                    if (mc.f9292c != j7) {
                        long j13 = J2 - max2;
                        if (mc.f9298k == j7) {
                            mc.f9298k = j13;
                            mc.f9299l = 0L;
                        } else {
                            mc.f9298k = Math.max(j13, (((float) j13) * 9.999871E-4f) + (((float) r11) * 0.999f));
                            mc.f9299l = (((float) Math.abs(j13 - r12)) * 9.999871E-4f) + (((float) mc.f9299l) * 0.999f);
                        }
                        if (mc.f9297j != j7 && SystemClock.elapsedRealtime() - mc.f9297j < 1000) {
                            f6 = mc.f9296i;
                        } else {
                            mc.f9297j = SystemClock.elapsedRealtime();
                            long j14 = (mc.f9299l * 3) + mc.f9298k;
                            if (mc.f9295h > j14) {
                                long u4 = AbstractC1230sp.u(1000L);
                                float f8 = mc.f9296i - 1.0f;
                                long j15 = mc.e;
                                float f9 = (float) u4;
                                j8 = J2;
                                long j16 = mc.f9295h - ((f8 * f9) + (0.029999971f * f9));
                                long[] jArr = new long[3];
                                jArr[r15] = j14;
                                jArr[c6] = j15;
                                jArr[2] = j16;
                                max3 = jArr[r15];
                                for (int i6 = 1; i6 < 3; i6++) {
                                    long j17 = jArr[i6];
                                    if (j17 > max3) {
                                        max3 = j17;
                                    }
                                }
                                mc.f9295h = max3;
                            } else {
                                j8 = J2;
                                max3 = Math.max(mc.f9295h, Math.min(j8 - (Math.max(0.0f, mc.f9296i - 1.0f) / 1.0E-7f), j14));
                                mc.f9295h = max3;
                                long j18 = mc.g;
                                if (j18 != j7 && max3 > j18) {
                                    mc.f9295h = j18;
                                    max3 = j18;
                                }
                            }
                            long j19 = j8 - max3;
                            f6 = 1.0f;
                            if (Math.abs(j19) < mc.f9290a) {
                                mc.f9296i = 1.0f;
                            } else {
                                f6 = Math.max(0.97f, Math.min((((float) j19) * 1.0E-7f) + 1.0f, 1.03f));
                                mc.f9296i = f6;
                            }
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    if (this.f11819x.f().f11040a != f6) {
                        C0398Ya c0398Ya = new C0398Ya(f6, this.f11784F.f14251n.f11041b);
                        this.f11813r.f11659a.removeMessages(16);
                        this.f11819x.c(c0398Ya);
                        f(this.f11784F.f14251n, this.f11819x.f().f11040a, r15, r15);
                    }
                }
            }
        }
    }

    public final void y(AbstractC0519ce abstractC0519ce, C1389wF c1389wF, AbstractC0519ce abstractC0519ce2, C1389wF c1389wF2, long j6, boolean z5) {
        Object obj;
        C0398Ya c0398Ya;
        if (!F(abstractC0519ce, c1389wF)) {
            if (c1389wF.b()) {
                c0398Ya = C0398Ya.f11039d;
            } else {
                c0398Ya = this.f11784F.f14251n;
            }
            C1538zp c1538zp = this.f11819x;
            if (!c1538zp.f().equals(c0398Ya)) {
                this.f11813r.f11659a.removeMessages(16);
                c1538zp.c(c0398Ya);
                f(this.f11784F.f14251n, c0398Ya.f11040a, false, false);
                return;
            }
            return;
        }
        Object obj2 = c1389wF.f15144a;
        C0292Gd c0292Gd = this.f11817v;
        int i6 = abstractC0519ce.n(obj2, c0292Gd).f8333c;
        C0353Qd c0353Qd = this.f11816u;
        abstractC0519ce.e(i6, c0353Qd, 0L);
        R4 r42 = c0353Qd.f9845h;
        int i7 = AbstractC1230sp.f14158a;
        MC mc = this.f11805a0;
        mc.getClass();
        r42.getClass();
        long u4 = AbstractC1230sp.u(-9223372036854775807L);
        mc.f9292c = u4;
        mc.f9294f = u4;
        mc.g = u4;
        mc.c();
        if (j6 != -9223372036854775807L) {
            mc.f9293d = J(abstractC0519ce, obj2, j6);
            mc.c();
            return;
        }
        Object obj3 = c0353Qd.f9840a;
        if (!abstractC0519ce2.o()) {
            obj = abstractC0519ce2.e(abstractC0519ce2.n(c1389wF2.f15144a, c0292Gd).f8333c, c0353Qd, 0L).f9840a;
        } else {
            obj = null;
        }
        if (AbstractC1230sp.c(obj, obj3) && !z5) {
            return;
        }
        mc.f9293d = -9223372036854775807L;
        mc.c();
    }

    public final void z(boolean z5, boolean z6) {
        this.f11789K = z5;
        long j6 = -9223372036854775807L;
        if (z5 && !z6) {
            j6 = SystemClock.elapsedRealtime();
        }
        this.f11790L = j6;
    }
}

package com.google.android.gms.internal.ads;

import P4.C0104l;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class ZC extends AbstractC1429xB {

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f11140g0 = 0;

    /* renamed from: A, reason: collision with root package name */
    public final HD f11141A;

    /* renamed from: B, reason: collision with root package name */
    public final Looper f11142B;

    /* renamed from: C, reason: collision with root package name */
    public final C1258tG f11143C;

    /* renamed from: D, reason: collision with root package name */
    public final C1537zo f11144D;

    /* renamed from: E, reason: collision with root package name */
    public final WC f11145E;

    /* renamed from: F, reason: collision with root package name */
    public final XC f11146F;

    /* renamed from: G, reason: collision with root package name */
    public final JC f11147G;

    /* renamed from: H, reason: collision with root package name */
    public final long f11148H;

    /* renamed from: I, reason: collision with root package name */
    public int f11149I;

    /* renamed from: J, reason: collision with root package name */
    public int f11150J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f11151K;

    /* renamed from: L, reason: collision with root package name */
    public int f11152L;

    /* renamed from: M, reason: collision with root package name */
    public final AD f11153M;

    /* renamed from: N, reason: collision with root package name */
    public final SC f11154N;

    /* renamed from: O, reason: collision with root package name */
    public C0309Jb f11155O;

    /* renamed from: P, reason: collision with root package name */
    public Z8 f11156P;

    /* renamed from: Q, reason: collision with root package name */
    public Surface f11157Q;

    /* renamed from: R, reason: collision with root package name */
    public Surface f11158R;

    /* renamed from: S, reason: collision with root package name */
    public final int f11159S;

    /* renamed from: T, reason: collision with root package name */
    public C1054oo f11160T;

    /* renamed from: U, reason: collision with root package name */
    public final C0946mB f11161U;

    /* renamed from: V, reason: collision with root package name */
    public float f11162V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f11163W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f11164X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11165Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f11166Z;

    /* renamed from: a0, reason: collision with root package name */
    public Z8 f11167a0;

    /* renamed from: b0, reason: collision with root package name */
    public C1255tD f11168b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f11169c0;

    /* renamed from: d0, reason: collision with root package name */
    public long f11170d0;

    /* renamed from: e0, reason: collision with root package name */
    public final Cl f11171e0;
    public RF f0;

    /* renamed from: m, reason: collision with root package name */
    public final C1039oG f11172m;

    /* renamed from: n, reason: collision with root package name */
    public final C0309Jb f11173n;

    /* renamed from: o, reason: collision with root package name */
    public final C0585e0 f11174o;

    /* renamed from: p, reason: collision with root package name */
    public final Context f11175p;

    /* renamed from: q, reason: collision with root package name */
    public final BD f11176q;

    /* renamed from: r, reason: collision with root package name */
    public final VE[] f11177r;

    /* renamed from: s, reason: collision with root package name */
    public final C0863kG f11178s;

    /* renamed from: t, reason: collision with root package name */
    public final C0530cp f11179t;

    /* renamed from: u, reason: collision with root package name */
    public final C0555dD f11180u;

    /* renamed from: v, reason: collision with root package name */
    public final C1140qm f11181v;

    /* renamed from: w, reason: collision with root package name */
    public final CopyOnWriteArraySet f11182w;

    /* renamed from: x, reason: collision with root package name */
    public final C0292Gd f11183x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f11184y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f11185z;

    static {
        G7.a("media3.exoplayer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, com.google.android.gms.internal.ads.XC] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, com.google.android.gms.internal.ads.HC] */
    public ZC(RC rc, BD bd) {
        super(5);
        OD a6;
        int generateAudioSessionId;
        boolean equals;
        int i6 = 20;
        this.f11174o = new C0585e0(3);
        try {
            AbstractC0821jb.v("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0-alpha02] [" + AbstractC1230sp.e + "]");
            this.f11175p = rc.f9958a.getApplicationContext();
            this.f11141A = new HD(rc.f9959b);
            this.f11166Z = rc.f9964i;
            this.f11161U = rc.f9965j;
            this.f11159S = rc.f9966k;
            this.f11163W = false;
            this.f11148H = rc.f9970o;
            WC wc = new WC(this);
            this.f11145E = wc;
            this.f11146F = new Object();
            Handler handler = new Handler(rc.f9963h);
            this.f11177r = ((O4) rc.f9960c.f13715l).h(handler, wc, wc);
            this.f11178s = (C0863kG) rc.e.mo5b();
            Context context = rc.f9961d.f11667l;
            new D();
            new C0620es(context, 2);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            hashMap.clear();
            hashMap2.clear();
            this.f11143C = C1258tG.b(rc.g.f11667l);
            this.f11185z = rc.f9967l;
            this.f11153M = rc.f9968m;
            Looper looper = rc.f9963h;
            this.f11142B = looper;
            C1537zo c1537zo = rc.f9959b;
            this.f11144D = c1537zo;
            this.f11176q = bd;
            this.f11181v = new C1140qm(looper, c1537zo, new Gy(i6));
            this.f11182w = new CopyOnWriteArraySet();
            this.f11184y = new ArrayList();
            this.f0 = new RF();
            this.f11154N = SC.f10110a;
            this.f11172m = new C1039oG(new C1519zD[2], new InterfaceC0951mG[2], C0280Ef.f7899b, null);
            this.f11183x = new C0292Gd();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i7 = 0; i7 < 20; i7++) {
                int i8 = iArr[i7];
                K.W(!false);
                sparseBooleanArray.append(i8, true);
            }
            this.f11178s.getClass();
            K.W(!false);
            sparseBooleanArray.append(29, true);
            K.W(!false);
            r rVar = new r(sparseBooleanArray);
            this.f11173n = new C0309Jb(rVar);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i9 = 0; i9 < rVar.f13914a.size(); i9++) {
                int a7 = rVar.a(i9);
                K.W(!false);
                sparseBooleanArray2.append(a7, true);
            }
            K.W(!false);
            sparseBooleanArray2.append(4, true);
            K.W(!false);
            sparseBooleanArray2.append(10, true);
            K.W(!false);
            this.f11155O = new C0309Jb(new r(sparseBooleanArray2));
            this.f11179t = this.f11144D.a(this.f11142B, null);
            Cl cl = new Cl(23, this);
            this.f11171e0 = cl;
            this.f11168b0 = C1255tD.g(this.f11172m);
            this.f11141A.b(this.f11176q, this.f11142B);
            if (AbstractC1230sp.f14158a < 31) {
                a6 = new OD(rc.f9973r);
            } else {
                a6 = VC.a(this.f11175p, this, rc.f9971p, rc.f9973r);
            }
            this.f11180u = new C0555dD(this.f11177r, this.f11178s, this.f11172m, (InterfaceC0686gD) rc.f9962f.mo5b(), this.f11143C, this.f11141A, this.f11153M, rc.f9974s, rc.f9969n, this.f11142B, this.f11144D, cl, a6, this.f11154N);
            this.f11162V = 1.0f;
            Z8 z8 = Z8.f11111y;
            this.f11156P = z8;
            this.f11167a0 = z8;
            this.f11169c0 = -1;
            AudioManager audioManager = (AudioManager) this.f11175p.getSystemService("audio");
            if (audioManager == null) {
                generateAudioSessionId = -1;
            } else {
                generateAudioSessionId = audioManager.generateAudioSessionId();
            }
            int i10 = AbstractC1355vi.f15019a;
            this.f11164X = true;
            HD hd = this.f11141A;
            C1140qm c1140qm = this.f11181v;
            if (hd != null) {
                c1140qm.a(hd);
                C1258tG c1258tG = this.f11143C;
                Handler handler2 = new Handler(this.f11142B);
                HD hd2 = this.f11141A;
                c1258tG.getClass();
                hd2.getClass();
                C1103pt c1103pt = c1258tG.f14271l;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c1103pt.f13715l;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C1170rG c1170rG = (C1170rG) it.next();
                    if (c1170rG.f13953b == hd2) {
                        c1170rG.f13954c = true;
                        copyOnWriteArrayList.remove(c1170rG);
                    }
                }
                ((CopyOnWriteArrayList) c1103pt.f13715l).add(new C1170rG(handler2, hd2));
                this.f11182w.add(this.f11145E);
                Context context2 = rc.f9958a;
                WC wc2 = this.f11145E;
                ?? obj = new Object();
                context2.getApplicationContext();
                new zzhf(obj, handler, wc2);
                this.f11147G = new JC(rc.f9958a, handler, this.f11145E);
                C1265tg c1265tg = C1265tg.f14311d;
                this.f11160T = C1054oo.f13436c;
                C0863kG c0863kG = this.f11178s;
                C0946mB c0946mB = this.f11161U;
                synchronized (c0863kG.f12784c) {
                    equals = c0863kG.f12787h.equals(c0946mB);
                    c0863kG.f12787h = c0946mB;
                }
                if (!equals) {
                    c0863kG.f();
                }
                q1(1, 10, Integer.valueOf(generateAudioSessionId));
                q1(2, 10, Integer.valueOf(generateAudioSessionId));
                q1(1, 3, this.f11161U);
                q1(2, 4, Integer.valueOf(this.f11159S));
                q1(2, 5, 0);
                q1(1, 9, Boolean.valueOf(this.f11163W));
                q1(2, 7, this.f11146F);
                q1(6, 8, this.f11146F);
                q1(-1, 16, Integer.valueOf(this.f11166Z));
                this.f11174o.c();
                return;
            }
            throw null;
        } catch (Throwable th) {
            this.f11174o.c();
            throw th;
        }
    }

    public static long m1(C1255tD c1255tD) {
        C0353Qd c0353Qd = new C0353Qd();
        C0292Gd c0292Gd = new C0292Gd();
        c1255tD.f14240a.n(c1255tD.f14241b.f15144a, c0292Gd);
        long j6 = c1255tD.f14242c;
        if (j6 == -9223372036854775807L) {
            c1255tD.f14240a.e(c0292Gd.f8333c, c0353Qd, 0L).getClass();
            return 0L;
        }
        return j6;
    }

    public final boolean A1() {
        v1();
        return this.f11168b0.f14241b.b();
    }

    public final void B1(ED ed) {
        this.f11141A.f8552p.a(ed);
    }

    public final void C1() {
        String str;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = AbstractC1230sp.e;
        HashSet hashSet = G7.f8269a;
        synchronized (G7.class) {
            str = G7.f8270b;
        }
        AbstractC0821jb.v("Release " + hexString + " [AndroidXMedia3/1.4.0-alpha02] [" + str2 + "] [" + str + "]");
        v1();
        JC jc = this.f11147G;
        jc.f8852c = null;
        jc.a();
        if (!this.f11180u.I()) {
            C1140qm c1140qm = this.f11181v;
            c1140qm.c(10, new Gy(19));
            c1140qm.b();
        }
        this.f11181v.d();
        this.f11179t.f11659a.removeCallbacksAndMessages(null);
        C1258tG c1258tG = this.f11143C;
        HD hd = this.f11141A;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c1258tG.f14271l.f13715l;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1170rG c1170rG = (C1170rG) it.next();
            if (c1170rG.f13953b == hd) {
                c1170rG.f13954c = true;
                copyOnWriteArrayList.remove(c1170rG);
            }
        }
        this.f11168b0.getClass();
        C1255tD e = this.f11168b0.e(1);
        this.f11168b0 = e;
        C1255tD a6 = e.a(e.f14241b);
        this.f11168b0 = a6;
        a6.f14252o = a6.f14254q;
        this.f11168b0.f14253p = 0L;
        HD hd2 = this.f11141A;
        C0530cp c0530cp = hd2.f8554r;
        K.w(c0530cp);
        c0530cp.b(new RunnableC0746hm(18, hd2));
        this.f11178s.d();
        Surface surface = this.f11158R;
        if (surface != null) {
            surface.release();
            this.f11158R = null;
        }
        int i6 = AbstractC1355vi.f15019a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void T0(int i6, long j6) {
        boolean z5;
        v1();
        if (i6 != -1) {
            if (i6 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.M(z5);
            AbstractC0519ce abstractC0519ce = this.f11168b0.f14240a;
            if (!abstractC0519ce.o() && i6 >= abstractC0519ce.c()) {
                return;
            }
            HD hd = this.f11141A;
            if (!hd.f8555s) {
                DD e = hd.e();
                hd.f8555s = true;
                hd.i(e, -1, new FD(21));
            }
            this.f11149I++;
            if (A1()) {
                AbstractC0821jb.x("seekTo ignored because an ad is playing");
                x1.c cVar = new x1.c(this.f11168b0);
                cVar.a(1);
                ZC zc = (ZC) this.f11171e0.f7545l;
                zc.getClass();
                zc.f11179t.b(new Ym(14, zc, cVar));
                return;
            }
            C1255tD c1255tD = this.f11168b0;
            int i7 = c1255tD.e;
            if (i7 == 3 || (i7 == 4 && !abstractC0519ce.o())) {
                c1255tD = this.f11168b0.e(2);
            }
            int W02 = W0();
            C1255tD o12 = o1(c1255tD, abstractC0519ce, n1(abstractC0519ce, i6, j6));
            long u4 = AbstractC1230sp.u(j6);
            C0555dD c0555dD = this.f11180u;
            c0555dD.getClass();
            c0555dD.f11813r.a(3, new C0511cD(abstractC0519ce, i6, u4)).a();
            u1(o12, 0, 1, true, 1, l1(o12), W02);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final int W0() {
        v1();
        int j1 = j1(this.f11168b0);
        if (j1 == -1) {
            return 0;
        }
        return j1;
    }

    public final int c() {
        v1();
        return this.f11168b0.e;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final AbstractC0519ce e1() {
        v1();
        return this.f11168b0.f14240a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void g() {
        v1();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void h1() {
        v1();
    }

    public final void i1(C0258Be c0258Be) {
        v1();
        C1140qm c1140qm = this.f11141A.f8552p;
        c1140qm.e();
        CopyOnWriteArraySet copyOnWriteArraySet = c1140qm.f13881d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C0658fm c0658fm = (C0658fm) it.next();
            if (c0658fm.f12163a.equals(c0258Be)) {
                c0658fm.f12166d = true;
                if (c0658fm.f12165c) {
                    c0658fm.f12165c = false;
                    r e = c0658fm.f12164b.e();
                    c1140qm.f13880c.e(c0658fm.f12163a, e);
                }
                copyOnWriteArraySet.remove(c0658fm);
            }
        }
    }

    public final int j1(C1255tD c1255tD) {
        if (c1255tD.f14240a.o()) {
            return this.f11169c0;
        }
        return c1255tD.f14240a.n(c1255tD.f14241b.f15144a, this.f11183x).f8333c;
    }

    public final long k1(C1255tD c1255tD) {
        if (c1255tD.f14241b.b()) {
            Object obj = c1255tD.f14241b.f15144a;
            C0292Gd c0292Gd = this.f11183x;
            AbstractC0519ce abstractC0519ce = c1255tD.f14240a;
            abstractC0519ce.n(obj, c0292Gd);
            long j6 = c1255tD.f14242c;
            if (j6 == -9223372036854775807L) {
                abstractC0519ce.e(j1(c1255tD), (C0353Qd) this.f15282k, 0L).getClass();
                return AbstractC1230sp.x(0L);
            }
            return AbstractC1230sp.x(0L) + AbstractC1230sp.x(j6);
        }
        return AbstractC1230sp.x(l1(c1255tD));
    }

    public final long l1(C1255tD c1255tD) {
        if (c1255tD.f14240a.o()) {
            return AbstractC1230sp.u(this.f11170d0);
        }
        long j6 = c1255tD.f14254q;
        if (c1255tD.f14241b.b()) {
            return j6;
        }
        c1255tD.f14240a.n(c1255tD.f14241b.f15144a, this.f11183x);
        return j6;
    }

    public final Pair n1(AbstractC0519ce abstractC0519ce, int i6, long j6) {
        if (abstractC0519ce.o()) {
            this.f11169c0 = i6;
            if (j6 == -9223372036854775807L) {
                j6 = 0;
            }
            this.f11170d0 = j6;
            return null;
        }
        if (i6 == -1 || i6 >= abstractC0519ce.c()) {
            i6 = abstractC0519ce.g(false);
            abstractC0519ce.e(i6, (C0353Qd) this.f15282k, 0L).getClass();
            j6 = AbstractC1230sp.x(0L);
        }
        return abstractC0519ce.l((C0353Qd) this.f15282k, this.f11183x, i6, AbstractC1230sp.u(j6));
    }

    public final C1255tD o1(C1255tD c1255tD, AbstractC0519ce abstractC0519ce, Pair pair) {
        boolean z5;
        C1389wF c1389wF;
        VF vf;
        C1039oG c1039oG;
        List list;
        long j6;
        if (abstractC0519ce.o() || pair != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        AbstractC0519ce abstractC0519ce2 = c1255tD.f14240a;
        long k12 = k1(c1255tD);
        C1255tD f6 = c1255tD.f(abstractC0519ce);
        if (abstractC0519ce.o()) {
            C1389wF c1389wF2 = C1255tD.f14239s;
            long u4 = AbstractC1230sp.u(this.f11170d0);
            C1255tD a6 = f6.b(c1389wF2, u4, u4, u4, 0L, VF.f10611d, this.f11172m, Iu.f8795o).a(c1389wF2);
            a6.f14252o = a6.f14254q;
            return a6;
        }
        Object obj = f6.f14241b.f15144a;
        int i6 = AbstractC1230sp.f14158a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            c1389wF = new C1389wF(-1L, pair.first);
        } else {
            c1389wF = f6.f14241b;
        }
        long longValue = ((Long) pair.second).longValue();
        long u5 = AbstractC1230sp.u(k12);
        if (!abstractC0519ce2.o()) {
            abstractC0519ce2.n(obj, this.f11183x);
        }
        if (!equals || longValue < u5) {
            C1389wF c1389wF3 = c1389wF;
            K.W(!c1389wF3.b());
            if (!equals) {
                vf = VF.f10611d;
            } else {
                vf = f6.f14245h;
            }
            VF vf2 = vf;
            if (!equals) {
                c1039oG = this.f11172m;
            } else {
                c1039oG = f6.f14246i;
            }
            C1039oG c1039oG2 = c1039oG;
            if (!equals) {
                C1104pu c1104pu = AbstractC1191ru.f14031l;
                list = Iu.f8795o;
            } else {
                list = f6.f14247j;
            }
            C1255tD a7 = f6.b(c1389wF3, longValue, longValue, longValue, 0L, vf2, c1039oG2, list).a(c1389wF3);
            a7.f14252o = longValue;
            return a7;
        }
        if (longValue == u5) {
            int a8 = abstractC0519ce.a(f6.f14248k.f15144a);
            if (a8 != -1 && abstractC0519ce.d(a8, this.f11183x, false).f8333c == abstractC0519ce.n(c1389wF.f15144a, this.f11183x).f8333c) {
                return f6;
            }
            abstractC0519ce.n(c1389wF.f15144a, this.f11183x);
            if (c1389wF.b()) {
                j6 = this.f11183x.a(c1389wF.f15145b, c1389wF.f15146c);
            } else {
                j6 = this.f11183x.f8334d;
            }
            C1389wF c1389wF4 = c1389wF;
            C1255tD a9 = f6.b(c1389wF4, f6.f14254q, f6.f14254q, f6.f14243d, j6 - f6.f14254q, f6.f14245h, f6.f14246i, f6.f14247j).a(c1389wF4);
            a9.f14252o = j6;
            return a9;
        }
        C1389wF c1389wF5 = c1389wF;
        K.W(!c1389wF5.b());
        long max = Math.max(0L, f6.f14253p - (longValue - u5));
        long j7 = f6.f14252o;
        if (f6.f14248k.equals(f6.f14241b)) {
            j7 = longValue + max;
        }
        C1255tD b2 = f6.b(c1389wF5, longValue, longValue, longValue, max, f6.f14245h, f6.f14246i, f6.f14247j);
        b2.f14252o = j7;
        return b2;
    }

    public final void p1(int i6, int i7) {
        C1054oo c1054oo = this.f11160T;
        if (i6 == c1054oo.f13437a && i7 == c1054oo.f13438b) {
            return;
        }
        this.f11160T = new C1054oo(i6, i7);
        Gy gy = new Gy(i6, i7);
        C1140qm c1140qm = this.f11181v;
        c1140qm.c(24, gy);
        c1140qm.b();
        q1(2, 14, new C1054oo(i6, i7));
    }

    public final void q1(int i6, int i7, Object obj) {
        VE[] veArr = this.f11177r;
        int length = veArr.length;
        for (int i8 = 0; i8 < 2; i8++) {
            VE ve = veArr[i8];
            if (i6 == -1 || ve.f10581l == i6) {
                j1(this.f11168b0);
                AbstractC0519ce abstractC0519ce = this.f11168b0.f14240a;
                C0555dD c0555dD = this.f11180u;
                C1387wD c1387wD = new C1387wD(c0555dD, ve, c0555dD.f11815t);
                K.W(!c1387wD.f15129f);
                c1387wD.f15127c = i7;
                K.W(!c1387wD.f15129f);
                c1387wD.f15128d = obj;
                c1387wD.a();
            }
        }
    }

    public final void r1(Surface surface) {
        ArrayList arrayList = new ArrayList();
        VE[] veArr = this.f11177r;
        int length = veArr.length;
        boolean z5 = false;
        for (int i6 = 0; i6 < 2; i6++) {
            VE ve = veArr[i6];
            if (ve.f10581l == 2) {
                j1(this.f11168b0);
                AbstractC0519ce abstractC0519ce = this.f11168b0.f14240a;
                C0555dD c0555dD = this.f11180u;
                C1387wD c1387wD = new C1387wD(c0555dD, ve, c0555dD.f11815t);
                K.W(!c1387wD.f15129f);
                c1387wD.f15127c = 1;
                K.W(true ^ c1387wD.f15129f);
                c1387wD.f15128d = surface;
                c1387wD.a();
                arrayList.add(c1387wD);
            }
        }
        Surface surface2 = this.f11157Q;
        if (surface2 != null && surface2 != surface) {
            try {
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((C1387wD) obj).c(this.f11148H);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z5 = true;
            }
            Surface surface3 = this.f11157Q;
            Surface surface4 = this.f11158R;
            if (surface3 == surface4) {
                surface4.release();
                this.f11158R = null;
            }
        }
        this.f11157Q = surface;
        if (z5) {
            s1(new PC(2, new C0104l("Detaching surface timed out.", 7), 1003));
        }
    }

    public final void s1(PC pc) {
        C1255tD c1255tD = this.f11168b0;
        C1255tD a6 = c1255tD.a(c1255tD.f14241b);
        a6.f14252o = a6.f14254q;
        a6.f14253p = 0L;
        C1255tD e = a6.e(1);
        if (pc != null) {
            e = e.d(pc);
        }
        C1255tD c1255tD2 = e;
        this.f11149I++;
        C0530cp c0530cp = this.f11180u.f11813r;
        c0530cp.getClass();
        Ro e4 = C0530cp.e();
        e4.f10020a = c0530cp.f11659a.obtainMessage(6);
        e4.a();
        u1(c1255tD2, 0, 1, false, 5, -9223372036854775807L, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final void t1(int i6, int i7, boolean z5) {
        ?? r15;
        int i8 = 0;
        if (z5 && i6 != -1) {
            r15 = 1;
        } else {
            r15 = 0;
        }
        if (r15 != 0 && i6 != 1) {
            i8 = 1;
        }
        C1255tD c1255tD = this.f11168b0;
        if (c1255tD.f14249l == r15 && c1255tD.f14250m == i8) {
            return;
        }
        this.f11149I++;
        C1255tD c6 = c1255tD.c(i8, r15);
        C0530cp c0530cp = this.f11180u.f11813r;
        c0530cp.getClass();
        Ro e = C0530cp.e();
        e.f10020a = c0530cp.f11659a.obtainMessage(1, r15, i8);
        e.a();
        u1(c6, 0, i7, false, 5, -9223372036854775807L, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x054d A[LOOP:0: B:99:0x0545->B:101:0x054d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0563 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0570 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x057c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x058f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x059d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u1(C1255tD c1255tD, int i6, int i7, boolean z5, int i8, long j6, int i9) {
        int i10;
        boolean z6;
        Pair pair;
        boolean z7;
        boolean z8;
        int i11;
        Pair pair2;
        boolean booleanValue;
        C1337v7 c1337v7;
        List list;
        AbstractC0519ce e12;
        Z8 z82;
        boolean z9;
        boolean z10;
        int c6;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        C1039oG c1039oG;
        C1039oG c1039oG2;
        int i12;
        byte b2;
        int i13;
        int i14;
        byte b6;
        C0309Jb c0309Jb;
        boolean p12;
        AbstractC0519ce e13;
        boolean z15;
        AbstractC0519ce e14;
        int i15;
        boolean z16;
        AbstractC0519ce e15;
        boolean z17;
        AbstractC0519ce e16;
        boolean z18;
        boolean z19;
        AbstractC0519ce e17;
        boolean z20;
        boolean o5;
        r rVar;
        int i16;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        C0309Jb c0309Jb2;
        int i17;
        Object obj;
        C1337v7 c1337v72;
        Object obj2;
        int i18;
        long j7;
        long m1;
        Object obj3;
        C1337v7 c1337v73;
        Object obj4;
        int i19;
        long j8;
        int i20 = i8;
        C1255tD c1255tD2 = this.f11168b0;
        this.f11168b0 = c1255tD;
        boolean equals = c1255tD2.f14240a.equals(c1255tD.f14240a);
        AbstractC0519ce abstractC0519ce = c1255tD2.f14240a;
        AbstractC0519ce abstractC0519ce2 = c1255tD.f14240a;
        if (abstractC0519ce2.o() && abstractC0519ce.o()) {
            pair2 = new Pair(Boolean.FALSE, -1);
        } else if (abstractC0519ce2.o() != abstractC0519ce.o()) {
            pair2 = new Pair(Boolean.TRUE, 3);
        } else {
            if (!abstractC0519ce.e(abstractC0519ce.n(c1255tD2.f14241b.f15144a, this.f11183x).f8333c, (C0353Qd) this.f15282k, 0L).f9840a.equals(abstractC0519ce2.e(abstractC0519ce2.n(c1255tD.f14241b.f15144a, this.f11183x).f8333c, (C0353Qd) this.f15282k, 0L).f9840a)) {
                if (z5) {
                    if (i20 == 0) {
                        i20 = 0;
                        z7 = true;
                        i11 = 1;
                        pair = new Pair(Boolean.TRUE, Integer.valueOf(i11));
                    } else {
                        z7 = true;
                        z8 = true;
                    }
                } else {
                    z7 = false;
                    z8 = false;
                }
                if (z7 && i20 == 1) {
                    z7 = z8;
                    i11 = 2;
                } else if (!equals) {
                    i11 = 3;
                } else {
                    throw new IllegalStateException();
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i11));
            } else {
                if (z5) {
                    if (i20 == 0) {
                        if (c1255tD2.f14241b.f15147d < c1255tD.f14241b.f15147d) {
                            pair = new Pair(Boolean.TRUE, 0);
                            i20 = 0;
                            z7 = true;
                        } else {
                            z6 = true;
                            i10 = 0;
                        }
                    } else {
                        i10 = i20;
                        z6 = true;
                    }
                } else {
                    i10 = i20;
                    z6 = false;
                }
                pair = new Pair(Boolean.FALSE, -1);
                int i21 = i10;
                z7 = z6;
                i20 = i21;
            }
            booleanValue = ((Boolean) pair.first).booleanValue();
            int intValue = ((Integer) pair.second).intValue();
            if (!booleanValue) {
                if (!c1255tD.f14240a.o()) {
                    c1337v7 = c1255tD.f14240a.e(c1255tD.f14240a.n(c1255tD.f14241b.f15144a, this.f11183x).f8333c, (C0353Qd) this.f15282k, 0L).f9841b;
                } else {
                    c1337v7 = null;
                }
                this.f11167a0 = Z8.f11111y;
            } else {
                c1337v7 = null;
            }
            if (!booleanValue || !c1255tD2.f14247j.equals(c1255tD.f14247j)) {
                C1338v8 a6 = this.f11167a0.a();
                list = c1255tD.f14247j;
                for (int i22 = 0; i22 < list.size(); i22++) {
                    C1471y9 c1471y9 = (C1471y9) list.get(i22);
                    int i23 = 0;
                    while (true) {
                        InterfaceC1032o9[] interfaceC1032o9Arr = c1471y9.f15512k;
                        if (i23 < interfaceC1032o9Arr.length) {
                            interfaceC1032o9Arr[i23].a(a6);
                            i23++;
                        }
                    }
                }
                this.f11167a0 = new Z8(a6);
            }
            e12 = e1();
            if (!e12.o()) {
                z82 = this.f11167a0;
            } else {
                C1337v7 c1337v74 = e12.e(W0(), (C0353Qd) this.f15282k, 0L).f9841b;
                C1338v8 a7 = this.f11167a0.a();
                Z8 z83 = c1337v74.f14943d;
                if (z83 != null) {
                    CharSequence charSequence = z83.f11112a;
                    if (charSequence != null) {
                        a7.f14944a = charSequence;
                    }
                    CharSequence charSequence2 = z83.f11113b;
                    if (charSequence2 != null) {
                        a7.f14945b = charSequence2;
                    }
                    CharSequence charSequence3 = z83.f11114c;
                    if (charSequence3 != null) {
                        a7.f14946c = charSequence3;
                    }
                    CharSequence charSequence4 = z83.f11115d;
                    if (charSequence4 != null) {
                        a7.f14947d = charSequence4;
                    }
                    CharSequence charSequence5 = z83.e;
                    if (charSequence5 != null) {
                        a7.e = charSequence5;
                    }
                    byte[] bArr = z83.f11116f;
                    if (bArr != null) {
                        a7.f14948f = (byte[]) bArr.clone();
                        a7.g = z83.g;
                    }
                    Integer num = z83.f11117h;
                    if (num != null) {
                        a7.f14949h = num;
                    }
                    Integer num2 = z83.f11118i;
                    if (num2 != null) {
                        a7.f14950i = num2;
                    }
                    Integer num3 = z83.f11119j;
                    if (num3 != null) {
                        a7.f14951j = num3;
                    }
                    Boolean bool = z83.f11120k;
                    if (bool != null) {
                        a7.f14952k = bool;
                    }
                    Integer num4 = z83.f11121l;
                    if (num4 != null) {
                        a7.f14953l = num4;
                    }
                    Integer num5 = z83.f11122m;
                    if (num5 != null) {
                        a7.f14953l = num5;
                    }
                    Integer num6 = z83.f11123n;
                    if (num6 != null) {
                        a7.f14954m = num6;
                    }
                    Integer num7 = z83.f11124o;
                    if (num7 != null) {
                        a7.f14955n = num7;
                    }
                    Integer num8 = z83.f11125p;
                    if (num8 != null) {
                        a7.f14956o = num8;
                    }
                    Integer num9 = z83.f11126q;
                    if (num9 != null) {
                        a7.f14957p = num9;
                    }
                    Integer num10 = z83.f11127r;
                    if (num10 != null) {
                        a7.f14958q = num10;
                    }
                    CharSequence charSequence6 = z83.f11128s;
                    if (charSequence6 != null) {
                        a7.f14959r = charSequence6;
                    }
                    CharSequence charSequence7 = z83.f11129t;
                    if (charSequence7 != null) {
                        a7.f14960s = charSequence7;
                    }
                    CharSequence charSequence8 = z83.f11130u;
                    if (charSequence8 != null) {
                        a7.f14961t = charSequence8;
                    }
                    CharSequence charSequence9 = z83.f11131v;
                    if (charSequence9 != null) {
                        a7.f14962u = charSequence9;
                    }
                    CharSequence charSequence10 = z83.f11132w;
                    if (charSequence10 != null) {
                        a7.f14963v = charSequence10;
                    }
                    Integer num11 = z83.f11133x;
                    if (num11 != null) {
                        a7.f14964w = num11;
                    }
                }
                z82 = new Z8(a7);
            }
            boolean equals2 = z82.equals(this.f11156P);
            this.f11156P = z82;
            if (c1255tD2.f14249l == c1255tD.f14249l) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (c1255tD2.e == c1255tD.e) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((!z10 || z9) && ((c6 = c()) == 2 || c6 == 3)) {
                v1();
                this.f11168b0.getClass();
                z1();
                z1();
            }
            if (c1255tD2.g == c1255tD.g) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!equals) {
                this.f11181v.c(0, new TC(c1255tD, i6));
            }
            if (!z7) {
                C0292Gd c0292Gd = new C0292Gd();
                if (!c1255tD2.f14240a.o()) {
                    Object obj5 = c1255tD2.f14241b.f15144a;
                    c1255tD2.f14240a.n(obj5, c0292Gd);
                    int i24 = c0292Gd.f8333c;
                    int a8 = c1255tD2.f14240a.a(obj5);
                    z12 = z9;
                    z13 = equals2;
                    z14 = z10;
                    obj = c1255tD2.f14240a.e(i24, (C0353Qd) this.f15282k, 0L).f9840a;
                    c1337v72 = ((C0353Qd) this.f15282k).f9841b;
                    obj2 = obj5;
                    i17 = i24;
                    i18 = a8;
                } else {
                    z12 = z9;
                    z13 = equals2;
                    z14 = z10;
                    i17 = i9;
                    obj = null;
                    c1337v72 = null;
                    obj2 = null;
                    i18 = -1;
                }
                if (i20 == 0) {
                    if (c1255tD2.f14241b.b()) {
                        C1389wF c1389wF = c1255tD2.f14241b;
                        j7 = c0292Gd.a(c1389wF.f15145b, c1389wF.f15146c);
                        m1 = m1(c1255tD2);
                        int i25 = AbstractC1230sp.f14158a;
                        C1389wF c1389wF2 = c1255tD2.f14241b;
                        C0866kc c0866kc = new C0866kc(obj, i17, c1337v72, obj2, i18, AbstractC1230sp.x(j7), AbstractC1230sp.x(m1), c1389wF2.f15145b, c1389wF2.f15146c);
                        int W02 = W0();
                        if (this.f11168b0.f14240a.o()) {
                            C1255tD c1255tD3 = this.f11168b0;
                            Object obj6 = c1255tD3.f14241b.f15144a;
                            c1255tD3.f14240a.n(obj6, this.f11183x);
                            i19 = this.f11168b0.f14240a.a(obj6);
                            obj4 = obj6;
                            obj3 = this.f11168b0.f14240a.e(W02, (C0353Qd) this.f15282k, 0L).f9840a;
                            c1337v73 = ((C0353Qd) this.f15282k).f9841b;
                        } else {
                            obj3 = null;
                            c1337v73 = null;
                            obj4 = null;
                            i19 = -1;
                        }
                        long x2 = AbstractC1230sp.x(j6);
                        if (!this.f11168b0.f14241b.b()) {
                            j8 = AbstractC1230sp.x(m1(this.f11168b0));
                        } else {
                            j8 = x2;
                        }
                        C1389wF c1389wF3 = this.f11168b0.f14241b;
                        this.f11181v.c(11, new O3(i20, c0866kc, new C0866kc(obj3, W02, c1337v73, obj4, i19, x2, j8, c1389wF3.f15145b, c1389wF3.f15146c)));
                    } else {
                        if (c1255tD2.f14241b.e != -1) {
                            j7 = m1(this.f11168b0);
                        } else {
                            j7 = c0292Gd.f8334d;
                        }
                        m1 = j7;
                        int i252 = AbstractC1230sp.f14158a;
                        C1389wF c1389wF22 = c1255tD2.f14241b;
                        C0866kc c0866kc2 = new C0866kc(obj, i17, c1337v72, obj2, i18, AbstractC1230sp.x(j7), AbstractC1230sp.x(m1), c1389wF22.f15145b, c1389wF22.f15146c);
                        int W022 = W0();
                        if (this.f11168b0.f14240a.o()) {
                        }
                        long x22 = AbstractC1230sp.x(j6);
                        if (!this.f11168b0.f14241b.b()) {
                        }
                        C1389wF c1389wF32 = this.f11168b0.f14241b;
                        this.f11181v.c(11, new O3(i20, c0866kc2, new C0866kc(obj3, W022, c1337v73, obj4, i19, x22, j8, c1389wF32.f15145b, c1389wF32.f15146c)));
                    }
                } else if (c1255tD2.f14241b.b()) {
                    j7 = c1255tD2.f14254q;
                    m1 = m1(c1255tD2);
                    int i2522 = AbstractC1230sp.f14158a;
                    C1389wF c1389wF222 = c1255tD2.f14241b;
                    C0866kc c0866kc22 = new C0866kc(obj, i17, c1337v72, obj2, i18, AbstractC1230sp.x(j7), AbstractC1230sp.x(m1), c1389wF222.f15145b, c1389wF222.f15146c);
                    int W0222 = W0();
                    if (this.f11168b0.f14240a.o()) {
                    }
                    long x222 = AbstractC1230sp.x(j6);
                    if (!this.f11168b0.f14241b.b()) {
                    }
                    C1389wF c1389wF322 = this.f11168b0.f14241b;
                    this.f11181v.c(11, new O3(i20, c0866kc22, new C0866kc(obj3, W0222, c1337v73, obj4, i19, x222, j8, c1389wF322.f15145b, c1389wF322.f15146c)));
                } else {
                    j7 = c1255tD2.f14254q;
                    m1 = j7;
                    int i25222 = AbstractC1230sp.f14158a;
                    C1389wF c1389wF2222 = c1255tD2.f14241b;
                    C0866kc c0866kc222 = new C0866kc(obj, i17, c1337v72, obj2, i18, AbstractC1230sp.x(j7), AbstractC1230sp.x(m1), c1389wF2222.f15145b, c1389wF2222.f15146c);
                    int W02222 = W0();
                    if (this.f11168b0.f14240a.o()) {
                    }
                    long x2222 = AbstractC1230sp.x(j6);
                    if (!this.f11168b0.f14241b.b()) {
                    }
                    C1389wF c1389wF3222 = this.f11168b0.f14241b;
                    this.f11181v.c(11, new O3(i20, c0866kc222, new C0866kc(obj3, W02222, c1337v73, obj4, i19, x2222, j8, c1389wF3222.f15145b, c1389wF3222.f15146c)));
                }
            } else {
                z12 = z9;
                z13 = equals2;
                z14 = z10;
            }
            if (booleanValue) {
                this.f11181v.c(1, new Gy(c1337v7, intValue));
            }
            if (c1255tD2.f14244f != c1255tD.f14244f) {
                byte b7 = 0;
                this.f11181v.c(10, new UC(c1255tD, 2, b7));
                if (c1255tD.f14244f != null) {
                    this.f11181v.c(10, new TC(c1255tD, 3, b7));
                }
            }
            c1039oG = c1255tD2.f14246i;
            c1039oG2 = c1255tD.f14246i;
            if (c1039oG != c1039oG2) {
                C0863kG c0863kG = this.f11178s;
                Object obj7 = c1039oG2.f13370o;
                c0863kG.getClass();
                this.f11181v.c(2, new UC(c1255tD, 3, (byte) 0));
            }
            if (!z13) {
                this.f11181v.c(14, new Gy(this.f11156P));
            }
            if (!z11) {
                i12 = 4;
                b2 = 0;
                this.f11181v.c(3, new TC(c1255tD, i12, b2));
            } else {
                i12 = 4;
                b2 = 0;
            }
            if (!z14 || z12) {
                this.f11181v.c(-1, new UC(c1255tD, i12, b2));
            }
            if (!z14) {
                i13 = 5;
                this.f11181v.c(i12, new TC(c1255tD, i13, b2));
            } else {
                i13 = 5;
            }
            if (z12) {
                this.f11181v.c(i13, new UC(c1255tD, i7));
            }
            if (c1255tD2.f14250m == c1255tD.f14250m) {
                i14 = 1;
                b6 = 0;
                this.f11181v.c(6, new TC(c1255tD, i14, b6));
            } else {
                i14 = 1;
                b6 = 0;
            }
            if (c1255tD2.h() != c1255tD.h()) {
                this.f11181v.c(7, new UC(c1255tD, i14, b6));
            }
            if (!c1255tD2.f14251n.equals(c1255tD.f14251n)) {
                this.f11181v.c(12, new TC(c1255tD, 2, b6));
            }
            c0309Jb = this.f11155O;
            BD bd = this.f11176q;
            C0309Jb c0309Jb3 = this.f11173n;
            int i26 = AbstractC1230sp.f14158a;
            p12 = bd.p1();
            e13 = bd.e1();
            if (e13.o() && e13.e(bd.W0(), (C0353Qd) bd.f15282k, 0L).f9844f) {
                z15 = true;
            } else {
                z15 = false;
            }
            e14 = bd.e1();
            if (!e14.o()) {
                z16 = false;
                i15 = -1;
            } else {
                int W03 = bd.W0();
                bd.g();
                bd.h1();
                int k5 = e14.k(W03);
                i15 = -1;
                if (k5 != -1) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            e15 = bd.e1();
            if (e15.o()) {
                int W04 = bd.W0();
                bd.g();
                bd.h1();
                if (e15.j(W04, 0, false) != i15) {
                    z17 = true;
                    e16 = bd.e1();
                    if (!e16.o()) {
                        z18 = z15;
                        if (e16.e(bd.W0(), (C0353Qd) bd.f15282k, 0L).b()) {
                            z19 = true;
                            e17 = bd.e1();
                            if (e17.o() && e17.e(bd.W0(), (C0353Qd) bd.f15282k, 0L).g) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            o5 = bd.e1().o();
                            M.f fVar = new M.f(4);
                            rVar = c0309Jb3.f8902a;
                            for (i16 = 0; i16 < rVar.f13914a.size(); i16++) {
                                fVar.d(rVar.a(i16));
                            }
                            if (!p12) {
                                fVar.d(4);
                            }
                            if (!z18 && !p12) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                fVar.d(5);
                            }
                            if (!z16 && !p12) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (z22) {
                                fVar.d(6);
                            }
                            if (!o5 || ((!z16 && z19 && !z18) || p12)) {
                                z23 = false;
                            } else {
                                z23 = true;
                            }
                            if (z23) {
                                fVar.d(7);
                            }
                            if (!z17 && !p12) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            if (z24) {
                                fVar.d(8);
                            }
                            if (!o5 || ((!z17 && (!z19 || !z20)) || p12)) {
                                z25 = false;
                            } else {
                                z25 = true;
                            }
                            if (z25) {
                                fVar.d(9);
                            }
                            if (!p12) {
                                fVar.d(10);
                            }
                            if (!z18 && !p12) {
                                z26 = true;
                            } else {
                                z26 = false;
                            }
                            if (z26) {
                                fVar.d(11);
                            }
                            if (!z18 && !p12) {
                                z27 = true;
                            } else {
                                z27 = false;
                            }
                            if (z27) {
                                fVar.d(12);
                            }
                            c0309Jb2 = new C0309Jb(fVar.e());
                            this.f11155O = c0309Jb2;
                            if (!c0309Jb2.equals(c0309Jb)) {
                                this.f11181v.c(13, new C1103pt(9, this));
                            }
                            this.f11181v.b();
                        }
                    } else {
                        z18 = z15;
                    }
                    z19 = false;
                    e17 = bd.e1();
                    if (e17.o()) {
                    }
                    z20 = false;
                    o5 = bd.e1().o();
                    M.f fVar2 = new M.f(4);
                    rVar = c0309Jb3.f8902a;
                    while (i16 < rVar.f13914a.size()) {
                    }
                    if (!p12) {
                    }
                    if (!z18) {
                    }
                    z21 = false;
                    if (z21) {
                    }
                    if (!z16) {
                    }
                    z22 = false;
                    if (z22) {
                    }
                    if (!o5) {
                    }
                    z23 = false;
                    if (z23) {
                    }
                    if (!z17) {
                    }
                    z24 = false;
                    if (z24) {
                    }
                    if (!o5) {
                    }
                    z25 = false;
                    if (z25) {
                    }
                    if (!p12) {
                    }
                    if (!z18) {
                    }
                    z26 = false;
                    if (z26) {
                    }
                    if (!z18) {
                    }
                    z27 = false;
                    if (z27) {
                    }
                    c0309Jb2 = new C0309Jb(fVar2.e());
                    this.f11155O = c0309Jb2;
                    if (!c0309Jb2.equals(c0309Jb)) {
                    }
                    this.f11181v.b();
                }
            }
            z17 = false;
            e16 = bd.e1();
            if (!e16.o()) {
            }
            z19 = false;
            e17 = bd.e1();
            if (e17.o()) {
            }
            z20 = false;
            o5 = bd.e1().o();
            M.f fVar22 = new M.f(4);
            rVar = c0309Jb3.f8902a;
            while (i16 < rVar.f13914a.size()) {
            }
            if (!p12) {
            }
            if (!z18) {
            }
            z21 = false;
            if (z21) {
            }
            if (!z16) {
            }
            z22 = false;
            if (z22) {
            }
            if (!o5) {
            }
            z23 = false;
            if (z23) {
            }
            if (!z17) {
            }
            z24 = false;
            if (z24) {
            }
            if (!o5) {
            }
            z25 = false;
            if (z25) {
            }
            if (!p12) {
            }
            if (!z18) {
            }
            z26 = false;
            if (z26) {
            }
            if (!z18) {
            }
            z27 = false;
            if (z27) {
            }
            c0309Jb2 = new C0309Jb(fVar22.e());
            this.f11155O = c0309Jb2;
            if (!c0309Jb2.equals(c0309Jb)) {
            }
            this.f11181v.b();
        }
        pair = pair2;
        z7 = z5;
        booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue2 = ((Integer) pair.second).intValue();
        if (!booleanValue) {
        }
        if (!booleanValue) {
        }
        C1338v8 a62 = this.f11167a0.a();
        list = c1255tD.f14247j;
        while (i22 < list.size()) {
        }
        this.f11167a0 = new Z8(a62);
        e12 = e1();
        if (!e12.o()) {
        }
        boolean equals22 = z82.equals(this.f11156P);
        this.f11156P = z82;
        if (c1255tD2.f14249l == c1255tD.f14249l) {
        }
        if (c1255tD2.e == c1255tD.e) {
        }
        if (!z10) {
        }
        v1();
        this.f11168b0.getClass();
        z1();
        z1();
        if (c1255tD2.g == c1255tD.g) {
        }
        if (!equals) {
        }
        if (!z7) {
        }
        if (booleanValue) {
        }
        if (c1255tD2.f14244f != c1255tD.f14244f) {
        }
        c1039oG = c1255tD2.f14246i;
        c1039oG2 = c1255tD.f14246i;
        if (c1039oG != c1039oG2) {
        }
        if (!z13) {
        }
        if (!z11) {
        }
        if (!z14) {
        }
        this.f11181v.c(-1, new UC(c1255tD, i12, b2));
        if (!z14) {
        }
        if (z12) {
        }
        if (c1255tD2.f14250m == c1255tD.f14250m) {
        }
        if (c1255tD2.h() != c1255tD.h()) {
        }
        if (!c1255tD2.f14251n.equals(c1255tD.f14251n)) {
        }
        c0309Jb = this.f11155O;
        BD bd2 = this.f11176q;
        C0309Jb c0309Jb32 = this.f11173n;
        int i262 = AbstractC1230sp.f14158a;
        p12 = bd2.p1();
        e13 = bd2.e1();
        if (e13.o()) {
        }
        z15 = false;
        e14 = bd2.e1();
        if (!e14.o()) {
        }
        e15 = bd2.e1();
        if (e15.o()) {
        }
        z17 = false;
        e16 = bd2.e1();
        if (!e16.o()) {
        }
        z19 = false;
        e17 = bd2.e1();
        if (e17.o()) {
        }
        z20 = false;
        o5 = bd2.e1().o();
        M.f fVar222 = new M.f(4);
        rVar = c0309Jb32.f8902a;
        while (i16 < rVar.f13914a.size()) {
        }
        if (!p12) {
        }
        if (!z18) {
        }
        z21 = false;
        if (z21) {
        }
        if (!z16) {
        }
        z22 = false;
        if (z22) {
        }
        if (!o5) {
        }
        z23 = false;
        if (z23) {
        }
        if (!z17) {
        }
        z24 = false;
        if (z24) {
        }
        if (!o5) {
        }
        z25 = false;
        if (z25) {
        }
        if (!p12) {
        }
        if (!z18) {
        }
        z26 = false;
        if (z26) {
        }
        if (!z18) {
        }
        z27 = false;
        if (z27) {
        }
        c0309Jb2 = new C0309Jb(fVar222.e());
        this.f11155O = c0309Jb2;
        if (!c0309Jb2.equals(c0309Jb)) {
        }
        this.f11181v.b();
    }

    public final void v1() {
        IllegalStateException illegalStateException;
        this.f11174o.a();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f11142B;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            Locale locale = Locale.US;
            String str = "Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread";
            if (!this.f11164X) {
                if (this.f11165Y) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                AbstractC0821jb.A(str, illegalStateException);
                this.f11165Y = true;
                return;
            }
            throw new IllegalStateException(str);
        }
    }

    public final void w() {
        v1();
        JC jc = this.f11147G;
        z1();
        jc.a();
        s1(null);
        int i6 = AbstractC1355vi.f15019a;
        Iu iu = Iu.f8795o;
        long j6 = this.f11168b0.f14254q;
        AbstractC1191ru.m(iu);
    }

    public final long w1() {
        v1();
        return AbstractC1230sp.x(l1(this.f11168b0));
    }

    public final long x1() {
        v1();
        if (!A1()) {
            AbstractC0519ce e12 = e1();
            if (e12.o()) {
                return -9223372036854775807L;
            }
            return AbstractC1230sp.x(e12.e(W0(), (C0353Qd) this.f15282k, 0L).f9847j);
        }
        C1255tD c1255tD = this.f11168b0;
        C1389wF c1389wF = c1255tD.f14241b;
        Object obj = c1389wF.f15144a;
        AbstractC0519ce abstractC0519ce = c1255tD.f14240a;
        C0292Gd c0292Gd = this.f11183x;
        abstractC0519ce.n(obj, c0292Gd);
        return AbstractC1230sp.x(c0292Gd.a(c1389wF.f15145b, c1389wF.f15146c));
    }

    public final void y1(boolean z5) {
        int i6;
        v1();
        c();
        this.f11147G.a();
        int i7 = 1;
        if (z5) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        if (z5 && i6 != 1) {
            i7 = 2;
        }
        t1(i6, i7, z5);
    }

    public final boolean z1() {
        v1();
        return this.f11168b0.f14249l;
    }
}

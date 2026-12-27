package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class JF implements InterfaceC1345vF, H {

    /* renamed from: V, reason: collision with root package name */
    public static final Map f8863V;

    /* renamed from: W, reason: collision with root package name */
    public static final A0 f8864W;

    /* renamed from: A, reason: collision with root package name */
    public IF[] f8865A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8866B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f8867C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f8868D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f8869E;

    /* renamed from: F, reason: collision with root package name */
    public C0431ad f8870F;

    /* renamed from: G, reason: collision with root package name */
    public V f8871G;

    /* renamed from: H, reason: collision with root package name */
    public long f8872H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f8873I;

    /* renamed from: J, reason: collision with root package name */
    public int f8874J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f8875K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f8876L;

    /* renamed from: M, reason: collision with root package name */
    public int f8877M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f8878N;

    /* renamed from: O, reason: collision with root package name */
    public long f8879O;

    /* renamed from: P, reason: collision with root package name */
    public long f8880P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f8881Q;

    /* renamed from: R, reason: collision with root package name */
    public int f8882R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f8883S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f8884T;

    /* renamed from: U, reason: collision with root package name */
    public final Im f8885U;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f8886k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0447at f8887l;

    /* renamed from: m, reason: collision with root package name */
    public final C1110q f8888m;

    /* renamed from: n, reason: collision with root package name */
    public final C1064oy f8889n;

    /* renamed from: o, reason: collision with root package name */
    public final LF f8890o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8891p;

    /* renamed from: q, reason: collision with root package name */
    public final long f8892q;

    /* renamed from: s, reason: collision with root package name */
    public final Bt f8894s;

    /* renamed from: w, reason: collision with root package name */
    public final Handler f8898w;

    /* renamed from: x, reason: collision with root package name */
    public InterfaceC1301uF f8899x;

    /* renamed from: y, reason: collision with root package name */
    public G0 f8900y;

    /* renamed from: z, reason: collision with root package name */
    public OF[] f8901z;

    /* renamed from: r, reason: collision with root package name */
    public final Qq f8893r = new Qq(1);

    /* renamed from: t, reason: collision with root package name */
    public final C0585e0 f8895t = new C0585e0(3);

    /* renamed from: u, reason: collision with root package name */
    public final EF f8896u = new EF(this, 1);

    /* renamed from: v, reason: collision with root package name */
    public final EF f8897v = new EF(this, 2);

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f8863V = Collections.unmodifiableMap(hashMap);
        S s4 = new S();
        s4.f10043a = "icy";
        s4.b("application/x-icy");
        f8864W = new A0(s4);
    }

    public JF(Uri uri, InterfaceC0447at interfaceC0447at, Bt bt, C1110q c1110q, C0620es c0620es, C1064oy c1064oy, LF lf, Im im, int i6, long j6) {
        this.f8886k = uri;
        this.f8887l = interfaceC0447at;
        this.f8888m = c1110q;
        this.f8889n = c1064oy;
        this.f8890o = lf;
        this.f8885U = im;
        this.f8891p = i6;
        this.f8894s = bt;
        this.f8892q = j6;
        Looper myLooper = Looper.myLooper();
        K.w(myLooper);
        this.f8898w = new Handler(myLooper, null);
        this.f8865A = new IF[0];
        this.f8901z = new OF[0];
        this.f8880P = -9223372036854775807L;
        this.f8874J = 1;
    }

    public final boolean A() {
        return this.f8880P != -9223372036854775807L;
    }

    public final boolean B() {
        return this.f8876L || A();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long a(long j6) {
        boolean r5;
        v();
        boolean[] zArr = (boolean[]) this.f8870F.f11333m;
        boolean z5 = true;
        if (true != this.f8871G.g()) {
            j6 = 0;
        }
        this.f8876L = false;
        this.f8879O = j6;
        if (A()) {
            this.f8880P = j6;
            return j6;
        }
        if (this.f8874J != 7) {
            int length = this.f8901z.length;
            for (int i6 = 0; i6 < length; i6++) {
                OF of = this.f8901z[i6];
                if (this.f8869E) {
                    int i7 = of.f9596o;
                    synchronized (of) {
                        of.k();
                        int i8 = of.f9596o;
                        if (i7 >= i8 && i7 <= of.f9595n + i8) {
                            of.f9599r = Long.MIN_VALUE;
                            of.f9598q = i7 - i8;
                            r5 = true;
                        }
                        r5 = false;
                    }
                } else {
                    r5 = of.r(j6, false);
                }
                if (r5 || (!zArr[i6] && this.f8868D)) {
                }
            }
            return j6;
        }
        this.f8881Q = false;
        this.f8880P = j6;
        this.f8883S = false;
        Qq qq = this.f8893r;
        if (((HandlerC1302uG) qq.f9901m) == null) {
            z5 = false;
        }
        if (z5) {
            for (OF of2 : this.f8901z) {
                of2.n();
            }
            HandlerC1302uG handlerC1302uG = (HandlerC1302uG) this.f8893r.f9901m;
            K.w(handlerC1302uG);
            handlerC1302uG.a(false);
            return j6;
        }
        qq.f9902n = null;
        for (OF of3 : this.f8901z) {
            of3.o(false);
        }
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void c() {
        int i6;
        IOException iOException;
        if (this.f8874J == 7) {
            i6 = 6;
        } else {
            i6 = 3;
        }
        Qq qq = this.f8893r;
        IOException iOException2 = (IOException) qq.f9902n;
        if (iOException2 == null) {
            HandlerC1302uG handlerC1302uG = (HandlerC1302uG) qq.f9901m;
            if (handlerC1302uG != null && (iOException = handlerC1302uG.f14778m) != null && handlerC1302uG.f14779n > i6) {
                throw iOException;
            }
            if (this.f8883S && !this.f8867C) {
                throw C1303ua.a(null, "Loading finished before preparation is complete.");
            }
            return;
        }
        throw iOException2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final VF d() {
        v();
        return (VF) this.f8870F.f11332l;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        long j6;
        boolean z5;
        v();
        if (this.f8883S || this.f8877M == 0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.f8880P;
        }
        if (this.f8868D) {
            int length = this.f8901z.length;
            j6 = Long.MAX_VALUE;
            for (int i6 = 0; i6 < length; i6++) {
                C0431ad c0431ad = this.f8870F;
                if (((boolean[]) c0431ad.f11333m)[i6] && ((boolean[]) c0431ad.f11334n)[i6]) {
                    OF of = this.f8901z[i6];
                    synchronized (of) {
                        z5 = of.f9602u;
                    }
                    if (!z5) {
                        j6 = Math.min(j6, this.f8901z[i6].l());
                    }
                }
            }
        } else {
            j6 = Long.MAX_VALUE;
        }
        if (j6 == Long.MAX_VALUE) {
            j6 = s(false);
        }
        if (j6 == Long.MIN_VALUE) {
            return this.f8879O;
        }
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        return e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.nF, java.lang.Object] */
    public final void g(GF gf, boolean z5) {
        Uri uri = gf.f8318b.f7572l;
        this.f8889n.m(new Object(), new C1257tF(-1, null, AbstractC1230sp.x(gf.f8323i), AbstractC1230sp.x(this.f8872H)));
        if (!z5) {
            for (OF of : this.f8901z) {
                of.o(false);
            }
            if (this.f8877M > 0) {
                InterfaceC1301uF interfaceC1301uF = this.f8899x;
                interfaceC1301uF.getClass();
                interfaceC1301uF.g(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void h(long j6) {
        long j7;
        long j8;
        int i6;
        int i7;
        if (!this.f8869E) {
            v();
            if (!A()) {
                boolean[] zArr = (boolean[]) this.f8870F.f11334n;
                int length = this.f8901z.length;
                int i8 = 0;
                while (i8 < length) {
                    OF of = this.f8901z[i8];
                    boolean z5 = zArr[i8];
                    MF mf = of.f9584a;
                    synchronized (of) {
                        try {
                            int i9 = of.f9595n;
                            if (i9 != 0) {
                                long[] jArr = of.f9593l;
                                int i10 = of.f9597p;
                                if (j6 >= jArr[i10]) {
                                    if (z5 && (i7 = of.f9598q) != i9) {
                                        i6 = i7 + 1;
                                    } else {
                                        i6 = i9;
                                    }
                                    j7 = j6;
                                    int g = of.g(i10, i6, j7, false);
                                    if (g != -1) {
                                        j8 = of.i(g);
                                    }
                                    j8 = -1;
                                }
                            }
                            j7 = j6;
                            j8 = -1;
                        } finally {
                        }
                    }
                    mf.a(j8);
                    i8++;
                    j6 = j7;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.nF, java.lang.Object] */
    public final void i(GF gf) {
        V v5;
        long j6;
        if (this.f8872H == -9223372036854775807L && (v5 = this.f8871G) != null) {
            boolean g = v5.g();
            long s4 = s(true);
            if (s4 == Long.MIN_VALUE) {
                j6 = 0;
            } else {
                j6 = s4 + 10000;
            }
            this.f8872H = j6;
            this.f8890o.s(j6, g, this.f8873I);
        }
        Uri uri = gf.f8318b.f7572l;
        this.f8889n.n(new Object(), new C1257tF(-1, null, AbstractC1230sp.x(gf.f8323i), AbstractC1230sp.x(this.f8872H)));
        this.f8883S = true;
        InterfaceC1301uF interfaceC1301uF = this.f8899x;
        interfaceC1301uF.getClass();
        interfaceC1301uF.g(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long j() {
        if (this.f8876L) {
            if (this.f8883S || o() > this.f8882R) {
                this.f8876L = false;
                return this.f8879O;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (r2 == 0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e7  */
    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long k(InterfaceC0951mG[] interfaceC0951mGArr, boolean[] zArr, PF[] pfArr, boolean[] zArr2, long j6) {
        boolean[] zArr3;
        boolean z5;
        int i6;
        InterfaceC0951mG interfaceC0951mG;
        boolean z6;
        boolean z7;
        v();
        C0431ad c0431ad = this.f8870F;
        VF vf = (VF) c0431ad.f11332l;
        int i7 = this.f8877M;
        int i8 = 0;
        while (true) {
            int length = interfaceC0951mGArr.length;
            zArr3 = (boolean[]) c0431ad.f11334n;
            if (i8 >= length) {
                break;
            }
            PF pf = pfArr[i8];
            if (pf != null && (interfaceC0951mGArr[i8] == null || !zArr[i8])) {
                int i9 = ((HF) pf).f8564a;
                K.W(zArr3[i9]);
                this.f8877M--;
                zArr3[i9] = false;
                pfArr[i8] = null;
            }
            i8++;
        }
        if (!this.f8869E) {
            if (!this.f8875K) {
                if (j6 == 0) {
                    j6 = 0;
                }
                z5 = true;
            }
            for (i6 = 0; i6 < interfaceC0951mGArr.length; i6++) {
                if (pfArr[i6] == null && (interfaceC0951mG = interfaceC0951mGArr[i6]) != null) {
                    if (interfaceC0951mG.f() == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    K.W(z6);
                    if (interfaceC0951mG.b(0) == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    K.W(z7);
                    int indexOf = vf.f10613b.indexOf(interfaceC0951mG.a());
                    if (indexOf < 0) {
                        indexOf = -1;
                    }
                    K.W(!zArr3[indexOf]);
                    this.f8877M++;
                    zArr3[indexOf] = true;
                    pfArr[i6] = new HF(this, indexOf);
                    zArr2[i6] = true;
                    if (!z5) {
                        OF of = this.f8901z[indexOf];
                        if (of.f9596o + of.f9598q != 0 && !of.r(j6, true)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                }
            }
            if (this.f8877M != 0) {
                this.f8881Q = false;
                this.f8876L = false;
                Qq qq = this.f8893r;
                if (((HandlerC1302uG) qq.f9901m) != null) {
                    for (OF of2 : this.f8901z) {
                        of2.n();
                    }
                    HandlerC1302uG handlerC1302uG = (HandlerC1302uG) qq.f9901m;
                    K.w(handlerC1302uG);
                    handlerC1302uG.a(false);
                } else {
                    for (OF of3 : this.f8901z) {
                        of3.o(false);
                    }
                }
            } else if (z5) {
                j6 = a(j6);
                for (int i10 = 0; i10 < pfArr.length; i10++) {
                    if (pfArr[i10] != null) {
                        zArr2[i10] = true;
                    }
                }
            }
            this.f8875K = true;
            return j6;
        }
        z5 = false;
        while (i6 < interfaceC0951mGArr.length) {
        }
        if (this.f8877M != 0) {
        }
        this.f8875K = true;
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        if (!this.f8883S) {
            Qq qq = this.f8893r;
            if (((IOException) qq.f9902n) == null && !this.f8881Q) {
                if (!this.f8867C || this.f8877M != 0) {
                    boolean c6 = this.f8895t.c();
                    if (((HandlerC1302uG) qq.f9901m) != null) {
                        return c6;
                    }
                    z();
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void m(InterfaceC1301uF interfaceC1301uF, long j6) {
        this.f8899x = interfaceC1301uF;
        this.f8895t.c();
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long n(long j6, AD ad) {
        boolean z5;
        v();
        if (!this.f8871G.g()) {
            return 0L;
        }
        U d6 = this.f8871G.d(j6);
        W w5 = d6.f10361a;
        long j7 = ad.f7171a;
        long j8 = ad.f7172b;
        if (j7 == 0) {
            if (j8 == 0) {
                return j6;
            }
            j7 = 0;
        }
        long j9 = w5.f10749a;
        int i6 = AbstractC1230sp.f14158a;
        long j10 = j6 - j7;
        long j11 = j6 + j8;
        long j12 = j6 ^ j11;
        long j13 = j8 ^ j11;
        if (((j7 ^ j6) & (j6 ^ j10)) < 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((j12 & j13) < 0) {
            j11 = Long.MAX_VALUE;
        }
        boolean z6 = true;
        if (j10 <= j9 && j9 <= j11) {
            z5 = true;
        } else {
            z5 = false;
        }
        long j14 = d6.f10362b.f10749a;
        if (j10 > j14 || j14 > j11) {
            z6 = false;
        }
        if (z5 && z6) {
            if (Math.abs(j9 - j6) <= Math.abs(j14 - j6)) {
                return j9;
            }
        } else {
            if (!z5) {
                if (z6) {
                    return j14;
                }
                return j10;
            }
            return j9;
        }
    }

    public final int o() {
        int i6 = 0;
        for (OF of : this.f8901z) {
            i6 += of.f9596o + of.f9595n;
        }
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        boolean z5;
        if (((HandlerC1302uG) this.f8893r.f9901m) != null) {
            C0585e0 c0585e0 = this.f8895t;
            synchronized (c0585e0) {
                z5 = c0585e0.f11932l;
            }
            if (z5) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.H
    public final void q() {
        this.f8866B = true;
        this.f8898w.post(this.f8896u);
    }

    @Override // com.google.android.gms.internal.ads.H
    public final InterfaceC0455b0 r(int i6, int i7) {
        return u(new IF(i6, false));
    }

    public final long s(boolean z5) {
        int i6 = 0;
        long j6 = Long.MIN_VALUE;
        while (true) {
            OF[] ofArr = this.f8901z;
            if (i6 < ofArr.length) {
                if (!z5) {
                    C0431ad c0431ad = this.f8870F;
                    c0431ad.getClass();
                    if (!((boolean[]) c0431ad.f11334n)[i6]) {
                        i6++;
                    }
                }
                j6 = Math.max(j6, ofArr[i6].l());
                i6++;
            } else {
                return j6;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.H
    public final void t(V v5) {
        this.f8898w.post(new Ym(17, this, v5));
    }

    public final OF u(IF r5) {
        int length = this.f8901z.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (r5.equals(this.f8865A[i6])) {
                return this.f8901z[i6];
            }
        }
        OF of = new OF(this.f8885U, this.f8888m);
        of.e = this;
        int i7 = length + 1;
        IF[] ifArr = (IF[]) Arrays.copyOf(this.f8865A, i7);
        ifArr[length] = r5;
        int i8 = AbstractC1230sp.f14158a;
        this.f8865A = ifArr;
        OF[] ofArr = (OF[]) Arrays.copyOf(this.f8901z, i7);
        ofArr[length] = of;
        this.f8901z = ofArr;
        return of;
    }

    public final void v() {
        K.W(this.f8867C);
        this.f8870F.getClass();
        this.f8871G.getClass();
    }

    public final void w() {
        long j6;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        C1471y9 b2;
        int i7;
        A0 a02;
        if (!this.f8884T && !this.f8867C && this.f8866B && this.f8871G != null) {
            for (OF of : this.f8901z) {
                synchronized (of) {
                    if (of.f9604w) {
                        a02 = null;
                    } else {
                        a02 = of.f9605x;
                    }
                }
                if (a02 == null) {
                    return;
                }
            }
            this.f8895t.b();
            int length = this.f8901z.length;
            C1219se[] c1219seArr = new C1219se[length];
            boolean[] zArr = new boolean[length];
            int i8 = 0;
            while (true) {
                j6 = this.f8892q;
                if (i8 >= length) {
                    break;
                }
                A0 m5 = this.f8901z[i8].m();
                m5.getClass();
                String str = m5.f7130m;
                boolean equals = "audio".equals(AbstractC0734ha.h(str));
                if (equals || AbstractC0734ha.g(str)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zArr[i8] = z5;
                this.f8868D = z5 | this.f8868D;
                if (!"image".equals(AbstractC0734ha.h(str)) && !"application/x-image-uri".equals(str)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (j6 != -9223372036854775807L && length == 1 && z6) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f8869E = z7;
                G0 g02 = this.f8900y;
                if (g02 != null) {
                    if (equals || this.f8865A[i8].f8734b) {
                        C1471y9 c1471y9 = m5.f7128k;
                        if (c1471y9 == null) {
                            b2 = new C1471y9(-9223372036854775807L, g02);
                        } else {
                            b2 = c1471y9.b(g02);
                        }
                        S s4 = new S(m5);
                        s4.f10050j = b2;
                        m5 = new A0(s4);
                    }
                    if (equals && m5.g == -1 && m5.f7125h == -1 && (i7 = g02.f8238k) != -1) {
                        S s5 = new S(m5);
                        s5.g = i7;
                        m5 = new A0(s5);
                    }
                }
                this.f8888m.getClass();
                if (m5.f7133p != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                S s6 = new S(m5);
                s6.f10042F = i6;
                c1219seArr[i8] = new C1219se(Integer.toString(i8), new A0(s6));
                i8++;
            }
            this.f8870F = new C0431ad(new VF(c1219seArr), zArr);
            if (this.f8869E && this.f8872H == -9223372036854775807L) {
                this.f8872H = j6;
                this.f8871G = new FF(this, this.f8871G);
            }
            this.f8890o.s(this.f8872H, this.f8871G.g(), this.f8873I);
            this.f8867C = true;
            InterfaceC1301uF interfaceC1301uF = this.f8899x;
            interfaceC1301uF.getClass();
            interfaceC1301uF.i(this);
        }
    }

    public final void x(int i6) {
        v();
        C0431ad c0431ad = this.f8870F;
        boolean[] zArr = (boolean[]) c0431ad.f11335o;
        if (!zArr[i6]) {
            A0 a02 = ((VF) c0431ad.f11332l).a(i6).f14107d[0];
            this.f8889n.l(new C1257tF(AbstractC0734ha.b(a02.f7130m), a02, AbstractC1230sp.x(this.f8879O), -9223372036854775807L));
            zArr[i6] = true;
        }
    }

    public final void y(int i6) {
        v();
        boolean[] zArr = (boolean[]) this.f8870F.f11333m;
        if (this.f8881Q && zArr[i6] && !this.f8901z[i6].q(false)) {
            this.f8880P = 0L;
            this.f8881Q = false;
            this.f8876L = true;
            this.f8879O = 0L;
            this.f8882R = 0;
            for (OF of : this.f8901z) {
                of.o(false);
            }
            InterfaceC1301uF interfaceC1301uF = this.f8899x;
            interfaceC1301uF.getClass();
            interfaceC1301uF.g(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.nF, java.lang.Object] */
    public final void z() {
        GF gf = new GF(this, this.f8886k, this.f8887l, this.f8894s, this, this.f8895t);
        boolean z5 = false;
        if (this.f8867C) {
            K.W(A());
            long j6 = this.f8872H;
            if (j6 != -9223372036854775807L && this.f8880P > j6) {
                this.f8883S = true;
                this.f8880P = -9223372036854775807L;
                return;
            }
            V v5 = this.f8871G;
            v5.getClass();
            W w5 = v5.d(this.f8880P).f10361a;
            long j7 = this.f8880P;
            gf.f8321f.f8804k = w5.f10750b;
            gf.f8323i = j7;
            gf.f8322h = true;
            gf.f8326l = false;
            for (OF of : this.f8901z) {
                of.f9599r = this.f8880P;
            }
            this.f8880P = -9223372036854775807L;
        }
        this.f8882R = o();
        Qq qq = this.f8893r;
        qq.getClass();
        Looper myLooper = Looper.myLooper();
        K.w(myLooper);
        qq.f9902n = null;
        HandlerC1302uG handlerC1302uG = new HandlerC1302uG(qq, myLooper, gf, this, SystemClock.elapsedRealtime());
        if (((HandlerC1302uG) qq.f9901m) == null) {
            z5 = true;
        }
        K.W(z5);
        qq.f9901m = handlerC1302uG;
        handlerC1302uG.f14778m = null;
        ((ExecutorService) qq.f9900l).execute(handlerC1302uG);
        Uri uri = gf.f8324j.f15463a;
        this.f8889n.q(new Object(), new C1257tF(-1, null, AbstractC1230sp.x(gf.f8323i), AbstractC1230sp.x(this.f8872H)));
    }
}

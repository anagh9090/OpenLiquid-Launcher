package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.fF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0644fF implements InterfaceC1345vF, InterfaceC1301uF {

    /* renamed from: k, reason: collision with root package name */
    public final C1082pF f12112k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC1301uF f12113l;

    /* renamed from: m, reason: collision with root package name */
    public C0600eF[] f12114m = new C0600eF[0];

    /* renamed from: n, reason: collision with root package name */
    public long f12115n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f12116o;

    public C0644fF(C1082pF c1082pF, long j6) {
        this.f12112k = c1082pF;
        this.f12116o = j6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r0 > r8) goto L17;
     */
    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j6) {
        this.f12115n = -9223372036854775807L;
        boolean z5 = false;
        for (C0600eF c0600eF : this.f12114m) {
            if (c0600eF != null) {
                c0600eF.f12003b = false;
            }
        }
        long a6 = this.f12112k.a(j6);
        if (a6 != j6) {
            if (a6 >= 0) {
                long j7 = this.f12116o;
                if (j7 != Long.MIN_VALUE) {
                }
            }
            K.W(z5);
            return a6;
        }
        z5 = true;
        K.W(z5);
        return a6;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
        this.f12112k.b(j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void c() {
        this.f12112k.c();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final VF d() {
        return this.f12112k.d();
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        long e = this.f12112k.e();
        if (e != Long.MIN_VALUE) {
            long j6 = this.f12116o;
            if (j6 == Long.MIN_VALUE || e < j6) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        long f6 = this.f12112k.f();
        if (f6 != Long.MIN_VALUE) {
            long j6 = this.f12116o;
            if (j6 == Long.MIN_VALUE || f6 < j6) {
                return f6;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final /* bridge */ /* synthetic */ void g(QF qf) {
        InterfaceC1301uF interfaceC1301uF = this.f12113l;
        interfaceC1301uF.getClass();
        interfaceC1301uF.g(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void h(long j6) {
        this.f12112k.h(j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final void i(InterfaceC1345vF interfaceC1345vF) {
        InterfaceC1301uF interfaceC1301uF = this.f12113l;
        interfaceC1301uF.getClass();
        interfaceC1301uF.i(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long j() {
        boolean z5;
        if (o()) {
            long j6 = this.f12115n;
            this.f12115n = -9223372036854775807L;
            long j7 = j();
            if (j7 != -9223372036854775807L) {
                return j7;
            }
            return j6;
        }
        long j8 = this.f12112k.j();
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z6 = false;
        if (j8 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        long j9 = this.f12116o;
        if (j9 == Long.MIN_VALUE || j8 <= j9) {
            z6 = true;
        }
        K.W(z6);
        return j8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r14 > r3) goto L24;
     */
    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long k(InterfaceC0951mG[] interfaceC0951mGArr, boolean[] zArr, PF[] pfArr, boolean[] zArr2, long j6) {
        long j7;
        int length = pfArr.length;
        this.f12114m = new C0600eF[length];
        PF[] pfArr2 = new PF[length];
        int i6 = 0;
        while (true) {
            PF pf = null;
            if (i6 >= pfArr.length) {
                break;
            }
            C0600eF[] c0600eFArr = this.f12114m;
            C0600eF c0600eF = (C0600eF) pfArr[i6];
            c0600eFArr[i6] = c0600eF;
            if (c0600eF != null) {
                pf = c0600eF.f12002a;
            }
            pfArr2[i6] = pf;
            i6++;
        }
        long k5 = this.f12112k.k(interfaceC0951mGArr, zArr, pfArr2, zArr2, j6);
        if (o() && j6 == 0) {
            j7 = 0;
        } else {
            j7 = j6;
        }
        this.f12115n = -9223372036854775807L;
        boolean z5 = true;
        if (k5 != j7) {
            if (k5 >= 0) {
                long j8 = this.f12116o;
                if (j8 != Long.MIN_VALUE) {
                }
            }
            z5 = false;
        }
        K.W(z5);
        for (int i7 = 0; i7 < pfArr.length; i7++) {
            PF pf2 = pfArr2[i7];
            if (pf2 == null) {
                this.f12114m[i7] = null;
            } else {
                C0600eF[] c0600eFArr2 = this.f12114m;
                C0600eF c0600eF2 = c0600eFArr2[i7];
                if (c0600eF2 == null || c0600eF2.f12002a != pf2) {
                    c0600eFArr2[i7] = new C0600eF(this, pf2);
                }
            }
            pfArr[i7] = this.f12114m[i7];
        }
        return k5;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        return this.f12112k.l(c0774iD);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void m(InterfaceC1301uF interfaceC1301uF, long j6) {
        this.f12113l = interfaceC1301uF;
        this.f12112k.m(this, j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long n(long j6, AD ad) {
        long j7;
        if (j6 == 0) {
            return 0L;
        }
        long max = Math.max(0L, Math.min(ad.f7171a, j6));
        long j8 = this.f12116o;
        if (j8 == Long.MIN_VALUE) {
            j7 = Long.MAX_VALUE;
        } else {
            j7 = j8 - j6;
        }
        long j9 = ad.f7172b;
        long max2 = Math.max(0L, Math.min(j9, j7));
        if (max != ad.f7171a || max2 != j9) {
            ad = new AD(max, max2);
        }
        return this.f12112k.n(j6, ad);
    }

    public final boolean o() {
        return this.f12115n != -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        return this.f12112k.p();
    }
}

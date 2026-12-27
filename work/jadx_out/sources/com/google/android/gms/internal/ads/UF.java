package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class UF implements InterfaceC1345vF, InterfaceC1301uF {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC1345vF f10409k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10410l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1301uF f10411m;

    public UF(InterfaceC1345vF interfaceC1345vF, long j6) {
        this.f10409k = interfaceC1345vF;
        this.f10410l = j6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long a(long j6) {
        InterfaceC1345vF interfaceC1345vF = this.f10409k;
        long j7 = this.f10410l;
        return interfaceC1345vF.a(j6 - j7) + j7;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
        this.f10409k.b(j6 - this.f10410l);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void c() {
        this.f10409k.c();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final VF d() {
        return this.f10409k.d();
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        long e = this.f10409k.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.f10410l;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        long f6 = this.f10409k.f();
        if (f6 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return f6 + this.f10410l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final /* bridge */ /* synthetic */ void g(QF qf) {
        InterfaceC1301uF interfaceC1301uF = this.f10411m;
        interfaceC1301uF.getClass();
        interfaceC1301uF.g(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void h(long j6) {
        this.f10409k.h(j6 - this.f10410l);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final void i(InterfaceC1345vF interfaceC1345vF) {
        InterfaceC1301uF interfaceC1301uF = this.f10411m;
        interfaceC1301uF.getClass();
        interfaceC1301uF.i(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long j() {
        long j6 = this.f10409k.j();
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j6 + this.f10410l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long k(InterfaceC0951mG[] interfaceC0951mGArr, boolean[] zArr, PF[] pfArr, boolean[] zArr2, long j6) {
        PF[] pfArr2 = new PF[pfArr.length];
        int i6 = 0;
        while (true) {
            PF pf = null;
            if (i6 >= pfArr.length) {
                break;
            }
            TF tf = (TF) pfArr[i6];
            if (tf != null) {
                pf = tf.f10299a;
            }
            pfArr2[i6] = pf;
            i6++;
        }
        long j7 = this.f10410l;
        long k5 = this.f10409k.k(interfaceC0951mGArr, zArr, pfArr2, zArr2, j6 - j7);
        for (int i7 = 0; i7 < pfArr.length; i7++) {
            PF pf2 = pfArr2[i7];
            if (pf2 == null) {
                pfArr[i7] = null;
            } else {
                PF pf3 = pfArr[i7];
                if (pf3 == null || ((TF) pf3).f10299a != pf2) {
                    pfArr[i7] = new TF(pf2, j7);
                }
            }
        }
        return k5 + j7;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.hD] */
    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        ?? obj = new Object();
        obj.f12355b = c0774iD.f12467b;
        obj.f12356c = c0774iD.f12468c;
        obj.f12354a = c0774iD.f12466a - this.f10410l;
        return this.f10409k.l(new C0774iD(obj));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void m(InterfaceC1301uF interfaceC1301uF, long j6) {
        this.f10411m = interfaceC1301uF;
        this.f10409k.m(this, j6 - this.f10410l);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long n(long j6, AD ad) {
        InterfaceC1345vF interfaceC1345vF = this.f10409k;
        long j7 = this.f10410l;
        return interfaceC1345vF.n(j6 - j7, ad) + j7;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        return this.f10409k.p();
    }
}

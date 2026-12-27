package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.pF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1082pF implements InterfaceC1345vF, InterfaceC1301uF {

    /* renamed from: k, reason: collision with root package name */
    public final C1389wF f13536k;

    /* renamed from: l, reason: collision with root package name */
    public final long f13537l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC0557dF f13538m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC1345vF f13539n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1301uF f13540o;

    /* renamed from: p, reason: collision with root package name */
    public long f13541p = -9223372036854775807L;

    /* renamed from: q, reason: collision with root package name */
    public final Im f13542q;

    public C1082pF(C1389wF c1389wF, Im im, long j6) {
        this.f13536k = c1389wF;
        this.f13542q = im;
        this.f13537l = j6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long a(long j6) {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.a(j6);
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        interfaceC1345vF.b(j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void c() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        if (interfaceC1345vF != null) {
            interfaceC1345vF.c();
            return;
        }
        AbstractC0557dF abstractC0557dF = this.f13538m;
        if (abstractC0557dF != null) {
            abstractC0557dF.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final VF d() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.d();
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.e();
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final /* bridge */ /* synthetic */ void g(QF qf) {
        InterfaceC1301uF interfaceC1301uF = this.f13540o;
        int i6 = AbstractC1230sp.f14158a;
        interfaceC1301uF.g(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void h(long j6) {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        interfaceC1345vF.h(j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final void i(InterfaceC1345vF interfaceC1345vF) {
        InterfaceC1301uF interfaceC1301uF = this.f13540o;
        int i6 = AbstractC1230sp.f14158a;
        interfaceC1301uF.i(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long j() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.j();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long k(InterfaceC0951mG[] interfaceC0951mGArr, boolean[] zArr, PF[] pfArr, boolean[] zArr2, long j6) {
        long j7;
        long j8 = this.f13541p;
        if (j8 != -9223372036854775807L && j6 == this.f13537l) {
            j7 = j8;
        } else {
            j7 = j6;
        }
        this.f13541p = -9223372036854775807L;
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.k(interfaceC0951mGArr, zArr, pfArr, zArr2, j7);
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        if (interfaceC1345vF != null && interfaceC1345vF.l(c0774iD)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void m(InterfaceC1301uF interfaceC1301uF, long j6) {
        this.f13540o = interfaceC1301uF;
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        if (interfaceC1345vF != null) {
            long j7 = this.f13541p;
            if (j7 == -9223372036854775807L) {
                j7 = this.f13537l;
            }
            interfaceC1345vF.m(this, j7);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long n(long j6, AD ad) {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        int i6 = AbstractC1230sp.f14158a;
        return interfaceC1345vF.n(j6, ad);
    }

    public final void o(C1389wF c1389wF) {
        long j6 = this.f13541p;
        if (j6 == -9223372036854775807L) {
            j6 = this.f13537l;
        }
        AbstractC0557dF abstractC0557dF = this.f13538m;
        abstractC0557dF.getClass();
        InterfaceC1345vF b2 = abstractC0557dF.b(c1389wF, this.f13542q, j6);
        this.f13539n = b2;
        if (this.f13540o != null) {
            b2.m(this, j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        InterfaceC1345vF interfaceC1345vF = this.f13539n;
        if (interfaceC1345vF != null && interfaceC1345vF.p()) {
            return true;
        }
        return false;
    }
}

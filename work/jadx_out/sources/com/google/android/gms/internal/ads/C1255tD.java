package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.tD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1255tD {

    /* renamed from: s, reason: collision with root package name */
    public static final C1389wF f14239s = new C1389wF(-1, new Object());

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0519ce f14240a;

    /* renamed from: b, reason: collision with root package name */
    public final C1389wF f14241b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14242c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14243d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final PC f14244f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final VF f14245h;

    /* renamed from: i, reason: collision with root package name */
    public final C1039oG f14246i;

    /* renamed from: j, reason: collision with root package name */
    public final List f14247j;

    /* renamed from: k, reason: collision with root package name */
    public final C1389wF f14248k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f14249l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14250m;

    /* renamed from: n, reason: collision with root package name */
    public final C0398Ya f14251n;

    /* renamed from: o, reason: collision with root package name */
    public volatile long f14252o;

    /* renamed from: p, reason: collision with root package name */
    public volatile long f14253p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f14254q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f14255r;

    public C1255tD(AbstractC0519ce abstractC0519ce, C1389wF c1389wF, long j6, long j7, int i6, PC pc, boolean z5, VF vf, C1039oG c1039oG, List list, C1389wF c1389wF2, boolean z6, int i7, C0398Ya c0398Ya, long j8, long j9, long j10, long j11) {
        this.f14240a = abstractC0519ce;
        this.f14241b = c1389wF;
        this.f14242c = j6;
        this.f14243d = j7;
        this.e = i6;
        this.f14244f = pc;
        this.g = z5;
        this.f14245h = vf;
        this.f14246i = c1039oG;
        this.f14247j = list;
        this.f14248k = c1389wF2;
        this.f14249l = z6;
        this.f14250m = i7;
        this.f14251n = c0398Ya;
        this.f14252o = j8;
        this.f14253p = j9;
        this.f14254q = j10;
        this.f14255r = j11;
    }

    public static C1255tD g(C1039oG c1039oG) {
        C1306ud c1306ud = AbstractC0519ce.f11622a;
        C1389wF c1389wF = f14239s;
        return new C1255tD(c1306ud, c1389wF, -9223372036854775807L, 0L, 1, null, false, VF.f10611d, c1039oG, Iu.f8795o, c1389wF, false, 0, C0398Ya.f11039d, 0L, 0L, 0L, 0L);
    }

    public final C1255tD a(C1389wF c1389wF) {
        return new C1255tD(this.f14240a, this.f14241b, this.f14242c, this.f14243d, this.e, this.f14244f, this.g, this.f14245h, this.f14246i, this.f14247j, c1389wF, this.f14249l, this.f14250m, this.f14251n, this.f14252o, this.f14253p, this.f14254q, this.f14255r);
    }

    public final C1255tD b(C1389wF c1389wF, long j6, long j7, long j8, long j9, VF vf, C1039oG c1039oG, List list) {
        C1389wF c1389wF2 = this.f14248k;
        boolean z5 = this.f14249l;
        int i6 = this.f14250m;
        C0398Ya c0398Ya = this.f14251n;
        long j10 = this.f14252o;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        return new C1255tD(this.f14240a, c1389wF, j7, j8, this.e, this.f14244f, this.g, vf, c1039oG, list, c1389wF2, z5, i6, c0398Ya, j10, j9, j6, elapsedRealtime);
    }

    public final C1255tD c(int i6, boolean z5) {
        return new C1255tD(this.f14240a, this.f14241b, this.f14242c, this.f14243d, this.e, this.f14244f, this.g, this.f14245h, this.f14246i, this.f14247j, this.f14248k, z5, i6, this.f14251n, this.f14252o, this.f14253p, this.f14254q, this.f14255r);
    }

    public final C1255tD d(PC pc) {
        return new C1255tD(this.f14240a, this.f14241b, this.f14242c, this.f14243d, this.e, pc, this.g, this.f14245h, this.f14246i, this.f14247j, this.f14248k, this.f14249l, this.f14250m, this.f14251n, this.f14252o, this.f14253p, this.f14254q, this.f14255r);
    }

    public final C1255tD e(int i6) {
        return new C1255tD(this.f14240a, this.f14241b, this.f14242c, this.f14243d, i6, this.f14244f, this.g, this.f14245h, this.f14246i, this.f14247j, this.f14248k, this.f14249l, this.f14250m, this.f14251n, this.f14252o, this.f14253p, this.f14254q, this.f14255r);
    }

    public final C1255tD f(AbstractC0519ce abstractC0519ce) {
        return new C1255tD(abstractC0519ce, this.f14241b, this.f14242c, this.f14243d, this.e, this.f14244f, this.g, this.f14245h, this.f14246i, this.f14247j, this.f14248k, this.f14249l, this.f14250m, this.f14251n, this.f14252o, this.f14253p, this.f14254q, this.f14255r);
    }

    public final boolean h() {
        return this.e == 3 && this.f14249l && this.f14250m == 0;
    }
}

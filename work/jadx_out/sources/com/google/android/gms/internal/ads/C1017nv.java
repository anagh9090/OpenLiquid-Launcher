package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.gms.internal.ads.nv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1017nv extends Ct {

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f13308l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f13309m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f13310n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f13311o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f13312p;

    public C1017nv(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(8);
        this.f13308l = atomicReferenceFieldUpdater;
        this.f13309m = atomicReferenceFieldUpdater2;
        this.f13310n = atomicReferenceFieldUpdater3;
        this.f13311o = atomicReferenceFieldUpdater4;
        this.f13312p = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void I(C1324uv c1324uv, C1324uv c1324uv2) {
        this.f13309m.lazySet(c1324uv, c1324uv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void M(C1324uv c1324uv, Thread thread) {
        this.f13308l.lazySet(c1324uv, thread);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean P(AbstractC1368vv abstractC1368vv, C0973mv c0973mv, C0973mv c0973mv2) {
        return At.l(this.f13311o, abstractC1368vv, c0973mv, c0973mv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean R(AbstractC1368vv abstractC1368vv, Object obj, Object obj2) {
        return At.l(this.f13312p, abstractC1368vv, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final boolean U(AbstractC1368vv abstractC1368vv, C1324uv c1324uv, C1324uv c1324uv2) {
        return At.l(this.f13310n, abstractC1368vv, c1324uv, c1324uv2);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C0973mv e(AbstractC1368vv abstractC1368vv) {
        return (C0973mv) this.f13311o.getAndSet(abstractC1368vv, C0973mv.f13176d);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final C1324uv x(AbstractC1368vv abstractC1368vv) {
        return (C1324uv) this.f13310n.getAndSet(abstractC1368vv, C1324uv.f14910c);
    }
}

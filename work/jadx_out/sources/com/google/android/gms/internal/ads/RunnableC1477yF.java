package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.yF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1477yF implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15532k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1064oy f15533l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f15534m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0994nF f15535n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1257tF f15536o;

    public /* synthetic */ RunnableC1477yF(C1064oy c1064oy, AF af, C0994nF c0994nF, C1257tF c1257tF, int i6) {
        this.f15532k = i6;
        this.f15533l = c1064oy;
        this.f15534m = af;
        this.f15535n = c0994nF;
        this.f15536o = c1257tF;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15532k) {
            case 0:
                this.f15534m.g(0, (C1389wF) this.f15533l.f13483k, this.f15535n, this.f15536o);
                return;
            case 1:
                this.f15534m.d(0, (C1389wF) this.f15533l.f13483k, this.f15535n, this.f15536o);
                return;
            default:
                this.f15534m.a(0, (C1389wF) this.f15533l.f13483k, this.f15535n, this.f15536o);
                return;
        }
    }
}

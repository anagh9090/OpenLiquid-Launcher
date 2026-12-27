package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.qD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1124qD implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13798k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1064oy f13799l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Pair f13800m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0994nF f13801n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1257tF f13802o;

    public /* synthetic */ RunnableC1124qD(C1064oy c1064oy, Pair pair, C0994nF c0994nF, C1257tF c1257tF, int i6) {
        this.f13798k = i6;
        this.f13799l = c1064oy;
        this.f13800m = pair;
        this.f13801n = c0994nF;
        this.f13802o = c1257tF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13798k) {
            case 0:
                HD hd = (HD) ((P2.m) this.f13799l.f13484l).f2471i;
                Pair pair = this.f13800m;
                hd.a(((Integer) pair.first).intValue(), (C1389wF) pair.second, this.f13801n, this.f13802o);
                return;
            case 1:
                HD hd2 = (HD) ((P2.m) this.f13799l.f13484l).f2471i;
                Pair pair2 = this.f13800m;
                hd2.g(((Integer) pair2.first).intValue(), (C1389wF) pair2.second, this.f13801n, this.f13802o);
                return;
            default:
                HD hd3 = (HD) ((P2.m) this.f13799l.f13484l).f2471i;
                Pair pair3 = this.f13800m;
                hd3.d(((Integer) pair3.first).intValue(), (C1389wF) pair3.second, this.f13801n, this.f13802o);
                return;
        }
    }
}

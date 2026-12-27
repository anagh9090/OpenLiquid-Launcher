package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.pD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1080pD implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13526k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0994nF f13527l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1257tF f13528m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ IOException f13529n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f13530o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13531p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f13532q;

    public /* synthetic */ RunnableC1080pD(Object obj, Object obj2, C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5, int i6) {
        this.f13526k = i6;
        this.f13531p = obj;
        this.f13532q = obj2;
        this.f13527l = c0994nF;
        this.f13528m = c1257tF;
        this.f13529n = iOException;
        this.f13530o = z5;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13526k) {
            case 0:
                HD hd = (HD) ((P2.m) ((C1064oy) this.f13531p).f13484l).f2471i;
                Pair pair = (Pair) this.f13532q;
                hd.f(((Integer) pair.first).intValue(), (C1389wF) pair.second, this.f13527l, this.f13528m, this.f13529n, this.f13530o);
                return;
            default:
                this.f13532q.f(0, (C1389wF) ((C1064oy) this.f13531p).f13483k, this.f13527l, this.f13528m, this.f13529n, this.f13530o);
                return;
        }
    }
}

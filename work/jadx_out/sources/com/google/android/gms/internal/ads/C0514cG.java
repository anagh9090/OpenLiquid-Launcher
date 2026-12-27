package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.cG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0514cG implements Comparable {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11617k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f11618l;

    public C0514cG(A0 a02, int i6) {
        this.f11617k = 1 == (a02.e & 1);
        this.f11618l = Ct.t(i6, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0514cG c0514cG = (C0514cG) obj;
        return AbstractC0884ku.f12852a.d(this.f11618l, c0514cG.f11618l).d(this.f11617k, c0514cG.f11617k).a();
    }
}

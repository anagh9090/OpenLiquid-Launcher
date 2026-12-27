package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.lG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0907lG {

    /* renamed from: a, reason: collision with root package name */
    public final C1219se f12925a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12926b;

    public C0907lG(C1219se c1219se, int[] iArr) {
        if (iArr.length == 0) {
            AbstractC0821jb.s("Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f12925a = c1219se;
        this.f12926b = iArr;
    }
}

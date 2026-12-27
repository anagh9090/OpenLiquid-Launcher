package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.qA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1121qA extends Wu {

    /* renamed from: l, reason: collision with root package name */
    public int f13787l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13788m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AbstractC1296uA f13789n;

    public C1121qA(AbstractC1296uA abstractC1296uA) {
        super(1);
        this.f13789n = abstractC1296uA;
        this.f13787l = 0;
        this.f13788m = abstractC1296uA.h();
    }

    @Override // com.google.android.gms.internal.ads.Wu
    public final byte a() {
        int i6 = this.f13787l;
        if (i6 < this.f13788m) {
            this.f13787l = i6 + 1;
            return this.f13789n.e(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13787l < this.f13788m;
    }
}

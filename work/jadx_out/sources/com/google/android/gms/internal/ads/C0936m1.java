package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.m1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0936m1 extends AbstractC1024o1 {

    /* renamed from: c, reason: collision with root package name */
    public final long f13060c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f13061d;
    public final ArrayList e;

    public C0936m1(int i6, long j6) {
        super(i6, 0);
        this.f13060c = j6;
        this.f13061d = new ArrayList();
        this.e = new ArrayList();
    }

    public final C0936m1 j(int i6) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0936m1 c0936m1 = (C0936m1) arrayList.get(i7);
            if (c0936m1.f13330b == i6) {
                return c0936m1;
            }
        }
        return null;
    }

    public final C0980n1 k(int i6) {
        ArrayList arrayList = this.f13061d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0980n1 c0980n1 = (C0980n1) arrayList.get(i7);
            if (c0980n1.f13330b == i6) {
                return c0980n1;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final String toString() {
        ArrayList arrayList = this.f13061d;
        return AbstractC1024o1.i(this.f13330b) + " leaves: " + Arrays.toString(arrayList.toArray()) + " containers: " + Arrays.toString(this.e.toArray());
    }
}

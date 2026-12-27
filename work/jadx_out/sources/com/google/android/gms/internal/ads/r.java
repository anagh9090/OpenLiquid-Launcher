package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f13914a;

    public final int a(int i6) {
        SparseBooleanArray sparseBooleanArray = this.f13914a;
        K.m(i6, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        int i6 = AbstractC1230sp.f14158a;
        SparseBooleanArray sparseBooleanArray = this.f13914a;
        if (i6 < 24) {
            if (sparseBooleanArray.size() != rVar.f13914a.size()) {
                return false;
            }
            for (int i7 = 0; i7 < sparseBooleanArray.size(); i7++) {
                if (a(i7) != rVar.a(i7)) {
                    return false;
                }
            }
            return true;
        }
        return sparseBooleanArray.equals(rVar.f13914a);
    }

    public final int hashCode() {
        int i6 = AbstractC1230sp.f14158a;
        SparseBooleanArray sparseBooleanArray = this.f13914a;
        if (i6 < 24) {
            int size = sparseBooleanArray.size();
            for (int i7 = 0; i7 < sparseBooleanArray.size(); i7++) {
                size = (size * 31) + a(i7);
            }
            return size;
        }
        return sparseBooleanArray.hashCode();
    }
}

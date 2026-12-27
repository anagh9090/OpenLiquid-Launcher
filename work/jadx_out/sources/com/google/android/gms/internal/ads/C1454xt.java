package com.google.android.gms.internal.ads;

import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.xt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1454xt implements Et {

    /* renamed from: k, reason: collision with root package name */
    public final char f15461k;

    public C1454xt(char c6) {
        this.f15461k = c6;
    }

    @Override // com.google.android.gms.internal.ads.Et
    public final boolean k(Object obj) {
        if (((Character) obj).charValue() == this.f15461k) {
            return true;
        }
        return false;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i6 = this.f15461k;
        for (int i7 = 0; i7 < 4; i7++) {
            cArr[5 - i7] = "0123456789ABCDEF".charAt(i6 & 15);
            i6 >>= 4;
        }
        return AbstractC1854a.o("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }
}

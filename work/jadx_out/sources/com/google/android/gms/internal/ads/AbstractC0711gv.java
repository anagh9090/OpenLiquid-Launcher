package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.gv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0711gv {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f12310a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i6 = 0; i6 < 10; i6++) {
            bArr[i6 + 48] = (byte) i6;
        }
        for (int i7 = 0; i7 < 26; i7++) {
            byte b2 = (byte) (i7 + 10);
            bArr[i7 + 65] = b2;
            bArr[i7 + 97] = b2;
        }
        f12310a = bArr;
    }
}

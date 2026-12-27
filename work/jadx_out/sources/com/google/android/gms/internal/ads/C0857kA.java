package com.google.android.gms.internal.ads;

import java.util.Arrays;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.kA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0857kA {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12761a;

    public C0857kA(int i6, byte[] bArr) {
        byte[] bArr2 = new byte[i6];
        this.f12761a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i6);
    }

    public static C0857kA a(byte[] bArr) {
        if (bArr != null) {
            return new C0857kA(bArr.length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final byte[] b() {
        byte[] bArr = this.f12761a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0857kA)) {
            return false;
        }
        return Arrays.equals(((C0857kA) obj).f12761a, this.f12761a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12761a);
    }

    public final String toString() {
        byte[] bArr = this.f12761a;
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b2 : bArr) {
            sb.append("0123456789abcdef".charAt((b2 & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b2 & 15));
        }
        return AbstractC1854a.o("Bytes(", sb.toString(), ")");
    }
}

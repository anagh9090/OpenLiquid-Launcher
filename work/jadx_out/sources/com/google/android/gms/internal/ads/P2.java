package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class P2 {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f9683f = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f9684a;

    /* renamed from: b, reason: collision with root package name */
    public int f9685b;

    /* renamed from: c, reason: collision with root package name */
    public int f9686c;

    /* renamed from: d, reason: collision with root package name */
    public int f9687d;
    public byte[] e;

    public final void a(byte[] bArr, int i6, int i7) {
        if (!this.f9684a) {
            return;
        }
        int i8 = i7 - i6;
        byte[] bArr2 = this.e;
        int length = bArr2.length;
        int i9 = this.f9686c + i8;
        if (length < i9) {
            this.e = Arrays.copyOf(bArr2, i9 + i9);
        }
        System.arraycopy(bArr, i6, this.e, this.f9686c, i8);
        this.f9686c += i8;
    }
}

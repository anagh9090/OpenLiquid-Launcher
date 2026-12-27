package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class N2 {
    public static final byte[] e = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f9414a;

    /* renamed from: b, reason: collision with root package name */
    public int f9415b;

    /* renamed from: c, reason: collision with root package name */
    public int f9416c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f9417d;

    public final void a(byte[] bArr, int i6, int i7) {
        if (!this.f9414a) {
            return;
        }
        int i8 = i7 - i6;
        byte[] bArr2 = this.f9417d;
        int length = bArr2.length;
        int i9 = this.f9415b + i8;
        if (length < i9) {
            this.f9417d = Arrays.copyOf(bArr2, i9 + i9);
        }
        System.arraycopy(bArr, i6, this.f9417d, this.f9415b, i8);
        this.f9415b += i8;
    }
}

package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.tA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1252tA extends OutputStream {

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f14225p = new byte[0];

    /* renamed from: m, reason: collision with root package name */
    public int f14228m;

    /* renamed from: o, reason: collision with root package name */
    public int f14230o;

    /* renamed from: k, reason: collision with root package name */
    public final int f14226k = 128;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f14227l = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public byte[] f14229n = new byte[128];

    public final synchronized AbstractC1296uA a() {
        try {
            int i6 = this.f14230o;
            byte[] bArr = this.f14229n;
            if (i6 < bArr.length) {
                if (i6 > 0) {
                    this.f14227l.add(new C1208sA(Arrays.copyOf(bArr, i6)));
                }
            } else {
                this.f14227l.add(new C1208sA(this.f14229n));
                this.f14229n = f14225p;
            }
            this.f14228m += this.f14230o;
            this.f14230o = 0;
        } catch (Throwable th) {
            throw th;
        }
        return AbstractC1296uA.r(this.f14227l);
    }

    public final void c(int i6) {
        this.f14227l.add(new C1208sA(this.f14229n));
        int length = this.f14228m + this.f14229n.length;
        this.f14228m = length;
        this.f14229n = new byte[Math.max(this.f14226k, Math.max(i6, length >>> 1))];
        this.f14230o = 0;
    }

    public final String toString() {
        int i6;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i6 = this.f14228m + this.f14230o;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i6));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i6) {
        try {
            if (this.f14230o == this.f14229n.length) {
                c(1);
            }
            byte[] bArr = this.f14229n;
            int i7 = this.f14230o;
            this.f14230o = i7 + 1;
            bArr[i7] = (byte) i6;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = this.f14229n;
        int length = bArr2.length;
        int i8 = this.f14230o;
        int i9 = length - i8;
        if (i7 <= i9) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f14230o += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i9);
        int i10 = i7 - i9;
        c(i10);
        System.arraycopy(bArr, i6 + i9, this.f14229n, 0, i10);
        this.f14230o = i10;
    }
}

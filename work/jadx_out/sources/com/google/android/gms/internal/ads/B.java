package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class B implements G {

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0447at f7255l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7256m;

    /* renamed from: n, reason: collision with root package name */
    public long f7257n;

    /* renamed from: p, reason: collision with root package name */
    public int f7259p;

    /* renamed from: q, reason: collision with root package name */
    public int f7260q;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f7258o = new byte[65536];

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f7254k = new byte[4096];

    static {
        G7.a("media3.extractor");
    }

    public B(InterfaceC0447at interfaceC0447at, long j6, long j7) {
        this.f7255l = interfaceC0447at;
        this.f7257n = j6;
        this.f7256m = j7;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final void A(byte[] bArr, int i6, int i7) {
        C(bArr, i6, i7, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public final void B(byte[] bArr, int i6, int i7) {
        D(bArr, i6, i7, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public final boolean C(byte[] bArr, int i6, int i7, boolean z5) {
        int min;
        int i8 = this.f7260q;
        if (i8 == 0) {
            min = 0;
        } else {
            min = Math.min(i8, i7);
            System.arraycopy(this.f7258o, 0, bArr, i6, min);
            m(min);
        }
        int i9 = min;
        while (i9 < i7 && i9 != -1) {
            i9 = k(bArr, i6, i7, i9, z5);
        }
        if (i9 != -1) {
            this.f7257n += i9;
        }
        if (i9 == -1) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final boolean D(byte[] bArr, int i6, int i7, boolean z5) {
        if (!g(i7, z5)) {
            return false;
        }
        System.arraycopy(this.f7258o, this.f7259p - i7, bArr, i6, i7);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final long a() {
        return this.f7257n + this.f7259p;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final long c() {
        return this.f7257n;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        B b2;
        int i8 = this.f7260q;
        int i9 = 0;
        if (i8 != 0) {
            int min = Math.min(i8, i7);
            System.arraycopy(this.f7258o, 0, bArr, i6, min);
            m(min);
            i9 = min;
        }
        if (i9 == 0) {
            b2 = this;
            i9 = b2.k(bArr, i6, i7, 0, true);
        } else {
            b2 = this;
        }
        if (i9 != -1) {
            b2.f7257n += i9;
        }
        return i9;
    }

    public final boolean g(int i6, boolean z5) {
        l(i6);
        int i7 = this.f7260q - this.f7259p;
        while (i7 < i6) {
            int i8 = i6;
            boolean z6 = z5;
            i7 = k(this.f7258o, this.f7259p, i8, i7, z6);
            if (i7 == -1) {
                return false;
            }
            this.f7260q = this.f7259p + i7;
            i6 = i8;
            z5 = z6;
        }
        this.f7259p += i6;
        return true;
    }

    public final void h(int i6) {
        int min = Math.min(this.f7260q, i6);
        m(min);
        int i7 = min;
        while (i7 < i6 && i7 != -1) {
            i7 = k(this.f7254k, -i7, Math.min(i6, i7 + 4096), i7, false);
        }
        if (i7 != -1) {
            this.f7257n += i7;
        }
    }

    @Override // com.google.android.gms.internal.ads.G
    public final void i() {
        this.f7259p = 0;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final long j() {
        return this.f7256m;
    }

    public final int k(byte[] bArr, int i6, int i7, int i8, boolean z5) {
        if (!Thread.interrupted()) {
            int e = this.f7255l.e(bArr, i6 + i8, i7 - i8);
            if (e == -1) {
                if (i8 == 0 && z5) {
                    return -1;
                }
                throw new EOFException();
            }
            return i8 + e;
        }
        throw new InterruptedIOException();
    }

    public final void l(int i6) {
        int i7 = this.f7259p + i6;
        int length = this.f7258o.length;
        if (i7 > length) {
            this.f7258o = Arrays.copyOf(this.f7258o, Math.max(65536 + i7, Math.min(length + length, i7 + 524288)));
        }
    }

    public final void m(int i6) {
        byte[] bArr;
        int i7 = this.f7260q - i6;
        this.f7260q = i7;
        this.f7259p = 0;
        byte[] bArr2 = this.f7258o;
        if (i7 < bArr2.length - 524288) {
            bArr = new byte[65536 + i7];
        } else {
            bArr = bArr2;
        }
        System.arraycopy(bArr2, i6, bArr, 0, i7);
        this.f7258o = bArr;
    }

    @Override // com.google.android.gms.internal.ads.G
    public final void y(int i6) {
        g(i6, false);
    }

    @Override // com.google.android.gms.internal.ads.G
    public final void z(int i6) {
        h(i6);
    }
}

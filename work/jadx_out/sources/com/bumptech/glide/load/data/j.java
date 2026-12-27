package com.bumptech.glide.load.data;

import com.google.android.gms.internal.ads.Up;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class j extends FilterInputStream {

    /* renamed from: m, reason: collision with root package name */
    public static final byte[] f6832m = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: n, reason: collision with root package name */
    public static final int f6833n = 31;

    /* renamed from: k, reason: collision with root package name */
    public final byte f6834k;

    /* renamed from: l, reason: collision with root package name */
    public int f6835l;

    public j(InputStream inputStream, int i6) {
        super(inputStream);
        if (i6 >= -1 && i6 <= 8) {
            this.f6834k = (byte) i6;
            return;
        }
        throw new IllegalArgumentException(Up.j(i6, "Cannot add invalid orientation: "));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read;
        int i6;
        int i7 = this.f6835l;
        if (i7 < 2 || i7 > (i6 = f6833n)) {
            read = super.read();
        } else if (i7 == i6) {
            read = this.f6834k;
        } else {
            read = f6832m[i7 - 2] & 255;
        }
        if (read != -1) {
            this.f6835l++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j6) {
        long skip = super.skip(j6);
        if (skip > 0) {
            this.f6835l = (int) (this.f6835l + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9 = this.f6835l;
        int i10 = f6833n;
        if (i9 > i10) {
            i8 = super.read(bArr, i6, i7);
        } else if (i9 == i10) {
            bArr[i6] = this.f6834k;
            i8 = 1;
        } else if (i9 < 2) {
            i8 = super.read(bArr, i6, 2 - i9);
        } else {
            int min = Math.min(i10 - i9, i7);
            System.arraycopy(f6832m, this.f6835l - 2, bArr, i6, min);
            i8 = min;
        }
        if (i8 > 0) {
            this.f6835l += i8;
        }
        return i8;
    }
}

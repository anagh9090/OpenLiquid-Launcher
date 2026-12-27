package com.google.android.gms.internal.ads;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class Q3 extends FilterInputStream {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9820k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f9821l;

    /* renamed from: m, reason: collision with root package name */
    public long f9822m;

    public Q3(BufferedInputStream bufferedInputStream, long j6) {
        super(bufferedInputStream);
        this.f9821l = j6;
    }

    private final synchronized void a(int i6) {
        ((FilterInputStream) this).in.mark(i6);
        this.f9822m = this.f9821l;
    }

    private final synchronized void c() {
        if (((FilterInputStream) this).in.markSupported()) {
            if (this.f9822m != -1) {
                ((FilterInputStream) this).in.reset();
                this.f9821l = this.f9822m;
            } else {
                throw new IOException("Mark not set");
            }
        } else {
            throw new IOException("Mark not supported");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        switch (this.f9820k) {
            case 1:
                return (int) Math.min(((FilterInputStream) this).in.available(), this.f9821l);
            default:
                return super.available();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i6) {
        switch (this.f9820k) {
            case 1:
                a(i6);
                return;
            default:
                super.mark(i6);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        switch (this.f9820k) {
            case 0:
                int read = super.read();
                if (read != -1) {
                    this.f9822m++;
                }
                return read;
            default:
                if (this.f9821l == 0) {
                    return -1;
                }
                int read2 = ((FilterInputStream) this).in.read();
                if (read2 != -1) {
                    this.f9821l--;
                }
                return read2;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        switch (this.f9820k) {
            case 1:
                c();
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) {
        switch (this.f9820k) {
            case 1:
                long skip = ((FilterInputStream) this).in.skip(Math.min(j6, this.f9821l));
                this.f9821l -= skip;
                return skip;
            default:
                return super.skip(j6);
        }
    }

    public Q3(InputStream inputStream, long j6) {
        super(inputStream);
        this.f9822m = -1L;
        inputStream.getClass();
        Ct.Q("limit must be non-negative", j6 >= 0);
        this.f9821l = j6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        switch (this.f9820k) {
            case 0:
                int read = super.read(bArr, i6, i7);
                if (read != -1) {
                    this.f9822m += read;
                }
                return read;
            default:
                long j6 = this.f9821l;
                if (j6 == 0) {
                    return -1;
                }
                int read2 = ((FilterInputStream) this).in.read(bArr, i6, (int) Math.min(i7, j6));
                if (read2 != -1) {
                    this.f9821l -= read2;
                }
                return read2;
        }
    }
}

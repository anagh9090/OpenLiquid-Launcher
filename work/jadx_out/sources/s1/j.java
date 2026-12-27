package s1;

import java.io.FilterInputStream;

/* loaded from: classes.dex */
public final class j extends FilterInputStream {

    /* renamed from: k, reason: collision with root package name */
    public int f23989k;

    public j(e eVar) {
        super(eVar);
        this.f23989k = Integer.MIN_VALUE;
    }

    public final long a(long j6) {
        int i6 = this.f23989k;
        if (i6 == 0) {
            return -1L;
        }
        if (i6 != Integer.MIN_VALUE && j6 > i6) {
            return i6;
        }
        return j6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i6 = this.f23989k;
        if (i6 == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i6, super.available());
    }

    public final void c(long j6) {
        int i6 = this.f23989k;
        if (i6 != Integer.MIN_VALUE && j6 != -1) {
            this.f23989k = (int) (i6 - j6);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i6) {
        super.mark(i6);
        this.f23989k = i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (a(1L) == -1) {
            return -1;
        }
        int read = super.read();
        c(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.f23989k = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j6) {
        long a6 = a(j6);
        if (a6 == -1) {
            return 0L;
        }
        long skip = super.skip(a6);
        c(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        int a6 = (int) a(i7);
        if (a6 == -1) {
            return -1;
        }
        int read = super.read(bArr, i6, a6);
        c(read);
        return read;
    }
}

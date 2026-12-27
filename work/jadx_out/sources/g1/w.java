package g1;

import a1.C0156f;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class w extends FilterInputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public volatile byte[] f21482k;

    /* renamed from: l, reason: collision with root package name */
    public int f21483l;

    /* renamed from: m, reason: collision with root package name */
    public int f21484m;

    /* renamed from: n, reason: collision with root package name */
    public int f21485n;

    /* renamed from: o, reason: collision with root package name */
    public int f21486o;

    /* renamed from: p, reason: collision with root package name */
    public final C0156f f21487p;

    public w(InputStream inputStream, C0156f c0156f) {
        super(inputStream);
        this.f21485n = -1;
        this.f21487p = c0156f;
        this.f21482k = (byte[]) c0156f.d(65536, byte[].class);
    }

    public static void g() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) {
        int i6 = this.f21485n;
        if (i6 != -1) {
            int i7 = this.f21486o - i6;
            int i8 = this.f21484m;
            if (i7 < i8) {
                if (i6 == 0 && i8 > bArr.length && this.f21483l == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i8) {
                        i8 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f21487p.d(i8, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f21482k = bArr2;
                    this.f21487p.h(bArr);
                    bArr = bArr2;
                } else if (i6 > 0) {
                    System.arraycopy(bArr, i6, bArr, 0, bArr.length - i6);
                }
                int i9 = this.f21486o - this.f21485n;
                this.f21486o = i9;
                this.f21485n = 0;
                this.f21483l = 0;
                int read = inputStream.read(bArr, i9, bArr.length - i9);
                int i10 = this.f21486o;
                if (read > 0) {
                    i10 += read;
                }
                this.f21483l = i10;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f21485n = -1;
            this.f21486o = 0;
            this.f21483l = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f21482k != null && inputStream != null) {
        } else {
            g();
            throw null;
        }
        return (this.f21483l - this.f21486o) + inputStream.available();
    }

    public final synchronized void c() {
        if (this.f21482k != null) {
            this.f21487p.h(this.f21482k);
            this.f21482k = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f21482k != null) {
            this.f21487p.h(this.f21482k);
            this.f21482k = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i6) {
        this.f21484m = Math.max(this.f21484m, i6);
        this.f21485n = this.f21486o;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f21482k;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f21486o >= this.f21483l && a(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f21482k && (bArr = this.f21482k) == null) {
                g();
                throw null;
            }
            int i6 = this.f21483l;
            int i7 = this.f21486o;
            if (i6 - i7 <= 0) {
                return -1;
            }
            this.f21486o = i7 + 1;
            return bArr[i7] & 255;
        }
        g();
        throw null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f21482k != null) {
            int i6 = this.f21485n;
            if (-1 != i6) {
                this.f21486o = i6;
            } else {
                throw new IOException("Mark has been invalidated, pos: " + this.f21486o + " markLimit: " + this.f21484m);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j6) {
        if (j6 < 1) {
            return 0L;
        }
        byte[] bArr = this.f21482k;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i6 = this.f21483l;
                int i7 = this.f21486o;
                if (i6 - i7 >= j6) {
                    this.f21486o = (int) (i7 + j6);
                    return j6;
                }
                long j7 = i6 - i7;
                this.f21486o = i6;
                if (this.f21485n != -1 && j6 <= this.f21484m) {
                    if (a(inputStream, bArr) == -1) {
                        return j7;
                    }
                    int i8 = this.f21483l;
                    int i9 = this.f21486o;
                    if (i8 - i9 >= j6 - j7) {
                        this.f21486o = (int) ((i9 + j6) - j7);
                        return j6;
                    }
                    long j8 = (j7 + i8) - i9;
                    this.f21486o = i8;
                    return j8;
                }
                long skip = inputStream.skip(j6 - j7);
                if (skip > 0) {
                    this.f21485n = -1;
                }
                return j7 + skip;
            }
            g();
            throw null;
        }
        g();
        throw null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        byte[] bArr2 = this.f21482k;
        if (bArr2 == null) {
            g();
            throw null;
        }
        if (i7 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i10 = this.f21486o;
            int i11 = this.f21483l;
            if (i10 < i11) {
                int i12 = i11 - i10;
                if (i12 >= i7) {
                    i12 = i7;
                }
                System.arraycopy(bArr2, i10, bArr, i6, i12);
                this.f21486o += i12;
                if (i12 == i7 || inputStream.available() == 0) {
                    return i12;
                }
                i6 += i12;
                i8 = i7 - i12;
            } else {
                i8 = i7;
            }
            while (true) {
                if (this.f21485n == -1 && i8 >= bArr2.length) {
                    i9 = inputStream.read(bArr, i6, i8);
                    if (i9 == -1) {
                        return i8 != i7 ? i7 - i8 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i8 != i7 ? i7 - i8 : -1;
                    }
                    if (bArr2 != this.f21482k && (bArr2 = this.f21482k) == null) {
                        g();
                        throw null;
                    }
                    int i13 = this.f21483l;
                    int i14 = this.f21486o;
                    i9 = i13 - i14;
                    if (i9 >= i8) {
                        i9 = i8;
                    }
                    System.arraycopy(bArr2, i14, bArr, i6, i9);
                    this.f21486o += i9;
                }
                i8 -= i9;
                if (i8 == 0) {
                    return i7;
                }
                if (inputStream.available() == 0) {
                    return i7 - i8;
                }
                i6 += i9;
            }
        } else {
            g();
            throw null;
        }
    }
}

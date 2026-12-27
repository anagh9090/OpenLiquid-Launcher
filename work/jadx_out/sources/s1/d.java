package s1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class d extends FilterInputStream {

    /* renamed from: k, reason: collision with root package name */
    public final long f23979k;

    /* renamed from: l, reason: collision with root package name */
    public int f23980l;

    public d(InputStream inputStream, long j6) {
        super(inputStream);
        this.f23979k = j6;
    }

    public final void a(int i6) {
        if (i6 >= 0) {
            this.f23980l += i6;
            return;
        }
        long j6 = this.f23980l;
        long j7 = this.f23979k;
        if (j7 - j6 <= 0) {
            return;
        }
        throw new IOException("Failed to read all expected data, expected: " + j7 + ", but read: " + this.f23980l);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f23979k - this.f23980l, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i6, int i7) {
        int read;
        read = super.read(bArr, i6, i7);
        a(read);
        return read;
    }
}

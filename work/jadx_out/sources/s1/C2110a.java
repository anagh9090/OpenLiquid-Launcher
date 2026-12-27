package s1;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: s1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2110a extends InputStream {

    /* renamed from: k, reason: collision with root package name */
    public final ByteBuffer f23975k;

    /* renamed from: l, reason: collision with root package name */
    public int f23976l = -1;

    public C2110a(ByteBuffer byteBuffer) {
        this.f23975k = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f23975k.remaining();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i6) {
        this.f23976l = this.f23975k.position();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f23975k;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        int i6 = this.f23976l;
        if (i6 != -1) {
            this.f23975k.position(i6);
        } else {
            throw new IOException("Cannot reset to unset mark position");
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j6) {
        ByteBuffer byteBuffer = this.f23975k;
        if (!byteBuffer.hasRemaining()) {
            return -1L;
        }
        long min = Math.min(j6, byteBuffer.remaining());
        byteBuffer.position((int) (byteBuffer.position() + min));
        return min;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        ByteBuffer byteBuffer = this.f23975k;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i7, byteBuffer.remaining());
        byteBuffer.get(bArr, i6, min);
        return min;
    }
}

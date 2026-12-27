package d5;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class d extends OutputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f21215k;

    public d(f fVar) {
        this.f21215k = fVar;
    }

    public final String toString() {
        return this.f21215k + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i6) {
        this.f21215k.O((byte) i6);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        this.f21215k.N(bArr, i6, i7);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }
}

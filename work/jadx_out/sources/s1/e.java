package s1;

import g1.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class e extends InputStream implements AutoCloseable {

    /* renamed from: m, reason: collision with root package name */
    public static final ArrayDeque f23981m;

    /* renamed from: k, reason: collision with root package name */
    public w f23982k;

    /* renamed from: l, reason: collision with root package name */
    public IOException f23983l;

    static {
        char[] cArr = m.f23994a;
        f23981m = new ArrayDeque(0);
    }

    public final void a() {
        this.f23983l = null;
        this.f23982k = null;
        ArrayDeque arrayDeque = f23981m;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f23982k.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23982k.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i6) {
        this.f23982k.mark(i6);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f23982k.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        try {
            return this.f23982k.read();
        } catch (IOException e) {
            this.f23983l = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f23982k.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j6) {
        try {
            return this.f23982k.skip(j6);
        } catch (IOException e) {
            this.f23983l = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try {
            return this.f23982k.read(bArr);
        } catch (IOException e) {
            this.f23983l = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        try {
            return this.f23982k.read(bArr, i6, i7);
        } catch (IOException e) {
            this.f23983l = e;
            throw e;
        }
    }
}

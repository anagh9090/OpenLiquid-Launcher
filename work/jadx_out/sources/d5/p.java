package d5;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class p implements g, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final f f21240k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final u f21241l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f21242m;

    /* JADX WARN: Type inference failed for: r0v0, types: [d5.f, java.lang.Object] */
    public p(u uVar) {
        this.f21241l = uVar;
    }

    public final g a() {
        if (!this.f21242m) {
            f fVar = this.f21240k;
            long y5 = fVar.y();
            if (y5 > 0) {
                this.f21241l.t(fVar, y5);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.u
    public final x b() {
        return this.f21241l.b();
    }

    public final g c(int i6) {
        if (!this.f21242m) {
            this.f21240k.O(i6);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u uVar = this.f21241l;
        if (!this.f21242m) {
            try {
                f fVar = this.f21240k;
                long j6 = fVar.f21220l;
                if (j6 > 0) {
                    uVar.t(fVar, j6);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                uVar.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f21242m = true;
            if (th == null) {
                return;
            }
            Charset charset = y.f21260a;
            throw th;
        }
    }

    @Override // d5.g
    public final f d() {
        return this.f21240k;
    }

    @Override // d5.g
    public final g e(i iVar) {
        if (!this.f21242m) {
            f fVar = this.f21240k;
            if (iVar != null) {
                iVar.m(fVar);
                a();
                return this;
            }
            throw new IllegalArgumentException("byteString == null");
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
        if (!this.f21242m) {
            f fVar = this.f21240k;
            long j6 = fVar.f21220l;
            u uVar = this.f21241l;
            if (j6 > 0) {
                uVar.t(fVar, j6);
            }
            uVar.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final g g(int i6) {
        if (!this.f21242m) {
            this.f21240k.R(i6);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f21242m;
    }

    @Override // d5.g
    public final g k(byte[] bArr) {
        if (!this.f21242m) {
            f fVar = this.f21240k;
            if (bArr != null) {
                fVar.N(bArr, 0, bArr.length);
                a();
                return this;
            }
            throw new IllegalArgumentException("source == null");
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.g
    public final g r(int i6, byte[] bArr) {
        if (!this.f21242m) {
            this.f21240k.N(bArr, 0, i6);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.g
    public final g s(String str) {
        if (!this.f21242m) {
            this.f21240k.S(str, 0, str.length());
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.u
    public final void t(f fVar, long j6) {
        if (!this.f21242m) {
            this.f21240k.t(fVar, j6);
            a();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return "buffer(" + this.f21241l + ")";
    }

    @Override // d5.g
    public final g u(long j6) {
        if (!this.f21242m) {
            this.f21240k.P(j6);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!this.f21242m) {
            int write = this.f21240k.write(byteBuffer);
            a();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}

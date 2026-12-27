package d5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class e extends InputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21216k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h f21217l;

    public /* synthetic */ e(h hVar, int i6) {
        this.f21216k = i6;
        this.f21217l = hVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f21216k) {
            case 0:
                return (int) Math.min(((f) this.f21217l).f21220l, 2147483647L);
            default:
                q qVar = (q) this.f21217l;
                if (!qVar.f21245m) {
                    return (int) Math.min(qVar.f21243k.f21220l, 2147483647L);
                }
                throw new IOException("closed");
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f21216k) {
            case 0:
                return;
            default:
                ((q) this.f21217l).close();
                return;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f21216k) {
            case 0:
                f fVar = (f) this.f21217l;
                if (fVar.f21220l > 0) {
                    return fVar.C() & 255;
                }
                return -1;
            default:
                q qVar = (q) this.f21217l;
                if (!qVar.f21245m) {
                    f fVar2 = qVar.f21243k;
                    if (fVar2.f21220l == 0 && qVar.f21244l.m(fVar2, 8192L) == -1) {
                        return -1;
                    }
                    return fVar2.C() & 255;
                }
                throw new IOException("closed");
        }
    }

    public final String toString() {
        switch (this.f21216k) {
            case 0:
                return ((f) this.f21217l) + ".inputStream()";
            default:
                return ((q) this.f21217l) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        switch (this.f21216k) {
            case 0:
                return ((f) this.f21217l).B(bArr, i6, i7);
            default:
                q qVar = (q) this.f21217l;
                if (!qVar.f21245m) {
                    y.a(bArr.length, i6, i7);
                    f fVar = qVar.f21243k;
                    if (fVar.f21220l == 0 && qVar.f21244l.m(fVar, 8192L) == -1) {
                        return -1;
                    }
                    return fVar.B(bArr, i6, i7);
                }
                throw new IOException("closed");
        }
    }

    private final void a() {
    }
}

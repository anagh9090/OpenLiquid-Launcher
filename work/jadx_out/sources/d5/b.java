package d5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class b implements v, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21208k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f21209l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f21210m;

    public b(x xVar, InputStream inputStream) {
        this.f21209l = xVar;
        this.f21210m = inputStream;
    }

    @Override // d5.v
    public final x b() {
        switch (this.f21208k) {
            case 0:
                return (W4.i) this.f21210m;
            default:
                return (x) this.f21209l;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f21208k) {
            case 0:
                W4.i iVar = (W4.i) this.f21210m;
                iVar.i();
                try {
                    try {
                        ((b) this.f21209l).close();
                        iVar.j(true);
                        return;
                    } catch (IOException e) {
                        if (!iVar.k()) {
                            throw e;
                        }
                        throw iVar.l(e);
                    }
                } catch (Throwable th) {
                    iVar.j(false);
                    throw th;
                }
            default:
                ((InputStream) this.f21210m).close();
                return;
        }
    }

    @Override // d5.v
    public final long m(f fVar, long j6) {
        switch (this.f21208k) {
            case 0:
                W4.i iVar = (W4.i) this.f21210m;
                iVar.i();
                try {
                    try {
                        long m5 = ((b) this.f21209l).m(fVar, 8192L);
                        iVar.j(true);
                        return m5;
                    } catch (Throwable th) {
                        iVar.j(false);
                        throw th;
                    }
                } catch (IOException e) {
                    if (!iVar.k()) {
                        throw e;
                    }
                    throw iVar.l(e);
                }
            default:
                try {
                    ((x) this.f21209l).f();
                    r M5 = fVar.M(1);
                    int read = ((InputStream) this.f21210m).read(M5.f21246a, M5.f21248c, (int) Math.min(8192L, 8192 - M5.f21248c));
                    if (read == -1) {
                        return -1L;
                    }
                    M5.f21248c += read;
                    long j7 = read;
                    fVar.f21220l += j7;
                    return j7;
                } catch (AssertionError e4) {
                    if (e4.getCause() != null && e4.getMessage() != null && e4.getMessage().contains("getsockname failed")) {
                        throw new IOException(e4);
                    }
                    throw e4;
                }
        }
    }

    public final String toString() {
        switch (this.f21208k) {
            case 0:
                return "AsyncTimeout.source(" + ((b) this.f21209l) + ")";
            default:
                return "source(" + ((InputStream) this.f21210m) + ")";
        }
    }

    public b(W4.i iVar, b bVar) {
        this.f21210m = iVar;
        this.f21209l = bVar;
    }
}

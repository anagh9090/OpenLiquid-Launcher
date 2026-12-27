package d5;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class a implements u, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21205k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W4.i f21206l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f21207m;

    public /* synthetic */ a(W4.i iVar, Object obj, int i6) {
        this.f21205k = i6;
        this.f21206l = iVar;
        this.f21207m = obj;
    }

    @Override // d5.u
    public final x b() {
        switch (this.f21205k) {
            case 0:
                return this.f21206l;
            default:
                return this.f21206l;
        }
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f21205k) {
            case 0:
                W4.i iVar = this.f21206l;
                iVar.i();
                try {
                    try {
                        ((a) this.f21207m).close();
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
                ((OutputStream) this.f21207m).close();
                return;
        }
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
        switch (this.f21205k) {
            case 0:
                W4.i iVar = this.f21206l;
                iVar.i();
                try {
                    try {
                        ((a) this.f21207m).flush();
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
                ((OutputStream) this.f21207m).flush();
                return;
        }
    }

    @Override // d5.u
    public final void t(f fVar, long j6) {
        switch (this.f21205k) {
            case 0:
                y.a(fVar.f21220l, 0L, j6);
                long j7 = j6;
                while (true) {
                    long j8 = 0;
                    if (j7 > 0) {
                        r rVar = fVar.f21219k;
                        while (true) {
                            if (j8 < 65536) {
                                j8 += rVar.f21248c - rVar.f21247b;
                                if (j8 >= j7) {
                                    j8 = j7;
                                } else {
                                    rVar = rVar.f21250f;
                                }
                            }
                        }
                        W4.i iVar = this.f21206l;
                        iVar.i();
                        try {
                            try {
                                ((a) this.f21207m).t(fVar, j8);
                                j7 -= j8;
                                iVar.j(true);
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
                    } else {
                        return;
                    }
                }
            default:
                y.a(fVar.f21220l, 0L, j6);
                while (j6 > 0) {
                    this.f21206l.f();
                    r rVar2 = fVar.f21219k;
                    int min = (int) Math.min(j6, rVar2.f21248c - rVar2.f21247b);
                    ((OutputStream) this.f21207m).write(rVar2.f21246a, rVar2.f21247b, min);
                    int i6 = rVar2.f21247b + min;
                    rVar2.f21247b = i6;
                    long j9 = min;
                    j6 -= j9;
                    fVar.f21220l -= j9;
                    if (i6 == rVar2.f21248c) {
                        fVar.f21219k = rVar2.a();
                        s.a(rVar2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f21205k) {
            case 0:
                return "AsyncTimeout.sink(" + ((a) this.f21207m) + ")";
            default:
                return "sink(" + ((OutputStream) this.f21207m) + ")";
        }
    }
}

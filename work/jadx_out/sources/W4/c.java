package W4;

import d5.v;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class c extends d5.j {

    /* renamed from: l, reason: collision with root package name */
    public final long f3945l;

    /* renamed from: m, reason: collision with root package name */
    public long f3946m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3947n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3948o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.constraints.trackers.h f3949p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.work.impl.constraints.trackers.h hVar, v vVar, long j6) {
        super(vVar);
        this.f3949p = hVar;
        this.f3945l = j6;
        if (j6 == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f3947n) {
            return iOException;
        }
        this.f3947n = true;
        return this.f3949p.e(true, false, iOException);
    }

    @Override // d5.j, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3948o) {
            return;
        }
        this.f3948o = true;
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // d5.v
    public final long m(d5.f fVar, long j6) {
        if (!this.f3948o) {
            try {
                long m5 = this.f21226k.m(fVar, 8192L);
                if (m5 == -1) {
                    a(null);
                    return -1L;
                }
                long j7 = this.f3946m + m5;
                long j8 = this.f3945l;
                if (j8 != -1 && j7 > j8) {
                    throw new ProtocolException("expected " + j8 + " bytes but received " + j7);
                }
                this.f3946m = j7;
                if (j7 == j8) {
                    a(null);
                }
                return m5;
            } catch (IOException e) {
                throw a(e);
            }
        }
        throw new IllegalStateException("closed");
    }
}

package W4;

import d5.u;
import d5.x;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class b implements u, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final u f3939k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3940l;

    /* renamed from: m, reason: collision with root package name */
    public final long f3941m;

    /* renamed from: n, reason: collision with root package name */
    public long f3942n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3943o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.constraints.trackers.h f3944p;

    public b(androidx.work.impl.constraints.trackers.h hVar, u uVar, long j6) {
        this.f3944p = hVar;
        if (uVar != null) {
            this.f3939k = uVar;
            this.f3941m = j6;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final void a() {
        this.f3939k.close();
    }

    @Override // d5.u
    public final x b() {
        return this.f3939k.b();
    }

    public final IOException c(IOException iOException) {
        if (this.f3940l) {
            return iOException;
        }
        this.f3940l = true;
        return this.f3944p.e(false, true, iOException);
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3943o) {
            return;
        }
        this.f3943o = true;
        long j6 = this.f3941m;
        if (j6 != -1 && this.f3942n != j6) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            a();
            c(null);
        } catch (IOException e) {
            throw c(e);
        }
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
        try {
            g();
        } catch (IOException e) {
            throw c(e);
        }
    }

    public final void g() {
        this.f3939k.flush();
    }

    @Override // d5.u
    public final void t(d5.f fVar, long j6) {
        if (!this.f3943o) {
            long j7 = this.f3941m;
            if (j7 != -1 && this.f3942n + j6 > j7) {
                throw new ProtocolException("expected " + j7 + " bytes but received " + (this.f3942n + j6));
            }
            try {
                this.f3939k.t(fVar, j6);
                this.f3942n += j6;
                return;
            } catch (IOException e) {
                throw c(e);
            }
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return b.class.getSimpleName() + "(" + this.f3939k.toString() + ")";
    }
}

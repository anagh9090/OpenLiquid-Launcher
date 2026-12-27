package Y4;

import d5.k;
import d5.u;
import d5.x;

/* loaded from: classes.dex */
public final class e implements u, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final k f4140k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4141l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f4142m;

    public e(g gVar) {
        this.f4142m = gVar;
        this.f4140k = new k(gVar.f4147d.f21241l.b());
    }

    @Override // d5.u
    public final x b() {
        return this.f4140k;
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4141l) {
            return;
        }
        this.f4141l = true;
        g gVar = this.f4142m;
        gVar.getClass();
        k kVar = this.f4140k;
        x xVar = kVar.e;
        kVar.e = x.f21256d;
        xVar.a();
        xVar.b();
        gVar.e = 3;
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
        if (this.f4141l) {
            return;
        }
        this.f4142m.f4147d.flush();
    }

    @Override // d5.u
    public final void t(d5.f fVar, long j6) {
        if (!this.f4141l) {
            long j7 = fVar.f21220l;
            byte[] bArr = U4.b.f3586a;
            if (j6 >= 0 && 0 <= j7 && j7 >= j6) {
                this.f4142m.f4147d.t(fVar, j6);
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalStateException("closed");
    }
}

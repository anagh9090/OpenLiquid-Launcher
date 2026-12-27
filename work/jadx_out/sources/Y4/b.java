package Y4;

import d5.k;
import d5.p;
import d5.u;
import d5.x;

/* loaded from: classes.dex */
public final class b implements u, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final k f4131k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4132l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f4133m;

    public b(g gVar) {
        this.f4133m = gVar;
        this.f4131k = new k(gVar.f4147d.f21241l.b());
    }

    @Override // d5.u
    public final x b() {
        return this.f4131k;
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f4132l) {
            return;
        }
        this.f4132l = true;
        this.f4133m.f4147d.s("0\r\n\r\n");
        g gVar = this.f4133m;
        k kVar = this.f4131k;
        gVar.getClass();
        x xVar = kVar.e;
        kVar.e = x.f21256d;
        xVar.a();
        xVar.b();
        this.f4133m.e = 3;
    }

    @Override // d5.u, java.io.Flushable
    public final synchronized void flush() {
        if (this.f4132l) {
            return;
        }
        this.f4133m.f4147d.flush();
    }

    @Override // d5.u
    public final void t(d5.f fVar, long j6) {
        if (!this.f4132l) {
            if (j6 == 0) {
                return;
            }
            g gVar = this.f4133m;
            p pVar = gVar.f4147d;
            if (!pVar.f21242m) {
                pVar.f21240k.Q(j6);
                pVar.a();
                p pVar2 = gVar.f4147d;
                pVar2.s("\r\n");
                pVar2.t(fVar, j6);
                pVar2.s("\r\n");
                return;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalStateException("closed");
    }
}

package r2;

import com.google.android.gms.ads.internal.util.G;
import h5.RunnableC1812p;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class i implements d, c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23889k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f23890l;

    /* renamed from: m, reason: collision with root package name */
    public Object f23891m;

    /* renamed from: n, reason: collision with root package name */
    public final Executor f23892n;

    public /* synthetic */ i(Executor executor, InterfaceC2092a interfaceC2092a, l lVar, int i6) {
        this.f23889k = i6;
        this.f23892n = executor;
        this.f23890l = interfaceC2092a;
        this.f23891m = lVar;
    }

    private final void c() {
        synchronized (this.f23890l) {
            this.f23891m = null;
        }
    }

    private final void d() {
        synchronized (this.f23890l) {
            this.f23891m = null;
        }
    }

    private final void e() {
        synchronized (this.f23890l) {
            this.f23891m = null;
        }
    }

    private final void g(l lVar) {
        if (lVar.f23898d) {
            synchronized (this.f23890l) {
                try {
                    if (((i) this.f23891m) == null) {
                        return;
                    }
                    j jVar = (j) this.f23892n;
                    G g = new G(14, this);
                    jVar.getClass();
                    g.run();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final void h(l lVar) {
        synchronized (this.f23890l) {
            try {
                if (((b) this.f23891m) == null) {
                    return;
                }
                this.f23892n.execute(new RunnableC1812p(this, lVar, 5, false));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void i(l lVar) {
        if (!lVar.f() && !lVar.f23898d) {
            synchronized (this.f23890l) {
                try {
                    if (((c) this.f23891m) == null) {
                        return;
                    }
                    this.f23892n.execute(new RunnableC1812p(this, lVar, 6, false));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // r2.c
    public void H(Exception exc) {
        ((l) this.f23891m).g(exc);
    }

    @Override // r2.d
    public void a(Object obj) {
        ((l) this.f23891m).h(obj);
    }

    public final void b() {
        switch (this.f23889k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                c();
                return;
            case 3:
                d();
                return;
            case 4:
                e();
                return;
            default:
                synchronized (this.f23890l) {
                    this.f23891m = null;
                }
                return;
        }
    }

    public final void f(l lVar) {
        switch (this.f23889k) {
            case 0:
                this.f23892n.execute(new RunnableC1812p(this, lVar, 3, false));
                return;
            case 1:
                ((T0.b) this.f23892n).execute(new RunnableC1812p(this, lVar, 4, false));
                return;
            case 2:
                g(lVar);
                return;
            case 3:
                h(lVar);
                return;
            case 4:
                i(lVar);
                return;
            default:
                if (lVar.f()) {
                    synchronized (this.f23890l) {
                        try {
                            if (((d) this.f23891m) != null) {
                                this.f23892n.execute(new RunnableC1812p(this, lVar, 7, false));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
        }
    }

    public i(Executor executor, b bVar) {
        this.f23889k = 3;
        this.f23890l = new Object();
        this.f23892n = executor;
        this.f23891m = bVar;
    }

    public i(Executor executor, c cVar) {
        this.f23889k = 4;
        this.f23890l = new Object();
        this.f23892n = executor;
        this.f23891m = cVar;
    }

    public i(Executor executor, d dVar) {
        this.f23889k = 5;
        this.f23890l = new Object();
        this.f23892n = executor;
        this.f23891m = dVar;
    }

    public i(j jVar, i iVar) {
        this.f23889k = 2;
        this.f23890l = new Object();
        this.f23892n = jVar;
        this.f23891m = iVar;
    }
}

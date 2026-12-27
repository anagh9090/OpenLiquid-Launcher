package W4;

import T4.A;
import T4.B;
import T4.C0131l;
import T4.x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final x f3988a;

    /* renamed from: b, reason: collision with root package name */
    public final f f3989b;

    /* renamed from: c, reason: collision with root package name */
    public final A f3990c;

    /* renamed from: d, reason: collision with root package name */
    public final C0131l f3991d;
    public final i e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3992f;
    public B g;

    /* renamed from: h, reason: collision with root package name */
    public d f3993h;

    /* renamed from: i, reason: collision with root package name */
    public e f3994i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.work.impl.constraints.trackers.h f3995j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3996k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3997l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3998m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3999n;

    public k(x xVar, A a6) {
        i iVar = new i(0, this);
        this.e = iVar;
        this.f3988a = xVar;
        C0131l c0131l = C0131l.f3435c;
        f5.h hVar = xVar.f3520z;
        c0131l.getClass();
        this.f3989b = (f) hVar.f21401l;
        this.f3990c = a6;
        xVar.f3510p.getClass();
        this.f3991d = C0131l.f3434b;
        long j6 = xVar.f3501E;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        iVar.g(j6);
    }

    public final void a() {
        androidx.work.impl.constraints.trackers.h hVar;
        e eVar;
        synchronized (this.f3989b) {
            this.f3998m = true;
            hVar = this.f3995j;
            d dVar = this.f3993h;
            if (dVar == null || (eVar = (e) dVar.f3957r) == null) {
                eVar = this.f3994i;
            }
        }
        if (hVar != null) {
            ((X4.b) hVar.f6661n).cancel();
        } else if (eVar != null) {
            U4.b.d(eVar.f3961d);
        }
    }

    public final void b() {
        synchronized (this.f3989b) {
            try {
                if (!this.f3999n) {
                    this.f3995j = null;
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final IOException c(androidx.work.impl.constraints.trackers.h hVar, boolean z5, boolean z6, IOException iOException) {
        boolean z7;
        synchronized (this.f3989b) {
            try {
                androidx.work.impl.constraints.trackers.h hVar2 = this.f3995j;
                if (hVar != hVar2) {
                    return iOException;
                }
                boolean z8 = true;
                if (z5) {
                    z7 = !this.f3996k;
                    this.f3996k = true;
                } else {
                    z7 = false;
                }
                if (z6) {
                    if (!this.f3997l) {
                        z7 = true;
                    }
                    this.f3997l = true;
                }
                if (this.f3996k && this.f3997l && z7) {
                    ((X4.b) hVar2.f6661n).h().f3968m++;
                    this.f3995j = null;
                } else {
                    z8 = false;
                }
                if (z8) {
                    return e(iOException, false);
                }
                return iOException;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        boolean z5;
        synchronized (this.f3989b) {
            z5 = this.f3998m;
        }
        return z5;
    }

    public final IOException e(IOException iOException, boolean z5) {
        e eVar;
        Socket socket;
        boolean z6;
        boolean z7;
        synchronized (this.f3989b) {
            if (z5) {
                try {
                    if (this.f3995j != null) {
                        throw new IllegalStateException("cannot release connection while it is in use");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eVar = this.f3994i;
            if (eVar != null && this.f3995j == null && (z5 || this.f3999n)) {
                socket = g();
            } else {
                socket = null;
            }
            if (this.f3994i != null) {
                eVar = null;
            }
            z6 = false;
            if (this.f3999n && this.f3995j == null) {
                z7 = true;
            } else {
                z7 = false;
            }
        }
        U4.b.d(socket);
        if (eVar != null) {
            this.f3991d.getClass();
        }
        if (z7) {
            if (iOException != null) {
                z6 = true;
            }
            if (this.e.k()) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
                if (iOException != null) {
                    interruptedIOException.initCause(iOException);
                }
                iOException = interruptedIOException;
            }
            if (z6) {
                this.f3991d.getClass();
                return iOException;
            }
            this.f3991d.getClass();
        }
        return iOException;
    }

    public final IOException f(IOException iOException) {
        synchronized (this.f3989b) {
            this.f3999n = true;
        }
        return e(iOException, false);
    }

    public final Socket g() {
        int size = this.f3994i.f3971p.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                if (((Reference) this.f3994i.f3971p.get(i6)).get() == this) {
                    break;
                }
                i6++;
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 != -1) {
            e eVar = this.f3994i;
            eVar.f3971p.remove(i6);
            this.f3994i = null;
            if (!eVar.f3971p.isEmpty()) {
                return null;
            }
            eVar.f3972q = System.nanoTime();
            f fVar = this.f3989b;
            fVar.getClass();
            if (!eVar.f3966k && fVar.f3973a != 0) {
                fVar.notifyAll();
                return null;
            }
            fVar.f3976d.remove(eVar);
            return eVar.e;
        }
        throw new IllegalStateException();
    }
}

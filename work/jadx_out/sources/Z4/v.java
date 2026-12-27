package Z4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public long f4492a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f4493b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4494c;

    /* renamed from: d, reason: collision with root package name */
    public final p f4495d;
    public final ArrayDeque e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4496f;
    public final u g;

    /* renamed from: h, reason: collision with root package name */
    public final t f4497h;

    /* renamed from: i, reason: collision with root package name */
    public final W4.i f4498i;

    /* renamed from: j, reason: collision with root package name */
    public final W4.i f4499j;

    /* renamed from: k, reason: collision with root package name */
    public int f4500k;

    /* renamed from: l, reason: collision with root package name */
    public IOException f4501l;

    public v(int i6, p pVar, boolean z5, boolean z6, T4.p pVar2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        int i7 = 1;
        this.f4498i = new W4.i(i7, this);
        this.f4499j = new W4.i(i7, this);
        if (pVar != null) {
            this.f4494c = i6;
            this.f4495d = pVar;
            this.f4493b = pVar.f4444B.h();
            u uVar = new u(this, pVar.f4443A.h());
            this.g = uVar;
            t tVar = new t(this);
            this.f4497h = tVar;
            uVar.f4490o = z6;
            tVar.f4484m = z5;
            if (pVar2 != null) {
                arrayDeque.add(pVar2);
            }
            if (g() && pVar2 != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            if (g() || pVar2 != null) {
                return;
            } else {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        }
        throw new NullPointerException("connection == null");
    }

    public final void a() {
        boolean z5;
        boolean h6;
        synchronized (this) {
            try {
                u uVar = this.g;
                if (!uVar.f4490o && uVar.f4489n) {
                    t tVar = this.f4497h;
                    if (!tVar.f4484m) {
                        if (tVar.f4483l) {
                        }
                    }
                    z5 = true;
                    h6 = h();
                }
                z5 = false;
                h6 = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5) {
            c(6, null);
        } else if (!h6) {
            this.f4495d.l(this.f4494c);
        }
    }

    public final void b() {
        t tVar = this.f4497h;
        if (!tVar.f4483l) {
            if (!tVar.f4484m) {
                if (this.f4500k != 0) {
                    IOException iOException = this.f4501l;
                    if (iOException != null) {
                        throw iOException;
                    }
                    throw new A(this.f4500k);
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void c(int i6, IOException iOException) {
        if (!d(i6, iOException)) {
            return;
        }
        this.f4495d.f4446D.y(this.f4494c, i6);
    }

    public final boolean d(int i6, IOException iOException) {
        synchronized (this) {
            try {
                if (this.f4500k != 0) {
                    return false;
                }
                if (this.g.f4490o && this.f4497h.f4484m) {
                    return false;
                }
                this.f4500k = i6;
                this.f4501l = iOException;
                notifyAll();
                this.f4495d.l(this.f4494c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i6) {
        if (!d(i6, null)) {
            return;
        }
        this.f4495d.A(this.f4494c, i6);
    }

    public final t f() {
        synchronized (this) {
            try {
                if (!this.f4496f && !g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f4497h;
    }

    public final boolean g() {
        boolean z5;
        if ((this.f4494c & 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f4495d.f4449k == z5) {
            return true;
        }
        return false;
    }

    public final synchronized boolean h() {
        try {
            if (this.f4500k != 0) {
                return false;
            }
            u uVar = this.g;
            if (!uVar.f4490o) {
                if (uVar.f4489n) {
                }
                return true;
            }
            t tVar = this.f4497h;
            if (tVar.f4484m || tVar.f4483l) {
                if (this.f4496f) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:3:0x0001, B:7:0x0009, B:9:0x001a, B:10:0x001e, B:11:0x0025, B:18:0x0011), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(T4.p pVar, boolean z5) {
        boolean h6;
        synchronized (this) {
            try {
                if (this.f4496f && z5) {
                    this.g.getClass();
                    if (z5) {
                        this.g.f4490o = true;
                    }
                    h6 = h();
                    notifyAll();
                }
                this.f4496f = true;
                this.e.add(pVar);
                if (z5) {
                }
                h6 = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!h6) {
            this.f4495d.l(this.f4494c);
        }
    }

    public final synchronized void j(int i6) {
        if (this.f4500k == 0) {
            this.f4500k = i6;
            notifyAll();
        }
    }

    public final void k() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}

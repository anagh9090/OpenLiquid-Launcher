package o1;

import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class g implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23304a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23305b;

    /* renamed from: c, reason: collision with root package name */
    public volatile f f23306c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f23307d;
    public int e = 3;

    /* renamed from: f, reason: collision with root package name */
    public int f23308f = 3;
    public boolean g;

    public g(Object obj, d dVar) {
        this.f23305b = obj;
        this.f23304a = dVar;
    }

    @Override // o1.d, o1.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f23305b) {
            try {
                if (!this.f23307d.a() && !this.f23306c.a()) {
                    z5 = false;
                }
                z5 = true;
            } finally {
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final boolean b(c cVar) {
        boolean z5;
        synchronized (this.f23305b) {
            try {
                ?? r12 = this.f23304a;
                if ((r12 != 0 && !r12.b(this)) || (!cVar.equals(this.f23306c) && this.e == 4)) {
                    z5 = false;
                }
                z5 = true;
            } finally {
            }
        }
        return z5;
    }

    @Override // o1.c
    public final boolean c() {
        boolean z5;
        synchronized (this.f23305b) {
            if (this.e == 3) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    @Override // o1.c
    public final void clear() {
        synchronized (this.f23305b) {
            this.g = false;
            this.e = 3;
            this.f23308f = 3;
            this.f23307d.clear();
            this.f23306c.clear();
        }
    }

    @Override // o1.c
    public final boolean d(c cVar) {
        if (cVar instanceof g) {
            g gVar = (g) cVar;
            if (this.f23306c == null) {
                if (gVar.f23306c != null) {
                    return false;
                }
            } else if (!this.f23306c.d(gVar.f23306c)) {
                return false;
            }
            if (this.f23307d == null) {
                if (gVar.f23307d == null) {
                    return true;
                }
                return false;
            }
            if (this.f23307d.d(gVar.f23307d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final d e() {
        d dVar;
        synchronized (this.f23305b) {
            try {
                ?? r12 = this.f23304a;
                if (r12 != 0) {
                    dVar = r12.e();
                } else {
                    dVar = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    @Override // o1.c
    public final void f() {
        synchronized (this.f23305b) {
            try {
                if (!Up.a(this.f23308f)) {
                    this.f23308f = 2;
                    this.f23307d.f();
                }
                if (!Up.a(this.e)) {
                    this.e = 2;
                    this.f23306c.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o1.c
    public final void g() {
        synchronized (this.f23305b) {
            try {
                this.g = true;
                try {
                    if (this.e != 4 && this.f23308f != 1) {
                        this.f23308f = 1;
                        this.f23307d.g();
                    }
                    if (this.g && this.e != 1) {
                        this.e = 1;
                        this.f23306c.g();
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final boolean h(c cVar) {
        boolean z5;
        synchronized (this.f23305b) {
            try {
                ?? r12 = this.f23304a;
                if ((r12 == 0 || r12.h(this)) && cVar.equals(this.f23306c) && this.e != 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final void i(c cVar) {
        synchronized (this.f23305b) {
            try {
                if (!cVar.equals(this.f23306c)) {
                    this.f23308f = 5;
                    return;
                }
                this.e = 5;
                ?? r32 = this.f23304a;
                if (r32 != 0) {
                    r32.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o1.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f23305b) {
            z5 = true;
            if (this.e != 1) {
                z5 = false;
            }
        }
        return z5;
    }

    @Override // o1.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f23305b) {
            if (this.e == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final boolean k(c cVar) {
        boolean z5;
        synchronized (this.f23305b) {
            try {
                ?? r12 = this.f23304a;
                if ((r12 == 0 || r12.k(this)) && cVar.equals(this.f23306c) && !a()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final void l(c cVar) {
        synchronized (this.f23305b) {
            try {
                if (cVar.equals(this.f23307d)) {
                    this.f23308f = 4;
                    return;
                }
                this.e = 4;
                ?? r32 = this.f23304a;
                if (r32 != 0) {
                    r32.l(this);
                }
                if (!Up.a(this.f23308f)) {
                    this.f23307d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

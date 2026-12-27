package o1;

/* loaded from: classes.dex */
public final class b implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23275a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23276b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f23277c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f23278d;
    public int e = 3;

    /* renamed from: f, reason: collision with root package name */
    public int f23279f = 3;

    public b(Object obj, d dVar) {
        this.f23275a = obj;
        this.f23276b = dVar;
    }

    @Override // o1.d, o1.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f23275a) {
            try {
                if (!this.f23277c.a() && !this.f23278d.a()) {
                    z5 = false;
                }
                z5 = true;
            } finally {
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final boolean b(c cVar) {
        boolean z5;
        synchronized (this.f23275a) {
            ?? r02 = this.f23276b;
            if (r02 != 0 && !r02.b(this)) {
                z5 = false;
            }
            z5 = true;
        }
        return z5;
    }

    @Override // o1.c
    public final boolean c() {
        boolean z5;
        synchronized (this.f23275a) {
            try {
                if (this.e == 3 && this.f23279f == 3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // o1.c
    public final void clear() {
        synchronized (this.f23275a) {
            try {
                this.e = 3;
                this.f23277c.clear();
                if (this.f23279f != 3) {
                    this.f23279f = 3;
                    this.f23278d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o1.c
    public final boolean d(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.f23277c.d(bVar.f23277c) && this.f23278d.d(bVar.f23278d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final d e() {
        d dVar;
        synchronized (this.f23275a) {
            try {
                ?? r12 = this.f23276b;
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
        synchronized (this.f23275a) {
            try {
                if (this.e == 1) {
                    this.e = 2;
                    this.f23277c.f();
                }
                if (this.f23279f == 1) {
                    this.f23279f = 2;
                    this.f23278d.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o1.c
    public final void g() {
        synchronized (this.f23275a) {
            try {
                if (this.e != 1) {
                    this.e = 1;
                    this.f23277c.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final boolean h(c cVar) {
        boolean z5;
        synchronized (this.f23275a) {
            ?? r12 = this.f23276b;
            if ((r12 == 0 || r12.h(this)) && cVar.equals(this.f23277c)) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final void i(c cVar) {
        synchronized (this.f23275a) {
            try {
                if (!cVar.equals(this.f23278d)) {
                    this.e = 5;
                    if (this.f23279f != 1) {
                        this.f23279f = 1;
                        this.f23278d.g();
                    }
                    return;
                }
                this.f23279f = 5;
                ?? r32 = this.f23276b;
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
        synchronized (this.f23275a) {
            try {
                z5 = true;
                if (this.e != 1 && this.f23279f != 1) {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // o1.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f23275a) {
            try {
                if (this.e != 4 && this.f23279f != 4) {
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
    public final boolean k(c cVar) {
        boolean z5;
        boolean z6;
        int i6;
        synchronized (this.f23275a) {
            ?? r12 = this.f23276b;
            z5 = false;
            if (r12 == 0 || r12.k(this)) {
                if (this.e != 5) {
                    z6 = cVar.equals(this.f23277c);
                } else if (cVar.equals(this.f23278d) && ((i6 = this.f23279f) == 4 || i6 == 5)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z5 = true;
                }
            }
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, o1.d] */
    @Override // o1.d
    public final void l(c cVar) {
        synchronized (this.f23275a) {
            try {
                if (cVar.equals(this.f23277c)) {
                    this.e = 4;
                } else if (cVar.equals(this.f23278d)) {
                    this.f23279f = 4;
                }
                ?? r42 = this.f23276b;
                if (r42 != 0) {
                    r42.l(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

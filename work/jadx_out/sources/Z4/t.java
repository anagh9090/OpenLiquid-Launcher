package Z4;

/* loaded from: classes.dex */
public final class t implements d5.u, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final d5.f f4482k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public boolean f4483l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4484m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v f4485n;

    /* JADX WARN: Type inference failed for: r1v1, types: [d5.f, java.lang.Object] */
    public t(v vVar) {
        this.f4485n = vVar;
    }

    public final void a(boolean z5) {
        v vVar;
        long min;
        v vVar2;
        boolean z6;
        synchronized (this.f4485n) {
            this.f4485n.f4499j.i();
            while (true) {
                try {
                    vVar = this.f4485n;
                    if (vVar.f4493b > 0 || this.f4484m || this.f4483l || vVar.f4500k != 0) {
                        break;
                    } else {
                        vVar.k();
                    }
                } finally {
                    this.f4485n.f4499j.n();
                }
            }
            vVar.f4499j.n();
            this.f4485n.b();
            min = Math.min(this.f4485n.f4493b, this.f4482k.f21220l);
            vVar2 = this.f4485n;
            vVar2.f4493b -= min;
        }
        vVar2.f4499j.i();
        if (z5) {
            try {
                if (min == this.f4482k.f21220l) {
                    z6 = true;
                    v vVar3 = this.f4485n;
                    vVar3.f4495d.z(vVar3.f4494c, z6, this.f4482k, min);
                    this.f4485n.f4499j.n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z6 = false;
        v vVar32 = this.f4485n;
        vVar32.f4495d.z(vVar32.f4494c, z6, this.f4482k, min);
        this.f4485n.f4499j.n();
    }

    @Override // d5.u
    public final d5.x b() {
        return this.f4485n.f4499j;
    }

    @Override // d5.u, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f4485n) {
            try {
                if (this.f4483l) {
                    return;
                }
                v vVar = this.f4485n;
                if (!vVar.f4497h.f4484m) {
                    if (this.f4482k.f21220l > 0) {
                        while (this.f4482k.f21220l > 0) {
                            a(true);
                        }
                    } else {
                        vVar.f4495d.z(vVar.f4494c, true, null, 0L);
                    }
                }
                synchronized (this.f4485n) {
                    this.f4483l = true;
                }
                this.f4485n.f4495d.flush();
                this.f4485n.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // d5.u, java.io.Flushable
    public final void flush() {
        synchronized (this.f4485n) {
            this.f4485n.b();
        }
        while (this.f4482k.f21220l > 0) {
            a(false);
            this.f4485n.f4495d.flush();
        }
    }

    @Override // d5.u
    public final void t(d5.f fVar, long j6) {
        d5.f fVar2 = this.f4482k;
        fVar2.t(fVar, j6);
        while (fVar2.f21220l >= 16384) {
            a(false);
        }
    }
}

package Z0;

/* loaded from: classes.dex */
public final class s implements z {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4307k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4308l;

    /* renamed from: m, reason: collision with root package name */
    public final z f4309m;

    /* renamed from: n, reason: collision with root package name */
    public final m f4310n;

    /* renamed from: o, reason: collision with root package name */
    public final r f4311o;

    /* renamed from: p, reason: collision with root package name */
    public int f4312p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4313q;

    public s(z zVar, boolean z5, boolean z6, r rVar, m mVar) {
        s1.f.c(zVar, "Argument must not be null");
        this.f4309m = zVar;
        this.f4307k = z5;
        this.f4308l = z6;
        this.f4311o = rVar;
        s1.f.c(mVar, "Argument must not be null");
        this.f4310n = mVar;
    }

    public final synchronized void a() {
        if (!this.f4313q) {
            this.f4312p++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public final void b() {
        boolean z5;
        synchronized (this) {
            int i6 = this.f4312p;
            if (i6 > 0) {
                z5 = true;
                int i7 = i6 - 1;
                this.f4312p = i7;
                if (i7 != 0) {
                    z5 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z5) {
            this.f4310n.e(this.f4311o, this);
        }
    }

    @Override // Z0.z
    public final int c() {
        return this.f4309m.c();
    }

    @Override // Z0.z
    public final Class d() {
        return this.f4309m.d();
    }

    @Override // Z0.z
    public final synchronized void e() {
        if (this.f4312p <= 0) {
            if (!this.f4313q) {
                this.f4313q = true;
                if (this.f4308l) {
                    this.f4309m.e();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    @Override // Z0.z
    public final Object get() {
        return this.f4309m.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f4307k + ", listener=" + this.f4310n + ", key=" + this.f4311o + ", acquired=" + this.f4312p + ", isRecycled=" + this.f4313q + ", resource=" + this.f4309m + '}';
    }
}

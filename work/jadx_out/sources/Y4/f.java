package Y4;

/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: n, reason: collision with root package name */
    public boolean f4143n;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4129l) {
            return;
        }
        if (!this.f4143n) {
            a();
        }
        this.f4129l = true;
    }

    @Override // Y4.a, d5.v
    public final long m(d5.f fVar, long j6) {
        if (!this.f4129l) {
            if (this.f4143n) {
                return -1L;
            }
            long m5 = super.m(fVar, 8192L);
            if (m5 == -1) {
                this.f4143n = true;
                a();
                return -1L;
            }
            return m5;
        }
        throw new IllegalStateException("closed");
    }
}

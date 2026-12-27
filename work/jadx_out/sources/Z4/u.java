package Z4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class u implements d5.v, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final d5.f f4486k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final d5.f f4487l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public final long f4488m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f4489n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4490o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v f4491p;

    /* JADX WARN: Type inference failed for: r1v1, types: [d5.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [d5.f, java.lang.Object] */
    public u(v vVar, long j6) {
        this.f4491p = vVar;
        this.f4488m = j6;
    }

    @Override // d5.v
    public final d5.x b() {
        return this.f4491p.f4498i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j6;
        synchronized (this.f4491p) {
            this.f4489n = true;
            d5.f fVar = this.f4487l;
            j6 = fVar.f21220l;
            fVar.a();
            this.f4491p.notifyAll();
        }
        if (j6 > 0) {
            this.f4491p.f4495d.y(j6);
        }
        this.f4491p.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    @Override // d5.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m(d5.f fVar, long j6) {
        Throwable th;
        long m5;
        while (true) {
            synchronized (this.f4491p) {
                try {
                    this.f4491p.f4498i.i();
                    try {
                        v vVar = this.f4491p;
                        if (vVar.f4500k != 0) {
                            th = vVar.f4501l;
                            if (th == null) {
                                th = new A(this.f4491p.f4500k);
                            }
                        } else {
                            th = null;
                        }
                        if (!this.f4489n) {
                            d5.f fVar2 = this.f4487l;
                            long j7 = fVar2.f21220l;
                            if (j7 > 0) {
                                m5 = fVar2.m(fVar, Math.min(8192L, j7));
                                v vVar2 = this.f4491p;
                                long j8 = vVar2.f4492a + m5;
                                vVar2.f4492a = j8;
                                if (th == null && j8 >= vVar2.f4495d.f4443A.h() / 2) {
                                    v vVar3 = this.f4491p;
                                    vVar3.f4495d.B(vVar3.f4494c, vVar3.f4492a);
                                    this.f4491p.f4492a = 0L;
                                }
                            } else {
                                if (this.f4490o || th != null) {
                                    break;
                                }
                                this.f4491p.k();
                                this.f4491p.f4498i.n();
                            }
                        } else {
                            throw new IOException("stream closed");
                        }
                    } finally {
                        this.f4491p.f4498i.n();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (m5 == -1) {
                this.f4491p.f4495d.y(m5);
                return m5;
            }
            if (th == null) {
                return -1L;
            }
            throw th;
        }
        this.f4491p.f4498i.n();
        if (m5 == -1) {
        }
    }
}

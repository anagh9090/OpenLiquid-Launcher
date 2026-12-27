package Z4;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class r implements d5.v, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final d5.q f4471k;

    /* renamed from: l, reason: collision with root package name */
    public int f4472l;

    /* renamed from: m, reason: collision with root package name */
    public byte f4473m;

    /* renamed from: n, reason: collision with root package name */
    public int f4474n;

    /* renamed from: o, reason: collision with root package name */
    public int f4475o;

    /* renamed from: p, reason: collision with root package name */
    public short f4476p;

    public r(d5.q qVar) {
        this.f4471k = qVar;
    }

    @Override // d5.v
    public final d5.x b() {
        return this.f4471k.f21244l.b();
    }

    @Override // d5.v
    public final long m(d5.f fVar, long j6) {
        int i6;
        int p5;
        do {
            int i7 = this.f4475o;
            d5.q qVar = this.f4471k;
            if (i7 == 0) {
                qVar.C(this.f4476p);
                this.f4476p = (short) 0;
                if ((this.f4473m & 4) == 0) {
                    i6 = this.f4474n;
                    int z5 = s.z(qVar);
                    this.f4475o = z5;
                    this.f4472l = z5;
                    byte g = (byte) (qVar.g() & 255);
                    this.f4473m = (byte) (qVar.g() & 255);
                    Logger logger = s.f4477o;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(f.a(true, this.f4474n, this.f4472l, g, this.f4473m));
                    }
                    p5 = qVar.p() & Integer.MAX_VALUE;
                    this.f4474n = p5;
                    if (g != 9) {
                        f.c("%s != TYPE_CONTINUATION", Byte.valueOf(g));
                        throw null;
                    }
                }
            } else {
                long m5 = qVar.m(fVar, Math.min(8192L, i7));
                if (m5 != -1) {
                    this.f4475o = (int) (this.f4475o - m5);
                    return m5;
                }
            }
            return -1L;
        } while (p5 == i6);
        f.c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

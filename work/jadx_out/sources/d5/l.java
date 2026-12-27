package d5;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class l implements v, AutoCloseable {

    /* renamed from: l, reason: collision with root package name */
    public final q f21228l;

    /* renamed from: m, reason: collision with root package name */
    public final Inflater f21229m;

    /* renamed from: n, reason: collision with root package name */
    public final m f21230n;

    /* renamed from: k, reason: collision with root package name */
    public int f21227k = 0;

    /* renamed from: o, reason: collision with root package name */
    public final CRC32 f21231o = new CRC32();

    public l(v vVar) {
        if (vVar != null) {
            Inflater inflater = new Inflater(true);
            this.f21229m = inflater;
            Logger logger = n.f21236a;
            q qVar = new q(vVar);
            this.f21228l = qVar;
            this.f21230n = new m(qVar, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    public static void a(String str, int i6, int i7) {
        if (i7 == i6) {
        } else {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i7), Integer.valueOf(i6)));
        }
    }

    @Override // d5.v
    public final x b() {
        return this.f21228l.f21244l.b();
    }

    public final void c(f fVar, long j6, long j7) {
        r rVar = fVar.f21219k;
        while (true) {
            int i6 = rVar.f21248c;
            int i7 = rVar.f21247b;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= i6 - i7;
            rVar = rVar.f21250f;
        }
        while (j7 > 0) {
            int min = (int) Math.min(rVar.f21248c - r7, j7);
            this.f21231o.update(rVar.f21246a, (int) (rVar.f21247b + j6), min);
            j7 -= min;
            rVar = rVar.f21250f;
            j6 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f21230n.close();
    }

    @Override // d5.v
    public final long m(f fVar, long j6) {
        short s4;
        long j7;
        boolean z5;
        long j8;
        l lVar = this;
        int i6 = lVar.f21227k;
        CRC32 crc32 = lVar.f21231o;
        q qVar = lVar.f21228l;
        if (i6 == 0) {
            qVar.B(10L);
            f fVar2 = qVar.f21243k;
            byte A5 = fVar2.A(3L);
            if (((A5 >> 1) & 1) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                lVar.c(fVar2, 0L, 10L);
            }
            a("ID1ID2", 8075, qVar.y());
            qVar.C(8L);
            if (((A5 >> 2) & 1) == 1) {
                qVar.B(2L);
                if (z5) {
                    j8 = 2;
                    s4 = 65280;
                    j7 = -1;
                    c(fVar2, 0L, 2L);
                } else {
                    j8 = 2;
                    s4 = 65280;
                    j7 = -1;
                }
                short G4 = fVar2.G();
                Charset charset = y.f21260a;
                long j9 = (short) (((G4 & 255) << 8) | ((G4 & s4) >>> 8));
                qVar.B(j9);
                if (z5) {
                    c(fVar2, 0L, j9);
                }
                qVar.C(j9);
            } else {
                j8 = 2;
                s4 = 65280;
                j7 = -1;
            }
            if (((A5 >> 3) & 1) == 1) {
                long c6 = qVar.c((byte) 0, 0L, Long.MAX_VALUE);
                if (c6 != j7) {
                    if (z5) {
                        c(fVar2, 0L, c6 + 1);
                    }
                    qVar.C(c6 + 1);
                } else {
                    throw new EOFException();
                }
            }
            if (((A5 >> 4) & 1) == 1) {
                long c7 = qVar.c((byte) 0, 0L, Long.MAX_VALUE);
                if (c7 != j7) {
                    if (z5) {
                        lVar = this;
                        lVar.c(fVar2, 0L, c7 + 1);
                    } else {
                        lVar = this;
                    }
                    qVar.C(c7 + 1);
                } else {
                    throw new EOFException();
                }
            } else {
                lVar = this;
            }
            if (z5) {
                qVar.B(j8);
                short G5 = fVar2.G();
                Charset charset2 = y.f21260a;
                a("FHCRC", (short) (((G5 & 255) << 8) | ((G5 & s4) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            lVar.f21227k = 1;
        } else {
            s4 = 65280;
            j7 = -1;
        }
        if (lVar.f21227k == 1) {
            long j10 = fVar.f21220l;
            long m5 = lVar.f21230n.m(fVar, 8192L);
            if (m5 != j7) {
                lVar.c(fVar, j10, m5);
                return m5;
            }
            lVar.f21227k = 2;
        }
        if (lVar.f21227k == 2) {
            qVar.B(4L);
            f fVar3 = qVar.f21243k;
            int F4 = fVar3.F();
            Charset charset3 = y.f21260a;
            a("CRC", ((F4 & 255) << 24) | ((F4 & (-16777216)) >>> 24) | ((F4 & 16711680) >>> 8) | ((F4 & s4) << 8), (int) crc32.getValue());
            qVar.B(4L);
            int F5 = fVar3.F();
            a("ISIZE", ((F5 & 255) << 24) | ((F5 & (-16777216)) >>> 24) | ((F5 & 16711680) >>> 8) | ((F5 & s4) << 8), (int) lVar.f21229m.getBytesWritten());
            lVar.f21227k = 3;
            if (!qVar.a()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return j7;
    }
}

package Z4;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class w implements Closeable, AutoCloseable {

    /* renamed from: q, reason: collision with root package name */
    public static final Logger f4502q = Logger.getLogger(f.class.getName());

    /* renamed from: k, reason: collision with root package name */
    public final d5.p f4503k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4504l;

    /* renamed from: m, reason: collision with root package name */
    public final d5.f f4505m;

    /* renamed from: n, reason: collision with root package name */
    public int f4506n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4507o;

    /* renamed from: p, reason: collision with root package name */
    public final d f4508p;

    /* JADX WARN: Type inference failed for: r1v1, types: [d5.f, java.lang.Object] */
    public w(d5.p pVar, boolean z5) {
        this.f4503k = pVar;
        this.f4504l = z5;
        ?? obj = new Object();
        this.f4505m = obj;
        this.f4508p = new d(obj);
        this.f4506n = 16384;
    }

    public final synchronized void A(int i6, long j6) {
        if (!this.f4507o) {
            if (j6 != 0 && j6 <= 2147483647L) {
                g(i6, 4, (byte) 8, (byte) 0);
                this.f4503k.g((int) j6);
                this.f4503k.flush();
            } else {
                f.b("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j6));
                throw null;
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void a(E1.h hVar) {
        int i6;
        try {
            if (!this.f4507o) {
                int i7 = this.f4506n;
                int i8 = hVar.f1070k;
                if ((i8 & 32) != 0) {
                    i7 = ((int[]) hVar.f1071l)[5];
                }
                this.f4506n = i7;
                int i9 = -1;
                if ((i8 & 2) != 0) {
                    i6 = ((int[]) hVar.f1071l)[1];
                } else {
                    i6 = -1;
                }
                if (i6 != -1) {
                    d dVar = this.f4508p;
                    if ((i8 & 2) != 0) {
                        i9 = ((int[]) hVar.f1071l)[1];
                    }
                    int min = Math.min(i9, 16384);
                    int i10 = dVar.f4410d;
                    if (i10 != min) {
                        if (min < i10) {
                            dVar.f4408b = Math.min(dVar.f4408b, min);
                        }
                        dVar.f4409c = true;
                        dVar.f4410d = min;
                        int i11 = dVar.f4412h;
                        if (min < i11) {
                            if (min == 0) {
                                Arrays.fill(dVar.e, (Object) null);
                                dVar.f4411f = dVar.e.length - 1;
                                dVar.g = 0;
                                dVar.f4412h = 0;
                            } else {
                                dVar.a(i11 - min);
                            }
                        }
                    }
                }
                g(0, 0, (byte) 4, (byte) 1);
                this.f4503k.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z5, int i6, d5.f fVar, int i7) {
        byte b2;
        if (!this.f4507o) {
            if (z5) {
                b2 = (byte) 1;
            } else {
                b2 = 0;
            }
            g(i6, i7, (byte) 0, b2);
            if (i7 > 0) {
                this.f4503k.t(fVar, i7);
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f4507o = true;
        this.f4503k.close();
    }

    public final synchronized void flush() {
        if (!this.f4507o) {
            this.f4503k.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void g(int i6, int i7, byte b2, byte b6) {
        Level level = Level.FINE;
        Logger logger = f4502q;
        if (logger.isLoggable(level)) {
            logger.fine(f.a(false, i6, i7, b2, b6));
        }
        int i8 = this.f4506n;
        if (i7 <= i8) {
            if ((Integer.MIN_VALUE & i6) == 0) {
                d5.p pVar = this.f4503k;
                pVar.c((i7 >>> 16) & 255);
                pVar.c((i7 >>> 8) & 255);
                pVar.c(i7 & 255);
                pVar.c(b2 & 255);
                pVar.c(b6 & 255);
                pVar.g(i6 & Integer.MAX_VALUE);
                return;
            }
            f.b("reserved bit set: %s", Integer.valueOf(i6));
            throw null;
        }
        f.b("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i8), Integer.valueOf(i7));
        throw null;
    }

    public final synchronized void j(byte[] bArr, int i6, int i7) {
        try {
            if (!this.f4507o) {
                if (AbstractC1854a.e(i7) != -1) {
                    g(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.f4503k.g(i6);
                    this.f4503k.g(AbstractC1854a.e(i7));
                    if (bArr.length > 0) {
                        this.f4503k.k(bArr);
                    }
                    this.f4503k.flush();
                } else {
                    f.b("errorCode.httpCode == -1", new Object[0]);
                    throw null;
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l(int i6, ArrayList arrayList, boolean z5) {
        byte b2;
        byte b6;
        if (!this.f4507o) {
            this.f4508p.d(arrayList);
            long j6 = this.f4505m.f21220l;
            int min = (int) Math.min(this.f4506n, j6);
            long j7 = min;
            if (j6 == j7) {
                b2 = 4;
            } else {
                b2 = 0;
            }
            if (z5) {
                b2 = (byte) (b2 | 1);
            }
            g(i6, min, (byte) 1, b2);
            this.f4503k.t(this.f4505m, j7);
            if (j6 > j7) {
                long j8 = j6 - j7;
                while (j8 > 0) {
                    int min2 = (int) Math.min(this.f4506n, j8);
                    long j9 = min2;
                    j8 -= j9;
                    if (j8 == 0) {
                        b6 = 4;
                    } else {
                        b6 = 0;
                    }
                    g(i6, min2, (byte) 9, b6);
                    this.f4503k.t(this.f4505m, j9);
                }
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void p(int i6, int i7, boolean z5) {
        if (!this.f4507o) {
            g(0, 8, (byte) 6, z5 ? (byte) 1 : (byte) 0);
            this.f4503k.g(i6);
            this.f4503k.g(i7);
            this.f4503k.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void y(int i6, int i7) {
        if (!this.f4507o) {
            if (AbstractC1854a.e(i7) != -1) {
                g(i6, 4, (byte) 3, (byte) 0);
                this.f4503k.g(AbstractC1854a.e(i7));
                this.f4503k.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void z(E1.h hVar) {
        int i6;
        try {
            if (!this.f4507o) {
                g(0, Integer.bitCount(hVar.f1070k) * 6, (byte) 4, (byte) 0);
                for (int i7 = 0; i7 < 10; i7++) {
                    boolean z5 = true;
                    if (((1 << i7) & hVar.f1070k) == 0) {
                        z5 = false;
                    }
                    if (z5) {
                        if (i7 == 4) {
                            i6 = 3;
                        } else if (i7 == 7) {
                            i6 = 4;
                        } else {
                            i6 = i7;
                        }
                        d5.p pVar = this.f4503k;
                        if (!pVar.f21242m) {
                            d5.f fVar = pVar.f21240k;
                            d5.r M5 = fVar.M(2);
                            int i8 = M5.f21248c;
                            byte[] bArr = M5.f21246a;
                            bArr[i8] = (byte) ((i6 >>> 8) & 255);
                            bArr[i8 + 1] = (byte) (i6 & 255);
                            M5.f21248c = i8 + 2;
                            fVar.f21220l += 2;
                            pVar.a();
                            this.f4503k.g(((int[]) hVar.f1071l)[i7]);
                        } else {
                            throw new IllegalStateException("closed");
                        }
                    }
                }
                this.f4503k.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

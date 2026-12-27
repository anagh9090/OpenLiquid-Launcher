package d5;

import com.google.android.gms.internal.ads.Up;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class q implements h, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final f f21243k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final v f21244l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f21245m;

    /* JADX WARN: Type inference failed for: r0v0, types: [d5.f, java.lang.Object] */
    public q(v vVar) {
        if (vVar != null) {
            this.f21244l = vVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    public final boolean A(long j6) {
        f fVar;
        if (j6 >= 0) {
            if (this.f21245m) {
                throw new IllegalStateException("closed");
            }
            do {
                fVar = this.f21243k;
                if (fVar.f21220l >= j6) {
                    return true;
                }
            } while (this.f21244l.m(fVar, 8192L) != -1);
            return false;
        }
        throw new IllegalArgumentException(Up.m("byteCount < 0: ", j6));
    }

    public final void B(long j6) {
        if (A(j6)) {
        } else {
            throw new EOFException();
        }
    }

    public final void C(long j6) {
        if (!this.f21245m) {
            while (j6 > 0) {
                f fVar = this.f21243k;
                if (fVar.f21220l == 0 && this.f21244l.m(fVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j6, fVar.f21220l);
                fVar.L(min);
                j6 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final boolean a() {
        if (!this.f21245m) {
            f fVar = this.f21243k;
            if (fVar.z() && this.f21244l.m(fVar, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }

    @Override // d5.v
    public final x b() {
        return this.f21244l.b();
    }

    public final long c(byte b2, long j6, long j7) {
        long j8;
        r rVar;
        long j9;
        long j10;
        if (!this.f21245m) {
            long j11 = 0;
            if (j7 >= 0) {
                while (j11 < j7) {
                    f fVar = this.f21243k;
                    fVar.getClass();
                    long j12 = 0;
                    if (j11 >= 0 && j7 >= j11) {
                        long j13 = fVar.f21220l;
                        if (j7 > j13) {
                            j8 = j13;
                        } else {
                            j8 = j7;
                        }
                        if (j11 != j8 && (rVar = fVar.f21219k) != null) {
                            if (j13 - j11 < j11) {
                                while (j13 > j11) {
                                    rVar = rVar.g;
                                    j13 -= rVar.f21248c - rVar.f21247b;
                                }
                            } else {
                                while (true) {
                                    long j14 = (rVar.f21248c - rVar.f21247b) + j12;
                                    if (j14 >= j11) {
                                        break;
                                    }
                                    rVar = rVar.f21250f;
                                    j12 = j14;
                                }
                                j13 = j12;
                            }
                            long j15 = j11;
                            while (j13 < j8) {
                                byte[] bArr = rVar.f21246a;
                                j9 = -1;
                                int min = (int) Math.min(rVar.f21248c, (rVar.f21247b + j8) - j13);
                                for (int i6 = (int) ((rVar.f21247b + j15) - j13); i6 < min; i6++) {
                                    if (bArr[i6] == b2) {
                                        j10 = (i6 - rVar.f21247b) + j13;
                                        break;
                                    }
                                }
                                long j16 = (rVar.f21248c - rVar.f21247b) + j13;
                                rVar = rVar.f21250f;
                                j15 = j16;
                                j13 = j15;
                            }
                        }
                        j9 = -1;
                        j10 = -1;
                        if (j10 != j9) {
                            return j10;
                        }
                        long j17 = fVar.f21220l;
                        if (j17 < j7 && this.f21244l.m(fVar, 8192L) != j9) {
                            j11 = Math.max(j11, j17);
                        } else {
                            return j9;
                        }
                    } else {
                        throw new IllegalArgumentException("size=" + fVar.f21220l + " fromIndex=" + j11 + " toIndex=" + j7);
                    }
                }
                return -1L;
            }
            throw new IllegalArgumentException(Up.m("fromIndex=0 toIndex=", j7));
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f21245m) {
            return;
        }
        this.f21245m = true;
        this.f21244l.close();
        this.f21243k.a();
    }

    public final byte g() {
        B(1L);
        return this.f21243k.C();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f21245m;
    }

    public final i j(long j6) {
        B(j6);
        f fVar = this.f21243k;
        fVar.getClass();
        return new i(fVar.D(j6));
    }

    public final void l(byte[] bArr) {
        f fVar = this.f21243k;
        int i6 = 0;
        try {
            B(bArr.length);
            while (i6 < bArr.length) {
                int B5 = fVar.B(bArr, i6, bArr.length - i6);
                if (B5 != -1) {
                    i6 += B5;
                } else {
                    throw new EOFException();
                }
            }
        } catch (EOFException e) {
            while (true) {
                long j6 = fVar.f21220l;
                if (j6 > 0) {
                    int B6 = fVar.B(bArr, i6, (int) j6);
                    if (B6 != -1) {
                        i6 += B6;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // d5.v
    public final long m(f fVar, long j6) {
        if (fVar != null) {
            if (j6 >= 0) {
                if (!this.f21245m) {
                    f fVar2 = this.f21243k;
                    if (fVar2.f21220l == 0 && this.f21244l.m(fVar2, 8192L) == -1) {
                        return -1L;
                    }
                    return fVar2.m(fVar, Math.min(j6, fVar2.f21220l));
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(Up.m("byteCount < 0: ", j6));
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // d5.h
    public final long n(f fVar) {
        f fVar2;
        long j6 = 0;
        while (true) {
            fVar2 = this.f21243k;
            if (this.f21244l.m(fVar2, 8192L) == -1) {
                break;
            }
            long y5 = fVar2.y();
            if (y5 > 0) {
                j6 += y5;
                fVar.t(fVar2, y5);
            }
        }
        long j7 = fVar2.f21220l;
        if (j7 > 0) {
            long j8 = j6 + j7;
            fVar.t(fVar2, j7);
            return j8;
        }
        return j6;
    }

    public final int p() {
        B(4L);
        return this.f21243k.F();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        f fVar = this.f21243k;
        if (fVar.f21220l == 0 && this.f21244l.m(fVar, 8192L) == -1) {
            return -1;
        }
        return fVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f21244l + ")";
    }

    @Override // d5.h
    public final InputStream w() {
        return new e(this, 1);
    }

    @Override // d5.h
    public final int x(o oVar) {
        f fVar;
        if (this.f21245m) {
            throw new IllegalStateException("closed");
        }
        do {
            fVar = this.f21243k;
            int K5 = fVar.K(oVar, true);
            if (K5 == -1) {
                break;
            }
            if (K5 != -2) {
                fVar.L(oVar.f21238k[K5].i());
                return K5;
            }
        } while (this.f21244l.m(fVar, 8192L) != -1);
        return -1;
    }

    public final short y() {
        B(2L);
        return this.f21243k.G();
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [d5.f, java.lang.Object] */
    public final String z(long j6) {
        long j7;
        if (j6 >= 0) {
            if (j6 == Long.MAX_VALUE) {
                j7 = Long.MAX_VALUE;
            } else {
                j7 = j6 + 1;
            }
            long c6 = c((byte) 10, 0L, j7);
            f fVar = this.f21243k;
            if (c6 != -1) {
                return fVar.J(c6);
            }
            if (j7 < Long.MAX_VALUE && A(j7) && fVar.A(j7 - 1) == 13 && A(j7 + 1) && fVar.A(j7) == 10) {
                return fVar.J(j7);
            }
            ?? obj = new Object();
            long min = Math.min(32L, fVar.f21220l);
            long j8 = 0;
            y.a(fVar.f21220l, 0L, min);
            if (min != 0) {
                obj.f21220l += min;
                r rVar = fVar.f21219k;
                while (true) {
                    long j9 = rVar.f21248c - rVar.f21247b;
                    if (j8 < j9) {
                        break;
                    }
                    j8 -= j9;
                    rVar = rVar.f21250f;
                }
                while (min > 0) {
                    r c7 = rVar.c();
                    int i6 = (int) (c7.f21247b + j8);
                    c7.f21247b = i6;
                    c7.f21248c = Math.min(i6 + ((int) min), c7.f21248c);
                    r rVar2 = obj.f21219k;
                    if (rVar2 == null) {
                        c7.g = c7;
                        c7.f21250f = c7;
                        obj.f21219k = c7;
                    } else {
                        rVar2.g.b(c7);
                    }
                    min -= c7.f21248c - c7.f21247b;
                    rVar = rVar.f21250f;
                    j8 = 0;
                }
            }
            StringBuilder sb = new StringBuilder("\\n not found: limit=");
            sb.append(Math.min(fVar.f21220l, j6));
            sb.append(" content=");
            try {
                sb.append(new i(obj.D(obj.f21220l)).e());
                sb.append((char) 8230);
                throw new EOFException(sb.toString());
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
        throw new IllegalArgumentException(Up.m("limit < 0: ", j6));
    }
}

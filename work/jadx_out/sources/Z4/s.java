package Z4;

import com.google.android.gms.internal.ads.Up;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class s implements Closeable, AutoCloseable {

    /* renamed from: o, reason: collision with root package name */
    public static final Logger f4477o = Logger.getLogger(f.class.getName());

    /* renamed from: k, reason: collision with root package name */
    public final d5.q f4478k;

    /* renamed from: l, reason: collision with root package name */
    public final r f4479l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4480m;

    /* renamed from: n, reason: collision with root package name */
    public final c f4481n;

    public s(d5.q qVar, boolean z5) {
        this.f4478k = qVar;
        this.f4480m = z5;
        r rVar = new r(qVar);
        this.f4479l = rVar;
        this.f4481n = new c(rVar);
    }

    public static int a(int i6, byte b2, short s4) {
        if ((b2 & 8) != 0) {
            i6--;
        }
        if (s4 <= i6) {
            return (short) (i6 - s4);
        }
        f.c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s4), Integer.valueOf(i6));
        throw null;
    }

    public static int z(d5.q qVar) {
        return (qVar.g() & 255) | ((qVar.g() & 255) << 16) | ((qVar.g() & 255) << 8);
    }

    public final void A(o oVar, int i6, byte b2, int i7) {
        boolean z5 = false;
        if (i6 == 8) {
            if (i7 == 0) {
                int p5 = this.f4478k.p();
                int p6 = this.f4478k.p();
                if ((b2 & 1) != 0) {
                    z5 = true;
                }
                oVar.getClass();
                if (z5) {
                    synchronized (((p) oVar.f4440n)) {
                        try {
                            if (p5 == 1) {
                                ((p) oVar.f4440n).f4459u++;
                            } else if (p5 == 2) {
                                ((p) oVar.f4440n).f4461w++;
                            } else if (p5 == 3) {
                                p pVar = (p) oVar.f4440n;
                                pVar.getClass();
                                pVar.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                try {
                    p pVar2 = (p) oVar.f4440n;
                    pVar2.f4456r.execute(new n(pVar2, p5, p6));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            f.c("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        f.c("TYPE_PING length != 8: %s", Integer.valueOf(i6));
        throw null;
    }

    public final void B(o oVar, int i6, byte b2, int i7) {
        short s4;
        if (i7 != 0) {
            if ((b2 & 8) != 0) {
                s4 = (short) (this.f4478k.g() & 255);
            } else {
                s4 = 0;
            }
            int p5 = this.f4478k.p() & Integer.MAX_VALUE;
            ArrayList p6 = p(a(i6 - 4, b2, s4), s4, b2, i7);
            p pVar = (p) oVar.f4440n;
            synchronized (pVar) {
                try {
                    if (pVar.f4448F.contains(Integer.valueOf(p5))) {
                        pVar.A(p5, 2);
                        return;
                    }
                    pVar.f4448F.add(Integer.valueOf(p5));
                    try {
                        pVar.j(new j(pVar, new Object[]{pVar.f4452n, Integer.valueOf(p5)}, p5, p6));
                        return;
                    } catch (RejectedExecutionException unused) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    public final boolean c(boolean z5, o oVar) {
        int i6;
        try {
            this.f4478k.B(9L);
            int z6 = z(this.f4478k);
            if (z6 >= 0 && z6 <= 16384) {
                byte g = (byte) (this.f4478k.g() & 255);
                if (z5 && g != 4) {
                    f.c("Expected a SETTINGS frame but was %s", Byte.valueOf(g));
                    throw null;
                }
                byte g5 = (byte) (this.f4478k.g() & 255);
                int p5 = this.f4478k.p();
                int i7 = Integer.MAX_VALUE & p5;
                Logger logger = f4477o;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(f.a(true, i7, z6, g, g5));
                }
                switch (g) {
                    case 0:
                        j(oVar, z6, g5, i7);
                        return true;
                    case 1:
                        y(oVar, z6, g5, i7);
                        return true;
                    case 2:
                        if (z6 == 5) {
                            if (i7 != 0) {
                                d5.q qVar = this.f4478k;
                                qVar.p();
                                qVar.g();
                                oVar.getClass();
                                return true;
                            }
                            f.c("TYPE_PRIORITY streamId == 0", new Object[0]);
                            throw null;
                        }
                        f.c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(z6));
                        throw null;
                    case 3:
                        if (z6 == 4) {
                            if (i7 != 0) {
                                int p6 = this.f4478k.p();
                                int[] b2 = u.f.b(11);
                                int length = b2.length;
                                int i8 = 0;
                                while (true) {
                                    if (i8 < length) {
                                        i6 = b2[i8];
                                        if (AbstractC1854a.e(i6) != p6) {
                                            i8++;
                                        }
                                    } else {
                                        i6 = 0;
                                    }
                                }
                                if (i6 != 0) {
                                    p pVar = (p) oVar.f4440n;
                                    pVar.getClass();
                                    if (i7 != 0 && (p5 & 1) == 0) {
                                        pVar.j(new j(pVar, new Object[]{pVar.f4452n, Integer.valueOf(i7)}, i7, i6));
                                        return true;
                                    }
                                    v l2 = pVar.l(i7);
                                    if (l2 != null) {
                                        l2.j(i6);
                                    }
                                    return true;
                                }
                                f.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(p6));
                                throw null;
                            }
                            f.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
                            throw null;
                        }
                        f.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(z6));
                        throw null;
                    case 4:
                        if (i7 == 0) {
                            if ((g5 & 1) != 0) {
                                if (z6 == 0) {
                                    oVar.getClass();
                                } else {
                                    f.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                                    throw null;
                                }
                            } else if (z6 % 6 == 0) {
                                E1.h hVar = new E1.h(3, false);
                                for (int i9 = 0; i9 < z6; i9 += 6) {
                                    d5.q qVar2 = this.f4478k;
                                    int y5 = qVar2.y() & 65535;
                                    int p7 = qVar2.p();
                                    if (y5 != 2) {
                                        if (y5 != 3) {
                                            if (y5 != 4) {
                                                if (y5 == 5 && (p7 < 16384 || p7 > 16777215)) {
                                                    f.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(p7));
                                                    throw null;
                                                }
                                            } else if (p7 >= 0) {
                                                y5 = 7;
                                            } else {
                                                f.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                                throw null;
                                            }
                                        } else {
                                            y5 = 4;
                                        }
                                    } else if (p7 != 0 && p7 != 1) {
                                        f.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                        throw null;
                                    }
                                    hVar.j(y5, p7);
                                }
                                oVar.getClass();
                                try {
                                    p pVar2 = (p) oVar.f4440n;
                                    pVar2.f4456r.execute(new o(oVar, new Object[]{pVar2.f4452n}, hVar));
                                } catch (RejectedExecutionException unused) {
                                }
                            } else {
                                f.c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(z6));
                                throw null;
                            }
                            return true;
                        }
                        f.c("TYPE_SETTINGS streamId != 0", new Object[0]);
                        throw null;
                    case 5:
                        B(oVar, z6, g5, i7);
                        return true;
                    case 6:
                        A(oVar, z6, g5, i7);
                        return true;
                    case 7:
                        l(oVar, z6, i7);
                        return true;
                    case 8:
                        if (z6 == 4) {
                            long p8 = this.f4478k.p() & 2147483647L;
                            if (p8 != 0) {
                                if (i7 == 0) {
                                    synchronized (((p) oVar.f4440n)) {
                                        p pVar3 = (p) oVar.f4440n;
                                        pVar3.f4464z += p8;
                                        pVar3.notifyAll();
                                    }
                                    return true;
                                }
                                v c6 = ((p) oVar.f4440n).c(i7);
                                if (c6 != null) {
                                    synchronized (c6) {
                                        c6.f4493b += p8;
                                        if (p8 > 0) {
                                            c6.notifyAll();
                                        }
                                    }
                                    return true;
                                }
                                return true;
                            }
                            f.c("windowSizeIncrement was 0", Long.valueOf(p8));
                            throw null;
                        }
                        f.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(z6));
                        throw null;
                    default:
                        this.f4478k.C(z6);
                        return true;
                }
            }
            f.c("FRAME_SIZE_ERROR: %s", Integer.valueOf(z6));
            throw null;
        } catch (EOFException unused2) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4478k.close();
    }

    public final void g(o oVar) {
        if (this.f4480m) {
            if (!c(true, oVar)) {
                f.c("Required SETTINGS preface not received", new Object[0]);
                throw null;
            }
            return;
        }
        d5.i iVar = f.f4415a;
        d5.i j6 = this.f4478k.j(iVar.f21223k.length);
        Level level = Level.FINE;
        Logger logger = f4477o;
        if (logger.isLoggable(level)) {
            String e = j6.e();
            byte[] bArr = U4.b.f3586a;
            Locale locale = Locale.US;
            logger.fine("<< CONNECTION " + e);
        }
        if (iVar.equals(j6)) {
            return;
        }
        f.c("Expected a connection header but was %s", j6.l());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [d5.f, java.lang.Object] */
    public final void j(o oVar, int i6, byte b2, int i7) {
        boolean z5;
        short s4;
        boolean z6;
        boolean z7;
        boolean z8;
        long j6;
        if (i7 != 0) {
            if ((b2 & 1) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((b2 & 32) == 0) {
                if ((b2 & 8) != 0) {
                    s4 = (short) (this.f4478k.g() & 255);
                } else {
                    s4 = 0;
                }
                int a6 = a(i6, b2, s4);
                d5.q qVar = this.f4478k;
                ((p) oVar.f4440n).getClass();
                if (i7 != 0 && (i7 & 1) == 0) {
                    p pVar = (p) oVar.f4440n;
                    pVar.getClass();
                    ?? obj = new Object();
                    long j7 = a6;
                    qVar.B(j7);
                    qVar.m(obj, j7);
                    if (obj.f21220l == j7) {
                        pVar.j(new k(pVar, new Object[]{pVar.f4452n, Integer.valueOf(i7)}, i7, obj, a6, z5));
                    } else {
                        throw new IOException(obj.f21220l + " != " + a6);
                    }
                } else {
                    v c6 = ((p) oVar.f4440n).c(i7);
                    if (c6 == null) {
                        ((p) oVar.f4440n).A(i7, 2);
                        long j8 = a6;
                        ((p) oVar.f4440n).y(j8);
                        qVar.C(j8);
                    } else {
                        u uVar = c6.g;
                        long j9 = a6;
                        while (true) {
                            if (j9 > 0) {
                                synchronized (uVar.f4491p) {
                                    z6 = uVar.f4490o;
                                    if (uVar.f4487l.f21220l + j9 > uVar.f4488m) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                if (z7) {
                                    qVar.C(j9);
                                    uVar.f4491p.e(4);
                                    break;
                                }
                                if (z6) {
                                    qVar.C(j9);
                                    break;
                                }
                                long m5 = qVar.m(uVar.f4486k, j9);
                                if (m5 != -1) {
                                    j9 -= m5;
                                    synchronized (uVar.f4491p) {
                                        try {
                                            if (uVar.f4489n) {
                                                d5.f fVar = uVar.f4486k;
                                                j6 = fVar.f21220l;
                                                fVar.a();
                                            } else {
                                                d5.f fVar2 = uVar.f4487l;
                                                if (fVar2.f21220l == 0) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                do {
                                                } while (uVar.f4486k.m(fVar2, 8192L) != -1);
                                                if (z8) {
                                                    uVar.f4491p.notifyAll();
                                                }
                                                j6 = 0;
                                            }
                                        } finally {
                                        }
                                    }
                                    if (j6 > 0) {
                                        uVar.f4491p.f4495d.y(j6);
                                    }
                                } else {
                                    throw new EOFException();
                                }
                            } else {
                                uVar.getClass();
                                break;
                            }
                        }
                        if (z5) {
                            c6.i(U4.b.f3588c, true);
                        }
                    }
                }
                this.f4478k.C(s4);
                return;
            }
            f.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        f.c("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        throw null;
    }

    public final void l(o oVar, int i6, int i7) {
        int i8;
        v[] vVarArr;
        if (i6 >= 8) {
            if (i7 == 0) {
                int p5 = this.f4478k.p();
                int p6 = this.f4478k.p();
                int i9 = i6 - 8;
                int[] b2 = u.f.b(11);
                int length = b2.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        i8 = b2[i10];
                        if (AbstractC1854a.e(i8) == p6) {
                            break;
                        } else {
                            i10++;
                        }
                    } else {
                        i8 = 0;
                        break;
                    }
                }
                if (i8 != 0) {
                    d5.i iVar = d5.i.f21222o;
                    if (i9 > 0) {
                        iVar = this.f4478k.j(i9);
                    }
                    oVar.getClass();
                    iVar.i();
                    synchronized (((p) oVar.f4440n)) {
                        vVarArr = (v[]) ((p) oVar.f4440n).f4451m.values().toArray(new v[((p) oVar.f4440n).f4451m.size()]);
                        ((p) oVar.f4440n).f4455q = true;
                    }
                    for (v vVar : vVarArr) {
                        if (vVar.f4494c > p5 && vVar.g()) {
                            vVar.j(5);
                            ((p) oVar.f4440n).l(vVar.f4494c);
                        }
                    }
                    return;
                }
                f.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(p6));
                throw null;
            }
            f.c("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        f.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i6));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00de, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r3.f4404d);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList p(int i6, short s4, byte b2, int i7) {
        int e;
        r rVar = this.f4479l;
        rVar.f4475o = i6;
        rVar.f4472l = i6;
        rVar.f4476p = s4;
        rVar.f4473m = b2;
        rVar.f4474n = i7;
        while (true) {
            c cVar = this.f4481n;
            d5.q qVar = cVar.f4402b;
            boolean a6 = qVar.a();
            ArrayList arrayList = cVar.f4401a;
            if (!a6) {
                byte g = qVar.g();
                int i8 = g & 255;
                if (i8 != 128) {
                    if ((g & 128) == 128) {
                        e = cVar.e(i8, 127);
                        int i9 = e - 1;
                        if (i9 >= 0) {
                            b[] bVarArr = e.f4413a;
                            if (i9 <= bVarArr.length - 1) {
                                arrayList.add(bVarArr[i9]);
                            }
                        }
                        int length = cVar.f4405f + 1 + (i9 - e.f4413a.length);
                        if (length < 0) {
                            break;
                        }
                        b[] bVarArr2 = cVar.e;
                        if (length >= bVarArr2.length) {
                            break;
                        }
                        arrayList.add(bVarArr2[length]);
                    } else if (i8 == 64) {
                        d5.i d6 = cVar.d();
                        e.a(d6);
                        cVar.c(new b(d6, cVar.d()));
                    } else if ((g & 64) == 64) {
                        cVar.c(new b(cVar.b(cVar.e(i8, 63) - 1), cVar.d()));
                    } else if ((g & 32) == 32) {
                        int e4 = cVar.e(i8, 31);
                        cVar.f4404d = e4;
                        if (e4 < 0 || e4 > cVar.f4403c) {
                            break;
                        }
                        int i10 = cVar.f4406h;
                        if (e4 < i10) {
                            if (e4 == 0) {
                                Arrays.fill(cVar.e, (Object) null);
                                cVar.f4405f = cVar.e.length - 1;
                                cVar.g = 0;
                                cVar.f4406h = 0;
                            } else {
                                cVar.a(i10 - e4);
                            }
                        }
                    } else if (i8 != 16 && i8 != 0) {
                        arrayList.add(new b(cVar.b(cVar.e(i8, 15) - 1), cVar.d()));
                    } else {
                        d5.i d7 = cVar.d();
                        e.a(d7);
                        arrayList.add(new b(d7, cVar.d()));
                    }
                } else {
                    throw new IOException("index == 0");
                }
            } else {
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                return arrayList2;
            }
        }
        throw new IOException(Up.j(e, "Header index too large "));
    }

    public final void y(o oVar, int i6, byte b2, int i7) {
        boolean z5;
        short s4;
        if (i7 != 0) {
            if ((b2 & 1) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((b2 & 8) != 0) {
                s4 = (short) (this.f4478k.g() & 255);
            } else {
                s4 = 0;
            }
            if ((b2 & 32) != 0) {
                d5.q qVar = this.f4478k;
                qVar.p();
                qVar.g();
                oVar.getClass();
                i6 -= 5;
            }
            ArrayList p5 = p(a(i6, b2, s4), s4, b2, i7);
            ((p) oVar.f4440n).getClass();
            if (i7 != 0 && (i7 & 1) == 0) {
                p pVar = (p) oVar.f4440n;
                pVar.getClass();
                try {
                    pVar.j(new j(pVar, new Object[]{pVar.f4452n, Integer.valueOf(i7)}, i7, p5, z5));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (((p) oVar.f4440n)) {
                try {
                    v c6 = ((p) oVar.f4440n).c(i7);
                    if (c6 == null) {
                        p pVar2 = (p) oVar.f4440n;
                        if (pVar2.f4455q) {
                            return;
                        }
                        if (i7 <= pVar2.f4453o) {
                            return;
                        }
                        if (i7 % 2 == pVar2.f4454p % 2) {
                            return;
                        }
                        v vVar = new v(i7, (p) oVar.f4440n, false, z5, U4.b.s(p5));
                        p pVar3 = (p) oVar.f4440n;
                        pVar3.f4453o = i7;
                        pVar3.f4451m.put(Integer.valueOf(i7), vVar);
                        p.f4442G.execute(new o(oVar, new Object[]{((p) oVar.f4440n).f4452n, Integer.valueOf(i7)}, vVar));
                        return;
                    }
                    c6.i(U4.b.s(p5), z5);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }
}

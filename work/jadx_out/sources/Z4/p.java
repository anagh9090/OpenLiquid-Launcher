package Z4;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class p implements Closeable, AutoCloseable {

    /* renamed from: G, reason: collision with root package name */
    public static final ThreadPoolExecutor f4442G;

    /* renamed from: A, reason: collision with root package name */
    public final E1.h f4443A;

    /* renamed from: B, reason: collision with root package name */
    public final E1.h f4444B;

    /* renamed from: C, reason: collision with root package name */
    public final Socket f4445C;

    /* renamed from: D, reason: collision with root package name */
    public final w f4446D;

    /* renamed from: E, reason: collision with root package name */
    public final o f4447E;

    /* renamed from: F, reason: collision with root package name */
    public final LinkedHashSet f4448F;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4449k;

    /* renamed from: l, reason: collision with root package name */
    public final m f4450l;

    /* renamed from: n, reason: collision with root package name */
    public final String f4452n;

    /* renamed from: o, reason: collision with root package name */
    public int f4453o;

    /* renamed from: p, reason: collision with root package name */
    public int f4454p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4455q;

    /* renamed from: r, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f4456r;

    /* renamed from: s, reason: collision with root package name */
    public final ThreadPoolExecutor f4457s;

    /* renamed from: t, reason: collision with root package name */
    public final z f4458t;

    /* renamed from: z, reason: collision with root package name */
    public long f4464z;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f4451m = new LinkedHashMap();

    /* renamed from: u, reason: collision with root package name */
    public long f4459u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f4460v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f4461w = 0;

    /* renamed from: x, reason: collision with root package name */
    public long f4462x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f4463y = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = U4.b.f3586a;
        f4442G = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new U4.a("OkHttp Http2Connection", true));
    }

    public p(D1.m mVar) {
        int i6;
        E1.h hVar = new E1.h(3, false);
        this.f4443A = hVar;
        E1.h hVar2 = new E1.h(3, false);
        this.f4444B = hVar2;
        this.f4448F = new LinkedHashSet();
        this.f4458t = z.f4516a;
        boolean z5 = mVar.f873l;
        this.f4449k = z5;
        this.f4450l = (m) mVar.f878q;
        if (z5) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        this.f4454p = i6;
        if (z5) {
            this.f4454p = i6 + 2;
        }
        if (z5) {
            hVar.j(7, 16777216);
        }
        String str = (String) mVar.f874m;
        this.f4452n = str;
        byte[] bArr = U4.b.f3586a;
        Locale locale = Locale.US;
        this.f4456r = new ScheduledThreadPoolExecutor(1, new U4.a(AbstractC1854a.o("OkHttp ", str, " Writer"), false));
        this.f4457s = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new U4.a(AbstractC1854a.o("OkHttp ", str, " Push Observer"), true));
        hVar2.j(7, 65535);
        hVar2.j(5, 16384);
        this.f4464z = hVar2.h();
        this.f4445C = (Socket) mVar.f875n;
        this.f4446D = new w((d5.p) mVar.f877p, z5);
        this.f4447E = new o(this, new s((d5.q) mVar.f876o, z5));
    }

    public final void A(int i6, int i7) {
        try {
            this.f4456r.execute(new g(this, new Object[]{this.f4452n, Integer.valueOf(i6)}, i6, i7));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void B(int i6, long j6) {
        try {
            this.f4456r.execute(new h(this, new Object[]{this.f4452n, Integer.valueOf(i6)}, i6, j6));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void a(int i6, int i7, IOException iOException) {
        v[] vVarArr;
        try {
            p(i6);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.f4451m.isEmpty()) {
                    vVarArr = (v[]) this.f4451m.values().toArray(new v[this.f4451m.size()]);
                    this.f4451m.clear();
                } else {
                    vVarArr = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVarArr != null) {
            for (v vVar : vVarArr) {
                try {
                    vVar.c(i7, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f4446D.close();
        } catch (IOException unused3) {
        }
        try {
            this.f4445C.close();
        } catch (IOException unused4) {
        }
        this.f4456r.shutdown();
        this.f4457s.shutdown();
    }

    public final synchronized v c(int i6) {
        return (v) this.f4451m.get(Integer.valueOf(i6));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(1, 6, null);
    }

    public final void flush() {
        this.f4446D.flush();
    }

    public final synchronized int g() {
        int i6;
        E1.h hVar = this.f4444B;
        if ((hVar.f1070k & 16) != 0) {
            i6 = ((int[]) hVar.f1071l)[4];
        } else {
            i6 = Integer.MAX_VALUE;
        }
        return i6;
    }

    public final synchronized void j(R0.c cVar) {
        if (!this.f4455q) {
            this.f4457s.execute(cVar);
        }
    }

    public final synchronized v l(int i6) {
        v vVar;
        vVar = (v) this.f4451m.remove(Integer.valueOf(i6));
        notifyAll();
        return vVar;
    }

    public final void p(int i6) {
        synchronized (this.f4446D) {
            synchronized (this) {
                if (this.f4455q) {
                    return;
                }
                this.f4455q = true;
                this.f4446D.j(U4.b.f3586a, this.f4453o, i6);
            }
        }
    }

    public final synchronized void y(long j6) {
        long j7 = this.f4463y + j6;
        this.f4463y = j7;
        if (j7 >= this.f4443A.h() / 2) {
            B(0, this.f4463y);
            this.f4463y = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.f4446D.f4506n);
        r6 = r3;
        r8.f4464z -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i6, boolean z5, d5.f fVar, long j6) {
        int min;
        long j7;
        boolean z6;
        if (j6 == 0) {
            this.f4446D.c(z5, i6, fVar, 0);
            return;
        }
        loop0: while (j6 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j8 = this.f4464z;
                            if (j8 > 0) {
                                break;
                            } else if (!this.f4451m.containsKey(Integer.valueOf(i6))) {
                                break loop0;
                            } else {
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j6 -= j7;
            w wVar = this.f4446D;
            if (z5 && j6 == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            wVar.c(z6, i6, fVar, min);
        }
    }
}

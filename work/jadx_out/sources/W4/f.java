package W4;

import B3.l;
import T4.C0120a;
import T4.C0131l;
import T4.K;
import T4.r;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class f {
    public static final ThreadPoolExecutor g;

    /* renamed from: a, reason: collision with root package name */
    public final int f3973a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3974b;

    /* renamed from: c, reason: collision with root package name */
    public final l f3975c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f3976d;
    public final f5.h e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3977f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = U4.b.f3586a;
        g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new U4.a("OkHttp ConnectionPool", true));
    }

    public f() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f3975c = new l(3, this);
        this.f3976d = new ArrayDeque();
        this.e = new f5.h(19);
        this.f3973a = 5;
        this.f3974b = timeUnit.toNanos(5L);
    }

    public final long a(long j6) {
        synchronized (this) {
            try {
                Iterator it = this.f3976d.iterator();
                e eVar = null;
                long j7 = Long.MIN_VALUE;
                int i6 = 0;
                int i7 = 0;
                while (it.hasNext()) {
                    e eVar2 = (e) it.next();
                    if (c(eVar2, j6) > 0) {
                        i7++;
                    } else {
                        i6++;
                        long j8 = j6 - eVar2.f3972q;
                        if (j8 > j7) {
                            eVar = eVar2;
                            j7 = j8;
                        }
                    }
                }
                long j9 = this.f3974b;
                if (j7 < j9 && i6 <= this.f3973a) {
                    if (i6 > 0) {
                        return j9 - j7;
                    }
                    if (i7 > 0) {
                        return j9;
                    }
                    this.f3977f = false;
                    return -1L;
                }
                this.f3976d.remove(eVar);
                U4.b.d(eVar.e);
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(K k5, IOException iOException) {
        if (k5.f3360b.type() != Proxy.Type.DIRECT) {
            C0120a c0120a = k5.f3359a;
            c0120a.g.connectFailed(c0120a.f3369a.l(), k5.f3360b.address(), iOException);
        }
        f5.h hVar = this.e;
        synchronized (hVar) {
            ((LinkedHashSet) hVar.f21401l).add(k5);
        }
    }

    public final int c(e eVar, long j6) {
        ArrayList arrayList = eVar.f3971p;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                a5.j.f4708a.n(((j) reference).f3987a, "A connection to " + eVar.f3960c.f3359a.f3369a + " was leaked. Did you forget to close a response body?");
                arrayList.remove(i6);
                eVar.f3966k = true;
                if (arrayList.isEmpty()) {
                    eVar.f3972q = j6 - this.f3974b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0006, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(C0120a c0120a, k kVar, ArrayList arrayList, boolean z5) {
        e eVar;
        Iterator it = this.f3976d.iterator();
        while (true) {
            int i6 = 0;
            if (!it.hasNext()) {
                return false;
            }
            eVar = (e) it.next();
            if (!z5 || eVar.f3963h != null) {
                if (eVar.f3971p.size() < eVar.f3970o && !eVar.f3966k) {
                    C0131l c0131l = C0131l.f3435c;
                    K k5 = eVar.f3960c;
                    C0120a c0120a2 = k5.f3359a;
                    c0131l.getClass();
                    if (c0120a2.a(c0120a)) {
                        r rVar = c0120a.f3369a;
                        if (rVar.f3456d.equals(k5.f3359a.f3369a.f3456d)) {
                            break;
                        }
                        if (eVar.f3963h != null && arrayList != null) {
                            int size = arrayList.size();
                            while (true) {
                                if (i6 < size) {
                                    K k6 = (K) arrayList.get(i6);
                                    Proxy.Type type = k6.f3360b.type();
                                    Proxy.Type type2 = Proxy.Type.DIRECT;
                                    if (type == type2 && k5.f3360b.type() == type2) {
                                        if (k5.f3361c.equals(k6.f3361c)) {
                                            if (c0120a.f3375i == c5.c.f6752a && eVar.k(rVar)) {
                                                try {
                                                    c0120a.f3376j.a(rVar.f3456d, eVar.f3962f.f3441c);
                                                    break;
                                                } catch (SSLPeerUnverifiedException unused) {
                                                }
                                            }
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (kVar.f3994i == null) {
            kVar.f3994i = eVar;
            eVar.f3971p.add(new j(kVar, kVar.f3992f));
            return true;
        }
        throw new IllegalStateException();
    }
}

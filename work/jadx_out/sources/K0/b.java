package K0;

import D.w;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f1810v = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Context f1812l;

    /* renamed from: m, reason: collision with root package name */
    public final J0.b f1813m;

    /* renamed from: n, reason: collision with root package name */
    public final g2.e f1814n;

    /* renamed from: o, reason: collision with root package name */
    public final WorkDatabase f1815o;

    /* renamed from: r, reason: collision with root package name */
    public final List f1818r;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f1817q = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f1816p = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public final HashSet f1819s = new HashSet();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f1820t = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public PowerManager.WakeLock f1811k = null;

    /* renamed from: u, reason: collision with root package name */
    public final Object f1821u = new Object();

    static {
        J0.n.e("Processor");
    }

    public b(Context context, J0.b bVar, g2.e eVar, WorkDatabase workDatabase, List list) {
        this.f1812l = context;
        this.f1813m = bVar;
        this.f1814n = eVar;
        this.f1815o = workDatabase;
        this.f1818r = list;
    }

    public static boolean c(String str, n nVar) {
        boolean z5;
        if (nVar != null) {
            nVar.f1856C = true;
            nVar.h();
            W2.a aVar = nVar.f1855B;
            if (aVar != null) {
                z5 = aVar.isDone();
                nVar.f1855B.cancel(true);
            } else {
                z5 = false;
            }
            ListenableWorker listenableWorker = nVar.f1862p;
            if (listenableWorker != null && !z5) {
                listenableWorker.stop();
            } else {
                Objects.toString(nVar.f1861o);
                J0.n c6 = J0.n.c();
                int i6 = n.f1853D;
                c6.a(new Throwable[0]);
            }
            J0.n.c().a(new Throwable[0]);
            return true;
        }
        J0.n.c().a(new Throwable[0]);
        return false;
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        synchronized (this.f1821u) {
            try {
                this.f1817q.remove(str);
                int i6 = 0;
                J0.n.c().a(new Throwable[0]);
                ArrayList arrayList = this.f1820t;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((a) obj).a(str, z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(a aVar) {
        synchronized (this.f1821u) {
            this.f1820t.add(aVar);
        }
    }

    public final boolean d(String str) {
        boolean contains;
        synchronized (this.f1821u) {
            contains = this.f1819s.contains(str);
        }
        return contains;
    }

    public final boolean e(String str) {
        boolean z5;
        synchronized (this.f1821u) {
            try {
                if (!this.f1817q.containsKey(str) && !this.f1816p.containsKey(str)) {
                    z5 = false;
                }
                z5 = true;
            } finally {
            }
        }
        return z5;
    }

    public final void f(a aVar) {
        synchronized (this.f1821u) {
            this.f1820t.remove(aVar);
        }
    }

    public final void g(String str, J0.h hVar) {
        synchronized (this.f1821u) {
            try {
                J0.n.c().d(new Throwable[0]);
                n nVar = (n) this.f1817q.remove(str);
                if (nVar != null) {
                    if (this.f1811k == null) {
                        PowerManager.WakeLock a6 = R0.l.a(this.f1812l, "ProcessorForegroundLck");
                        this.f1811k = a6;
                        a6.acquire();
                    }
                    this.f1816p.put(str, nVar);
                    Intent c6 = P0.a.c(this.f1812l, str, hVar);
                    Context context = this.f1812l;
                    if (Build.VERSION.SDK_INT >= 26) {
                        w.r(context, c6);
                    } else {
                        context.startService(c6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [K0.n, java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, S0.k] */
    public final boolean h(String str, g2.e eVar) {
        synchronized (this.f1821u) {
            try {
                if (e(str)) {
                    J0.n.c().a(new Throwable[0]);
                    return false;
                }
                Context context = this.f1812l;
                J0.b bVar = this.f1813m;
                g2.e eVar2 = this.f1814n;
                WorkDatabase workDatabase = this.f1815o;
                g2.e eVar3 = new g2.e(3);
                Context applicationContext = context.getApplicationContext();
                List list = this.f1818r;
                if (eVar == null) {
                    eVar = eVar3;
                }
                ?? obj = new Object();
                obj.f1864r = new J0.j();
                obj.f1854A = new Object();
                obj.f1855B = null;
                obj.f1857k = applicationContext;
                obj.f1863q = eVar2;
                obj.f1866t = this;
                obj.f1858l = str;
                obj.f1859m = list;
                obj.f1860n = eVar;
                obj.f1862p = null;
                obj.f1865s = bVar;
                obj.f1867u = workDatabase;
                obj.f1868v = workDatabase.t();
                obj.f1869w = workDatabase.o();
                obj.f1870x = workDatabase.u();
                S0.k kVar = obj.f1854A;
                B3.g gVar = new B3.g(2);
                gVar.f558l = this;
                gVar.f559m = str;
                gVar.f560n = kVar;
                kVar.a(gVar, (T0.b) this.f1814n.f21499n);
                this.f1817q.put(str, obj);
                ((R0.j) this.f1814n.f21497l).execute(obj);
                J0.n.c().a(new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.f1821u) {
            try {
                if (this.f1816p.isEmpty()) {
                    Context context = this.f1812l;
                    int i6 = P0.a.f2385t;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f1812l.startService(intent);
                    } catch (Throwable th) {
                        J0.n.c().b(th);
                    }
                    PowerManager.WakeLock wakeLock = this.f1811k;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f1811k = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean j(String str) {
        boolean c6;
        synchronized (this.f1821u) {
            J0.n.c().a(new Throwable[0]);
            c6 = c(str, (n) this.f1816p.remove(str));
        }
        return c6;
    }

    public final boolean k(String str) {
        boolean c6;
        synchronized (this.f1821u) {
            J0.n.c().a(new Throwable[0]);
            c6 = c(str, (n) this.f1817q.remove(str));
        }
        return c6;
    }
}

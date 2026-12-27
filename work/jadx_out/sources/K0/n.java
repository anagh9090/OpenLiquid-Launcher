package K0;

import J0.t;
import R0.p;
import R0.q;
import android.content.Context;
import android.database.Cursor;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import k0.AbstractC1854a;
import m3.C1956d;
import x0.C2230j;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f1853D = 0;

    /* renamed from: A, reason: collision with root package name */
    public S0.k f1854A;

    /* renamed from: B, reason: collision with root package name */
    public W2.a f1855B;

    /* renamed from: C, reason: collision with root package name */
    public volatile boolean f1856C;

    /* renamed from: k, reason: collision with root package name */
    public Context f1857k;

    /* renamed from: l, reason: collision with root package name */
    public String f1858l;

    /* renamed from: m, reason: collision with root package name */
    public List f1859m;

    /* renamed from: n, reason: collision with root package name */
    public g2.e f1860n;

    /* renamed from: o, reason: collision with root package name */
    public Q0.i f1861o;

    /* renamed from: p, reason: collision with root package name */
    public ListenableWorker f1862p;

    /* renamed from: q, reason: collision with root package name */
    public g2.e f1863q;

    /* renamed from: r, reason: collision with root package name */
    public J0.m f1864r;

    /* renamed from: s, reason: collision with root package name */
    public J0.b f1865s;

    /* renamed from: t, reason: collision with root package name */
    public b f1866t;

    /* renamed from: u, reason: collision with root package name */
    public WorkDatabase f1867u;

    /* renamed from: v, reason: collision with root package name */
    public Q0.j f1868v;

    /* renamed from: w, reason: collision with root package name */
    public m2.h f1869w;

    /* renamed from: x, reason: collision with root package name */
    public g2.g f1870x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f1871y;

    /* renamed from: z, reason: collision with root package name */
    public String f1872z;

    static {
        J0.n.e("WorkerWrapper");
    }

    public final void a(J0.m mVar) {
        boolean z5;
        if (mVar instanceof J0.l) {
            J0.n.c().d(new Throwable[0]);
            if (this.f1861o.c()) {
                d();
                return;
            }
            m2.h hVar = this.f1869w;
            String str = this.f1858l;
            Q0.j jVar = this.f1868v;
            WorkDatabase workDatabase = this.f1867u;
            workDatabase.c();
            try {
                jVar.l(3, str);
                jVar.j(str, ((J0.l) this.f1864r).f1769a);
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList Q5 = hVar.Q(str);
                int size = Q5.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = Q5.get(i6);
                    i6++;
                    String str2 = (String) obj;
                    if (jVar.e(str2) == 5) {
                        s0.n g = s0.n.g(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                        if (str2 == null) {
                            g.h(1);
                        } else {
                            g.f(1, str2);
                        }
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) hVar.f22687l;
                        workDatabase_Impl.b();
                        Cursor l2 = workDatabase_Impl.l(g);
                        try {
                            if (l2.moveToFirst() && l2.getInt(0) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                J0.n.c().d(new Throwable[0]);
                                jVar.l(1, str2);
                                jVar.k(str2, currentTimeMillis);
                            }
                        } finally {
                            l2.close();
                            g.j();
                        }
                    }
                }
                workDatabase.m();
                workDatabase.j();
                e(false);
                return;
            } catch (Throwable th) {
                workDatabase.j();
                e(false);
                throw th;
            }
        }
        if (mVar instanceof J0.k) {
            J0.n.c().d(new Throwable[0]);
            c();
            return;
        }
        J0.n.c().d(new Throwable[0]);
        if (this.f1861o.c()) {
            d();
        } else {
            g();
        }
    }

    public final void b() {
        boolean h6 = h();
        String str = this.f1858l;
        WorkDatabase workDatabase = this.f1867u;
        if (!h6) {
            workDatabase.c();
            try {
                int e = this.f1868v.e(str);
                C1956d s4 = workDatabase.s();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) s4.f22832l;
                workDatabase_Impl.b();
                Q0.e eVar = (Q0.e) s4.f22834n;
                C2230j a6 = eVar.a();
                if (str == null) {
                    a6.h(1);
                } else {
                    a6.f(1, str);
                }
                workDatabase_Impl.c();
                try {
                    a6.c();
                    workDatabase_Impl.m();
                    if (e == 0) {
                        e(false);
                    } else if (e == 2) {
                        a(this.f1864r);
                    } else if (!AbstractC1854a.d(e)) {
                        c();
                    }
                    workDatabase.m();
                    workDatabase.j();
                } finally {
                    workDatabase_Impl.j();
                    eVar.c(a6);
                }
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            }
        }
        List list = this.f1859m;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).b(str);
            }
            d.a(this.f1865s, workDatabase, list);
        }
    }

    public final void c() {
        String str = this.f1858l;
        Q0.j jVar = this.f1868v;
        WorkDatabase workDatabase = this.f1867u;
        workDatabase.c();
        try {
            jVar.l(1, str);
            jVar.k(str, System.currentTimeMillis());
            jVar.i(str, -1L);
            workDatabase.m();
        } finally {
            workDatabase.j();
            e(true);
        }
    }

    public final void d() {
        String str = this.f1858l;
        Q0.j jVar = this.f1868v;
        WorkDatabase workDatabase = this.f1867u;
        workDatabase.c();
        try {
            jVar.k(str, System.currentTimeMillis());
            jVar.l(1, str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVar.f2692a;
            workDatabase_Impl.b();
            Q0.e eVar = (Q0.e) jVar.g;
            C2230j a6 = eVar.a();
            if (str == null) {
                a6.h(1);
            } else {
                a6.f(1, str);
            }
            workDatabase_Impl.c();
            try {
                a6.c();
                workDatabase_Impl.m();
                workDatabase_Impl.j();
                eVar.c(a6);
                jVar.i(str, -1L);
                workDatabase.m();
            } catch (Throwable th) {
                workDatabase_Impl.j();
                eVar.c(a6);
                throw th;
            }
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x005a, B:17:0x005e, B:19:0x0062, B:21:0x0068, B:22:0x006e, B:30:0x007b, B:32:0x007c, B:38:0x0090, B:39:0x0096, B:24:0x006f, B:25:0x0077, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x005a, B:17:0x005e, B:19:0x0062, B:21:0x0068, B:22:0x006e, B:30:0x007b, B:32:0x007c, B:38:0x0090, B:39:0x0096, B:24:0x006f, B:25:0x0077, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z5) {
        boolean z6;
        ListenableWorker listenableWorker;
        b bVar;
        this.f1867u.c();
        try {
            Q0.j t5 = this.f1867u.t();
            t5.getClass();
            s0.n g = s0.n.g(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) t5.f2692a;
            workDatabase_Impl.b();
            Cursor l2 = workDatabase_Impl.l(g);
            try {
                if (l2.moveToFirst()) {
                    if (l2.getInt(0) != 0) {
                        z6 = true;
                        if (!z6) {
                            R0.g.a(this.f1857k, RescheduleReceiver.class, false);
                        }
                        if (z5) {
                            this.f1868v.l(1, this.f1858l);
                            this.f1868v.i(this.f1858l, -1L);
                        }
                        if (this.f1861o != null && (listenableWorker = this.f1862p) != null && listenableWorker.isRunInForeground()) {
                            bVar = this.f1866t;
                            String str = this.f1858l;
                            synchronized (bVar.f1821u) {
                                bVar.f1816p.remove(str);
                                bVar.i();
                            }
                        }
                        this.f1867u.m();
                        this.f1867u.j();
                        this.f1854A.j(Boolean.valueOf(z5));
                    }
                }
                z6 = false;
                if (!z6) {
                }
                if (z5) {
                }
                if (this.f1861o != null) {
                    bVar = this.f1866t;
                    String str2 = this.f1858l;
                    synchronized (bVar.f1821u) {
                    }
                }
                this.f1867u.m();
                this.f1867u.j();
                this.f1854A.j(Boolean.valueOf(z5));
            } finally {
                l2.close();
                g.j();
            }
        } catch (Throwable th) {
            this.f1867u.j();
            throw th;
        }
    }

    public final void f() {
        if (this.f1868v.e(this.f1858l) == 2) {
            J0.n.c().a(new Throwable[0]);
            e(true);
        } else {
            J0.n.c().a(new Throwable[0]);
            e(false);
        }
    }

    public final void g() {
        String str = this.f1858l;
        WorkDatabase workDatabase = this.f1867u;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (!linkedList.isEmpty()) {
                String str2 = (String) linkedList.remove();
                Q0.j jVar = this.f1868v;
                if (jVar.e(str2) != 6) {
                    jVar.l(4, str2);
                }
                linkedList.addAll(this.f1869w.Q(str2));
            }
            this.f1868v.j(str, ((J0.j) this.f1864r).f1768a);
            workDatabase.m();
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    public final boolean h() {
        if (!this.f1856C) {
            return false;
        }
        J0.n.c().a(new Throwable[0]);
        if (this.f1868v.e(this.f1858l) == 0) {
            e(false);
            return true;
        }
        e(!AbstractC1854a.d(r0));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        if (r0 != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, S0.k, S0.i] */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.work.WorkerParameters, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        J0.i iVar;
        J0.g a6;
        boolean z5;
        g2.g gVar = this.f1870x;
        String str = this.f1858l;
        ArrayList J2 = gVar.J(str);
        this.f1871y = J2;
        StringBuilder p5 = AbstractC1854a.p("Work [ id=", str, ", tags={ ");
        int size = J2.size();
        boolean z6 = true;
        int i6 = 0;
        while (i6 < size) {
            Object obj = J2.get(i6);
            i6++;
            String str2 = (String) obj;
            if (z6) {
                z6 = false;
            } else {
                p5.append(", ");
            }
            p5.append(str2);
        }
        p5.append(" } ]");
        this.f1872z = p5.toString();
        Q0.j jVar = this.f1868v;
        if (!h()) {
            WorkDatabase workDatabase = this.f1867u;
            workDatabase.c();
            try {
                Q0.i h6 = jVar.h(str);
                this.f1861o = h6;
                if (h6 == null) {
                    J0.n.c().b(new Throwable[0]);
                    e(false);
                    workDatabase.m();
                    return;
                }
                if (h6.f2677b != 1) {
                    f();
                    workDatabase.m();
                    J0.n c6 = J0.n.c();
                    String str3 = this.f1861o.f2678c;
                    c6.a(new Throwable[0]);
                    return;
                }
                if (!h6.c()) {
                    Q0.i iVar2 = this.f1861o;
                    if (iVar2.f2677b == 1 && iVar2.f2684k > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                Q0.i iVar3 = this.f1861o;
                if (iVar3.f2687n != 0 && currentTimeMillis < iVar3.a()) {
                    J0.n c7 = J0.n.c();
                    String str4 = this.f1861o.f2678c;
                    c7.a(new Throwable[0]);
                    e(true);
                    workDatabase.m();
                    return;
                }
                workDatabase.m();
                workDatabase.j();
                boolean c8 = this.f1861o.c();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVar.f2692a;
                J0.b bVar = this.f1865s;
                if (c8) {
                    a6 = this.f1861o.e;
                } else {
                    P2.e eVar = bVar.f1748d;
                    String str5 = this.f1861o.f2679d;
                    eVar.getClass();
                    int i7 = J0.i.f1767a;
                    try {
                        iVar = (J0.i) Class.forName(str5).newInstance();
                    } catch (Exception e) {
                        J0.n c9 = J0.n.c();
                        Throwable[] thArr = {e};
                        int i8 = J0.i.f1767a;
                        c9.b(thArr);
                        iVar = null;
                    }
                    if (iVar == null) {
                        J0.n c10 = J0.n.c();
                        String str6 = this.f1861o.f2679d;
                        c10.b(new Throwable[0]);
                        g();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f1861o.e);
                    s0.n g = s0.n.g(1, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    if (str == null) {
                        g.h(1);
                    } else {
                        g.f(1, str);
                    }
                    workDatabase_Impl.b();
                    Cursor l2 = workDatabase_Impl.l(g);
                    try {
                        ArrayList arrayList2 = new ArrayList(l2.getCount());
                        while (l2.moveToNext()) {
                            arrayList2.add(J0.g.a(l2.getBlob(0)));
                        }
                        l2.close();
                        g.j();
                        arrayList.addAll(arrayList2);
                        a6 = iVar.a(arrayList);
                    } catch (Throwable th) {
                        l2.close();
                        g.j();
                        throw th;
                    }
                }
                UUID fromString = UUID.fromString(str);
                ArrayList arrayList3 = this.f1871y;
                int i9 = this.f1861o.f2684k;
                ExecutorService executorService = bVar.f1745a;
                g2.e eVar2 = this.f1863q;
                q qVar = new q(workDatabase, eVar2);
                p pVar = new p(workDatabase, this.f1866t, eVar2);
                ?? obj2 = new Object();
                obj2.f6585a = fromString;
                obj2.f6586b = a6;
                obj2.f6587c = new HashSet(arrayList3);
                obj2.f6588d = this.f1860n;
                obj2.e = i9;
                obj2.f6589f = executorService;
                obj2.g = eVar2;
                t tVar = bVar.f1747c;
                obj2.f6590h = tVar;
                obj2.f6591i = qVar;
                obj2.f6592j = pVar;
                if (this.f1862p == null) {
                    this.f1862p = tVar.a(this.f1857k, this.f1861o.f2678c, obj2);
                }
                ListenableWorker listenableWorker = this.f1862p;
                if (listenableWorker == null) {
                    J0.n c11 = J0.n.c();
                    String str7 = this.f1861o.f2678c;
                    c11.b(new Throwable[0]);
                    g();
                    return;
                }
                boolean z7 = false;
                if (listenableWorker.isUsed()) {
                    J0.n c12 = J0.n.c();
                    String str8 = this.f1861o.f2678c;
                    c12.b(new Throwable[0]);
                    g();
                    return;
                }
                this.f1862p.setUsed();
                workDatabase.c();
                try {
                    if (jVar.e(str) == 1) {
                        jVar.l(2, str);
                        workDatabase_Impl.b();
                        Q0.e eVar3 = (Q0.e) jVar.f2696f;
                        C2230j a7 = eVar3.a();
                        if (str == null) {
                            a7.h(1);
                        } else {
                            a7.f(1, str);
                        }
                        workDatabase_Impl.c();
                        try {
                            a7.c();
                            workDatabase_Impl.m();
                            workDatabase_Impl.j();
                            eVar3.c(a7);
                            z7 = true;
                        } catch (Throwable th2) {
                            workDatabase_Impl.j();
                            eVar3.c(a7);
                            throw th2;
                        }
                    }
                    workDatabase.m();
                    if (z7) {
                        if (!h()) {
                            ?? obj3 = new Object();
                            R0.n nVar = new R0.n(this.f1857k, this.f1861o, this.f1862p, pVar, this.f1863q);
                            ((T0.b) eVar2.f21499n).execute(nVar);
                            S0.k kVar = nVar.f2886k;
                            kVar.a(new B3.g(this, kVar, obj3, 3), (T0.b) eVar2.f21499n);
                            obj3.a(new A1.d(this, (S0.k) obj3, this.f1872z), (R0.j) eVar2.f21497l);
                            return;
                        }
                        return;
                    }
                    f();
                } catch (Throwable th3) {
                    throw th3;
                }
            } finally {
                workDatabase.j();
            }
        }
    }
}

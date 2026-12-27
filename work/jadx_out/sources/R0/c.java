package R0;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2864k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f2865l;

    public c(String str, Object[] objArr) {
        this.f2864k = 1;
        byte[] bArr = U4.b.f3586a;
        this.f2865l = String.format(Locale.US, str, objArr);
    }

    public static void a(K0.m mVar, String str) {
        WorkDatabase workDatabase = mVar.f1846m;
        Q0.j t5 = workDatabase.t();
        m2.h o5 = workDatabase.o();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int e = t5.e(str2);
            if (e != 3 && e != 4) {
                t5.l(6, str2);
            }
            linkedList.addAll(o5.Q(str2));
        }
        K0.b bVar = mVar.f1849p;
        synchronized (bVar.f1821u) {
            try {
                J0.n c6 = J0.n.c();
                int i6 = K0.b.f1810v;
                boolean z5 = false;
                c6.a(new Throwable[0]);
                bVar.f1819s.add(str);
                K0.n nVar = (K0.n) bVar.f1816p.remove(str);
                if (nVar != null) {
                    z5 = true;
                }
                if (nVar == null) {
                    nVar = (K0.n) bVar.f1817q.remove(str);
                }
                K0.b.c(str, nVar);
                if (z5) {
                    bVar.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = mVar.f1848o.iterator();
        while (it.hasNext()) {
            ((K0.c) it.next()).b(str);
        }
    }

    public abstract void b();

    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2864k) {
            case 0:
                m2.h hVar = (m2.h) this.f2865l;
                try {
                    c();
                    hVar.e0(J0.s.f1776c);
                    return;
                } catch (Throwable th) {
                    hVar.e0(new J0.p(th));
                    return;
                }
            default:
                String name = Thread.currentThread().getName();
                Thread.currentThread().setName((String) this.f2865l);
                try {
                    b();
                    return;
                } finally {
                    Thread.currentThread().setName(name);
                }
        }
    }

    public c() {
        this.f2864k = 0;
        this.f2865l = new m2.h(4);
    }
}

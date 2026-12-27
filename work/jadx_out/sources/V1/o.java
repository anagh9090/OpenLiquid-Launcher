package V1;

import W1.AbstractC0140e;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.Xs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;
import p2.C2004a;
import q2.C2026a;
import r.C2040f;
import r.C2044j;

/* loaded from: classes.dex */
public final class o implements U1.g, U1.h {

    /* renamed from: l, reason: collision with root package name */
    public final U1.c f3721l;

    /* renamed from: m, reason: collision with root package name */
    public final C0133b f3722m;

    /* renamed from: n, reason: collision with root package name */
    public final m2.h f3723n;

    /* renamed from: q, reason: collision with root package name */
    public final int f3726q;

    /* renamed from: r, reason: collision with root package name */
    public final y f3727r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3728s;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ C0135d f3732w;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedList f3720k = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final HashSet f3724o = new HashSet();

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f3725p = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f3729t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public T1.b f3730u = null;

    /* renamed from: v, reason: collision with root package name */
    public int f3731v = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public o(C0135d c0135d, U1.f fVar) {
        this.f3732w = c0135d;
        Looper looper = c0135d.f3702x.getLooper();
        g2.e a6 = fVar.a();
        A1.p pVar = new A1.p((C2040f) a6.f21497l, (String) a6.f21498m, (String) a6.f21499n);
        android.support.v4.media.session.i iVar = (android.support.v4.media.session.i) fVar.f3540m.f22687l;
        W1.w.e(iVar);
        U1.c c6 = iVar.c(fVar.f3538k, looper, pVar, fVar.f3541n, this, this);
        String str = fVar.f3539l;
        if (str != null && (c6 instanceof AbstractC0140e)) {
            ((AbstractC0140e) c6).f3857s = str;
        }
        if (str != null && (c6 instanceof j)) {
            AbstractC1854a.s(c6);
            throw null;
        }
        this.f3721l = c6;
        this.f3722m = fVar.f3542o;
        this.f3723n = new m2.h(10);
        this.f3726q = fVar.f3543p;
        if (c6.l()) {
            Context context = c0135d.f3693o;
            Xs xs = c0135d.f3702x;
            g2.e a7 = fVar.a();
            this.f3727r = new y(context, xs, new A1.p((C2040f) a7.f21497l, (String) a7.f21498m, (String) a7.f21499n));
            return;
        }
        this.f3727r = null;
    }

    @Override // U1.g
    public final void O(int i6) {
        Looper myLooper = Looper.myLooper();
        C0135d c0135d = this.f3732w;
        if (myLooper == c0135d.f3702x.getLooper()) {
            f(i6);
        } else {
            c0135d.f3702x.post(new G0.n(i6, 3, this));
        }
    }

    @Override // U1.g
    public final void Q() {
        Looper myLooper = Looper.myLooper();
        C0135d c0135d = this.f3732w;
        if (myLooper == c0135d.f3702x.getLooper()) {
            e();
        } else {
            c0135d.f3702x.post(new A3.h(16, this));
        }
    }

    public final void a(T1.b bVar) {
        HashSet hashSet = this.f3724o;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (W1.w.g(bVar, T1.b.f3175o)) {
                    this.f3721l.h();
                }
                throw null;
            }
            throw new ClassCastException();
        }
        hashSet.clear();
    }

    public final void b(Status status) {
        W1.w.a(this.f3732w.f3702x);
        c(status, null, false);
    }

    public final void c(Status status, RuntimeException runtimeException, boolean z5) {
        boolean z6;
        W1.w.a(this.f3732w.f3702x);
        boolean z7 = true;
        if (status != null) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (runtimeException != null) {
            z7 = false;
        }
        if (z6 != z7) {
            Iterator it = this.f3720k.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                if (!z5 || sVar.f3735a == 2) {
                    if (status != null) {
                        sVar.c(status);
                    } else {
                        sVar.d(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void d() {
        LinkedList linkedList = this.f3720k;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            s sVar = (s) arrayList.get(i6);
            if (this.f3721l.a()) {
                if (h(sVar)) {
                    linkedList.remove(sVar);
                }
            } else {
                return;
            }
        }
    }

    public final void e() {
        U1.c cVar = this.f3721l;
        C0135d c0135d = this.f3732w;
        W1.w.a(c0135d.f3702x);
        this.f3730u = null;
        a(T1.b.f3175o);
        if (this.f3728s) {
            Xs xs = c0135d.f3702x;
            C0133b c0133b = this.f3722m;
            xs.removeMessages(11, c0133b);
            c0135d.f3702x.removeMessages(9, c0133b);
            this.f3728s = false;
        }
        Iterator it = this.f3725p.values().iterator();
        while (it.hasNext()) {
            g2.g gVar = ((w) it.next()).f3748a;
            try {
                ((A1.p) ((D1.g) gVar.f21505m).f862c).D(cVar, new r2.g());
            } catch (DeadObjectException unused) {
                O(3);
                cVar.c("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        d();
        g();
    }

    public final void f(int i6) {
        C0135d c0135d = this.f3732w;
        W1.w.a(c0135d.f3702x);
        this.f3730u = null;
        this.f3728s = true;
        String j6 = this.f3721l.j();
        m2.h hVar = this.f3723n;
        hVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (j6 != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(j6);
        }
        hVar.f0(true, new Status(20, sb.toString(), null, null));
        Xs xs = c0135d.f3702x;
        C0133b c0133b = this.f3722m;
        xs.sendMessageDelayed(Message.obtain(xs, 9, c0133b), 5000L);
        Xs xs2 = c0135d.f3702x;
        xs2.sendMessageDelayed(Message.obtain(xs2, 11, c0133b), 120000L);
        ((SparseIntArray) c0135d.f3695q.f21504l).clear();
        Iterator it = this.f3725p.values().iterator();
        while (it.hasNext()) {
            ((w) it.next()).getClass();
        }
    }

    @Override // U1.h
    public final void f0(T1.b bVar) {
        l(bVar, null);
    }

    public final void g() {
        C0135d c0135d = this.f3732w;
        Xs xs = c0135d.f3702x;
        C0133b c0133b = this.f3722m;
        xs.removeMessages(12, c0133b);
        Xs xs2 = c0135d.f3702x;
        xs2.sendMessageDelayed(xs2.obtainMessage(12, c0133b), c0135d.f3689k);
    }

    public final boolean h(s sVar) {
        boolean z5;
        T1.d dVar;
        if (sVar != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            U1.c cVar = this.f3721l;
            sVar.f(this.f3723n, cVar.l());
            try {
                sVar.e(this);
                return true;
            } catch (DeadObjectException unused) {
                O(1);
                cVar.c("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            T1.d[] b2 = sVar.b(this);
            if (b2 != null && b2.length != 0) {
                T1.d[] g = this.f3721l.g();
                if (g == null) {
                    g = new T1.d[0];
                }
                C2044j c2044j = new C2044j(g.length);
                for (T1.d dVar2 : g) {
                    c2044j.put(dVar2.f3183k, Long.valueOf(dVar2.b()));
                }
                int length = b2.length;
                for (int i6 = 0; i6 < length; i6++) {
                    dVar = b2[i6];
                    Long l2 = (Long) c2044j.get(dVar.f3183k);
                    if (l2 == null || l2.longValue() < dVar.b()) {
                        break;
                    }
                }
            }
            dVar = null;
            if (dVar == null) {
                U1.c cVar2 = this.f3721l;
                sVar.f(this.f3723n, cVar2.l());
                try {
                    sVar.e(this);
                    return true;
                } catch (DeadObjectException unused2) {
                    O(1);
                    cVar2.c("DeadObjectException thrown while running ApiCallRunner.");
                }
            } else {
                new StringBuilder(this.f3721l.getClass().getName().length() + 77 + String.valueOf(dVar.f3183k).length());
                if (this.f3732w.f3703y && sVar.a(this)) {
                    p pVar = new p(this.f3722m, dVar);
                    int indexOf = this.f3729t.indexOf(pVar);
                    if (indexOf >= 0) {
                        p pVar2 = (p) this.f3729t.get(indexOf);
                        this.f3732w.f3702x.removeMessages(15, pVar2);
                        Xs xs = this.f3732w.f3702x;
                        Message obtain = Message.obtain(xs, 15, pVar2);
                        this.f3732w.getClass();
                        xs.sendMessageDelayed(obtain, 5000L);
                    } else {
                        this.f3729t.add(pVar);
                        Xs xs2 = this.f3732w.f3702x;
                        Message obtain2 = Message.obtain(xs2, 15, pVar);
                        this.f3732w.getClass();
                        xs2.sendMessageDelayed(obtain2, 5000L);
                        Xs xs3 = this.f3732w.f3702x;
                        Message obtain3 = Message.obtain(xs3, 16, pVar);
                        this.f3732w.getClass();
                        xs3.sendMessageDelayed(obtain3, 120000L);
                        T1.b bVar = new T1.b(2, null);
                        if (!i(bVar)) {
                            this.f3732w.c(bVar, this.f3726q);
                        }
                    }
                    return false;
                }
                sVar.d(new U1.k(dVar));
                return true;
            }
        }
        return true;
    }

    public final boolean i(T1.b bVar) {
        synchronized (C0135d.f3686B) {
            try {
                C0135d c0135d = this.f3732w;
                if (c0135d.f3699u != null && c0135d.f3700v.contains(this.f3722m)) {
                    m mVar = this.f3732w.f3699u;
                    int i6 = this.f3726q;
                    mVar.getClass();
                    B b2 = new B(bVar, i6);
                    AtomicReference atomicReference = mVar.f3714m;
                    while (true) {
                        if (atomicReference.compareAndSet(null, b2)) {
                            mVar.f3715n.post(new A1.d(mVar, b2, 23, false));
                            break;
                        }
                        if (atomicReference.get() != null) {
                            break;
                        }
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        C0135d c0135d = this.f3732w;
        W1.w.a(c0135d.f3702x);
        U1.c cVar = this.f3721l;
        if (!cVar.a() && !cVar.f()) {
            try {
                g2.g gVar = c0135d.f3695q;
                Context context = c0135d.f3693o;
                gVar.getClass();
                W1.w.e(context);
                int e = cVar.e();
                SparseIntArray sparseIntArray = (SparseIntArray) gVar.f21504l;
                int i6 = sparseIntArray.get(e, -1);
                if (i6 == -1) {
                    i6 = 0;
                    int i7 = 0;
                    while (true) {
                        if (i7 < sparseIntArray.size()) {
                            int keyAt = sparseIntArray.keyAt(i7);
                            if (keyAt > e && sparseIntArray.get(keyAt) == 0) {
                                break;
                            } else {
                                i7++;
                            }
                        } else {
                            i6 = -1;
                            break;
                        }
                    }
                    if (i6 == -1) {
                        i6 = ((T1.e) gVar.f21505m).c(context, e);
                    }
                    sparseIntArray.put(e, i6);
                }
                if (i6 != 0) {
                    T1.b bVar = new T1.b(i6, null);
                    new StringBuilder(cVar.getClass().getName().length() + 35 + bVar.toString().length());
                    l(bVar, null);
                    return;
                }
                D1.m mVar = new D1.m(c0135d, cVar, this.f3722m);
                if (cVar.l()) {
                    y yVar = this.f3727r;
                    W1.w.e(yVar);
                    C2026a c2026a = yVar.f3757q;
                    if (c2026a != null) {
                        c2026a.k();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(yVar));
                    A1.p pVar = yVar.f3756p;
                    pVar.f57p = valueOf;
                    Xs xs = yVar.f3753m;
                    Looper looper = xs.getLooper();
                    yVar.f3757q = (C2026a) yVar.f3754n.c(yVar.f3752l, looper, pVar, (C2004a) pVar.f56o, yVar, yVar);
                    yVar.f3758r = mVar;
                    Set set = yVar.f3755o;
                    if (set != null && !set.isEmpty()) {
                        C2026a c2026a2 = yVar.f3757q;
                        c2026a2.getClass();
                        c2026a2.i(new W1.l(c2026a2));
                    } else {
                        xs.post(new A3.h(18, yVar));
                    }
                }
                try {
                    cVar.i(mVar);
                } catch (SecurityException e4) {
                    l(new T1.b(10), e4);
                }
            } catch (IllegalStateException e6) {
                l(new T1.b(10), e6);
            }
        }
    }

    public final void k(s sVar) {
        W1.w.a(this.f3732w.f3702x);
        boolean a6 = this.f3721l.a();
        LinkedList linkedList = this.f3720k;
        if (a6) {
            if (h(sVar)) {
                g();
                return;
            } else {
                linkedList.add(sVar);
                return;
            }
        }
        linkedList.add(sVar);
        T1.b bVar = this.f3730u;
        if (bVar != null && bVar.f3177l != 0 && bVar.f3178m != null) {
            l(bVar, null);
        } else {
            j();
        }
    }

    public final void l(T1.b bVar, RuntimeException runtimeException) {
        C2026a c2026a;
        W1.w.a(this.f3732w.f3702x);
        y yVar = this.f3727r;
        if (yVar != null && (c2026a = yVar.f3757q) != null) {
            c2026a.k();
        }
        W1.w.a(this.f3732w.f3702x);
        this.f3730u = null;
        ((SparseIntArray) this.f3732w.f3695q.f21504l).clear();
        a(bVar);
        if ((this.f3721l instanceof Y1.d) && bVar.f3177l != 24) {
            C0135d c0135d = this.f3732w;
            c0135d.f3690l = true;
            Xs xs = c0135d.f3702x;
            xs.sendMessageDelayed(xs.obtainMessage(19), 300000L);
        }
        if (bVar.f3177l == 4) {
            b(C0135d.f3685A);
            return;
        }
        if (this.f3720k.isEmpty()) {
            this.f3730u = bVar;
            return;
        }
        if (runtimeException != null) {
            W1.w.a(this.f3732w.f3702x);
            c(null, runtimeException, false);
            return;
        }
        if (this.f3732w.f3703y) {
            c(C0135d.d(this.f3722m, bVar), null, true);
            if (!this.f3720k.isEmpty() && !i(bVar) && !this.f3732w.c(bVar, this.f3726q)) {
                if (bVar.f3177l == 18) {
                    this.f3728s = true;
                }
                if (this.f3728s) {
                    Xs xs2 = this.f3732w.f3702x;
                    Message obtain = Message.obtain(xs2, 9, this.f3722m);
                    this.f3732w.getClass();
                    xs2.sendMessageDelayed(obtain, 5000L);
                    return;
                }
                b(C0135d.d(this.f3722m, bVar));
                return;
            }
            return;
        }
        b(C0135d.d(this.f3722m, bVar));
    }

    public final void m() {
        W1.w.a(this.f3732w.f3702x);
        Status status = C0135d.f3688z;
        b(status);
        this.f3723n.f0(false, status);
        for (g gVar : (g[]) this.f3725p.keySet().toArray(new g[0])) {
            k(new z(gVar, new r2.g()));
        }
        a(new T1.b(4));
        U1.c cVar = this.f3721l;
        if (cVar.a()) {
            cVar.m(new I0.j(15, this));
        }
    }
}

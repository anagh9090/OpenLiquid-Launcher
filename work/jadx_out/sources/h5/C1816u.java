package h5;

import B1.C0031n;
import T4.InterfaceC0124e;
import com.google.android.gms.internal.ads.Up;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: h5.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1816u implements InterfaceC1799c {

    /* renamed from: k, reason: collision with root package name */
    public final L f21802k;

    /* renamed from: l, reason: collision with root package name */
    public final Object[] f21803l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC0124e f21804m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1806j f21805n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f21806o;

    /* renamed from: p, reason: collision with root package name */
    public T4.A f21807p;

    /* renamed from: q, reason: collision with root package name */
    public Throwable f21808q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21809r;

    public C1816u(L l2, Object[] objArr, InterfaceC0124e interfaceC0124e, InterfaceC1806j interfaceC1806j) {
        this.f21802k = l2;
        this.f21803l = objArr;
        this.f21804m = interfaceC0124e;
        this.f21805n = interfaceC1806j;
    }

    public final T4.A a() {
        T4.q qVar;
        T4.r rVar;
        L l2 = this.f21802k;
        Object[] objArr = this.f21803l;
        int length = objArr.length;
        U[] uArr = l2.f21754j;
        if (length == uArr.length) {
            J j6 = new J(l2.f21749c, l2.f21748b, l2.f21750d, l2.e, l2.f21751f, l2.g, l2.f21752h, l2.f21753i);
            if (l2.f21755k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i6 = 0; i6 < length; i6++) {
                arrayList.add(objArr[i6]);
                uArr[i6].a(j6, objArr[i6]);
            }
            T4.q qVar2 = j6.f21718d;
            if (qVar2 != null) {
                rVar = qVar2.a();
            } else {
                String str = j6.f21717c;
                T4.r rVar2 = j6.f21716b;
                rVar2.getClass();
                try {
                    qVar = new T4.q();
                    qVar.b(rVar2, str);
                } catch (IllegalArgumentException unused) {
                    qVar = null;
                }
                if (qVar != null) {
                    rVar = qVar.a();
                } else {
                    rVar = null;
                }
                if (rVar == null) {
                    throw new IllegalArgumentException("Malformed URL. Base: " + rVar2 + ", Relative: " + j6.f21717c);
                }
            }
            T4.E e = j6.f21723k;
            if (e == null) {
                g2.g gVar = j6.f21722j;
                if (gVar != null) {
                    e = new T4.m((ArrayList) gVar.f21504l, (ArrayList) gVar.f21505m);
                } else {
                    g2.e eVar = j6.f21721i;
                    if (eVar != null) {
                        ArrayList arrayList2 = (ArrayList) eVar.f21499n;
                        if (!arrayList2.isEmpty()) {
                            e = new T4.v((d5.i) eVar.f21497l, (T4.t) eVar.f21498m, arrayList2);
                        } else {
                            throw new IllegalStateException("Multipart body must have at least one part.");
                        }
                    } else if (j6.f21720h) {
                        byte[] bArr = new byte[0];
                        long j7 = 0;
                        byte[] bArr2 = U4.b.f3586a;
                        if (j7 >= 0 && j7 <= j7 && 0 >= j7) {
                            e = new T4.D(0, bArr);
                        } else {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                    }
                }
            }
            T4.t tVar = j6.g;
            T4.o oVar = j6.f21719f;
            if (tVar != null) {
                if (e != null) {
                    e = new T4.C(e, tVar);
                } else {
                    oVar.getClass();
                    T4.p.a("Content-Type");
                    String str2 = tVar.f3461a;
                    T4.p.b(str2, "Content-Type");
                    oVar.a("Content-Type", str2);
                }
            }
            C0031n c0031n = j6.e;
            c0031n.f429l = rVar;
            oVar.getClass();
            ArrayList arrayList3 = oVar.f3443a;
            String[] strArr = (String[]) arrayList3.toArray(new String[arrayList3.size()]);
            T4.o oVar2 = new T4.o(0);
            Collections.addAll(oVar2.f3443a, strArr);
            c0031n.f431n = oVar2;
            c0031n.k(j6.f21715a, e);
            c0031n.n(C1810n.class, new C1810n(l2.f21747a, arrayList));
            T4.B i7 = c0031n.i();
            T4.x xVar = (T4.x) this.f21804m;
            xVar.getClass();
            T4.A a6 = new T4.A(xVar, i7);
            a6.f3313l = new W4.k(xVar, a6);
            return a6;
        }
        StringBuilder sb = new StringBuilder("Argument count (");
        sb.append(length);
        sb.append(") doesn't match expected count (");
        throw new IllegalArgumentException(Up.p(sb, uArr.length, ")"));
    }

    public final T4.A b() {
        T4.A a6 = this.f21807p;
        if (a6 != null) {
            return a6;
        }
        Throwable th = this.f21808q;
        if (th != null) {
            if (!(th instanceof IOException)) {
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            throw ((IOException) th);
        }
        try {
            T4.A a7 = a();
            this.f21807p = a7;
            return a7;
        } catch (IOException | Error | RuntimeException e) {
            U.o(e);
            this.f21808q = e;
            throw e;
        }
    }

    @Override // h5.InterfaceC1799c
    /* renamed from: c */
    public final InterfaceC1799c clone() {
        return new C1816u(this.f21802k, this.f21803l, this.f21804m, this.f21805n);
    }

    @Override // h5.InterfaceC1799c
    public final void cancel() {
        T4.A a6;
        this.f21806o = true;
        synchronized (this) {
            a6 = this.f21807p;
        }
        if (a6 != null) {
            a6.f3313l.a();
        }
    }

    public final Object clone() {
        return new C1816u(this.f21802k, this.f21803l, this.f21804m, this.f21805n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [d5.f, java.lang.Object] */
    public final M d(T4.G g) {
        T4.F g5 = g.g();
        T4.J j6 = g.f3343q;
        g5.g = new C1815t(j6.c(), j6.a());
        T4.G a6 = g5.a();
        int i6 = a6.f3339m;
        if (i6 >= 200 && i6 < 300) {
            if (i6 != 204 && i6 != 205) {
                C1814s c1814s = new C1814s(j6);
                try {
                    Object j7 = this.f21805n.j(c1814s);
                    if (a6.c()) {
                        return new M(a6, j7);
                    }
                    throw new IllegalArgumentException("rawResponse must be successful response");
                } catch (RuntimeException e) {
                    IOException iOException = c1814s.f21799n;
                    if (iOException == null) {
                        throw e;
                    }
                    throw iOException;
                }
            }
            j6.close();
            if (a6.c()) {
                return new M(a6, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        try {
            j6.g().n(new Object());
            j6.c();
            j6.a();
            if (!a6.c()) {
                return new M(a6, null);
            }
            throw new IllegalArgumentException("rawResponse should not be successful response");
        } finally {
            j6.close();
        }
    }

    @Override // h5.InterfaceC1799c
    public final void g(InterfaceC1802f interfaceC1802f) {
        T4.A a6;
        Throwable th;
        synchronized (this) {
            try {
                if (!this.f21809r) {
                    this.f21809r = true;
                    a6 = this.f21807p;
                    th = this.f21808q;
                    if (a6 == null && th == null) {
                        try {
                            T4.A a7 = a();
                            this.f21807p = a7;
                            a6 = a7;
                        } catch (Throwable th2) {
                            th = th2;
                            U.o(th);
                            this.f21808q = th;
                        }
                    }
                } else {
                    throw new IllegalStateException("Already executed.");
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            interfaceC1802f.z(this, th);
            return;
        }
        if (this.f21806o) {
            a6.f3313l.a();
        }
        a6.a(new m2.h(24, this, interfaceC1802f));
    }

    @Override // h5.InterfaceC1799c
    public final M j() {
        T4.A b2;
        synchronized (this) {
            if (!this.f21809r) {
                this.f21809r = true;
                b2 = b();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f21806o) {
            b2.f3313l.a();
        }
        return d(b2.b());
    }

    @Override // h5.InterfaceC1799c
    public final synchronized T4.B l() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().f3314m;
    }

    @Override // h5.InterfaceC1799c
    public final boolean p() {
        boolean z5 = true;
        if (this.f21806o) {
            return true;
        }
        synchronized (this) {
            T4.A a6 = this.f21807p;
            if (a6 == null || !a6.f3313l.d()) {
                z5 = false;
            }
        }
        return z5;
    }
}

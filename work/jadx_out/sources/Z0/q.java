package Z0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import t1.C2123b;
import t1.C2126e;
import t1.InterfaceC2124c;

/* loaded from: classes.dex */
public final class q implements InterfaceC2124c {

    /* renamed from: G, reason: collision with root package name */
    public static final P2.e f4277G = new P2.e(15);

    /* renamed from: A, reason: collision with root package name */
    public u f4278A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4279B;

    /* renamed from: C, reason: collision with root package name */
    public s f4280C;

    /* renamed from: D, reason: collision with root package name */
    public i f4281D;

    /* renamed from: E, reason: collision with root package name */
    public volatile boolean f4282E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f4283F;

    /* renamed from: k, reason: collision with root package name */
    public final p f4284k;

    /* renamed from: l, reason: collision with root package name */
    public final C2126e f4285l;

    /* renamed from: m, reason: collision with root package name */
    public final m f4286m;

    /* renamed from: n, reason: collision with root package name */
    public final C2123b f4287n;

    /* renamed from: o, reason: collision with root package name */
    public final P2.e f4288o;

    /* renamed from: p, reason: collision with root package name */
    public final m f4289p;

    /* renamed from: q, reason: collision with root package name */
    public final c1.e f4290q;

    /* renamed from: r, reason: collision with root package name */
    public final c1.e f4291r;

    /* renamed from: s, reason: collision with root package name */
    public final c1.e f4292s;

    /* renamed from: t, reason: collision with root package name */
    public final AtomicInteger f4293t;

    /* renamed from: u, reason: collision with root package name */
    public r f4294u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f4295v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4296w;

    /* renamed from: x, reason: collision with root package name */
    public z f4297x;

    /* renamed from: y, reason: collision with root package name */
    public int f4298y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f4299z;

    /* JADX WARN: Type inference failed for: r0v1, types: [t1.e, java.lang.Object] */
    public q(c1.e eVar, c1.e eVar2, c1.e eVar3, c1.e eVar4, m mVar, m mVar2, C2123b c2123b) {
        P2.e eVar5 = f4277G;
        this.f4284k = new p(new ArrayList(2));
        this.f4285l = new Object();
        this.f4293t = new AtomicInteger();
        this.f4290q = eVar;
        this.f4291r = eVar2;
        this.f4292s = eVar4;
        this.f4289p = mVar;
        this.f4286m = mVar2;
        this.f4287n = c2123b;
        this.f4288o = eVar5;
    }

    public final synchronized void a(o1.f fVar, r2.j jVar) {
        try {
            this.f4285l.a();
            p pVar = this.f4284k;
            pVar.getClass();
            pVar.f4276k.add(new o(fVar, jVar));
            if (this.f4299z) {
                e(1);
                n nVar = new n(this, fVar, 1);
                jVar.getClass();
                s1.m.j(nVar);
            } else if (this.f4279B) {
                e(1);
                n nVar2 = new n(this, fVar, 0);
                jVar.getClass();
                s1.m.j(nVar2);
            } else {
                s1.f.a("Cannot add callbacks to a cancelled EngineJob", !this.f4282E);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t1.InterfaceC2124c
    public final C2126e b() {
        return this.f4285l;
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.f4282E = true;
        i iVar = this.f4281D;
        iVar.f4233J = true;
        f fVar = iVar.f4231H;
        if (fVar != null) {
            fVar.cancel();
        }
        m mVar = this.f4289p;
        r rVar = this.f4294u;
        synchronized (mVar) {
            w wVar = mVar.f4266a;
            wVar.getClass();
            HashMap hashMap = wVar.f4322a;
            if (equals(hashMap.get(rVar))) {
                hashMap.remove(rVar);
            }
        }
    }

    public final void d() {
        boolean z5;
        s sVar;
        synchronized (this) {
            try {
                this.f4285l.a();
                s1.f.a("Not yet complete!", f());
                int decrementAndGet = this.f4293t.decrementAndGet();
                if (decrementAndGet >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                s1.f.a("Can't decrement below 0", z5);
                if (decrementAndGet == 0) {
                    sVar = this.f4280C;
                    i();
                } else {
                    sVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sVar != null) {
            sVar.b();
        }
    }

    public final synchronized void e(int i6) {
        s sVar;
        s1.f.a("Not yet complete!", f());
        if (this.f4293t.getAndAdd(i6) == 0 && (sVar = this.f4280C) != null) {
            sVar.a();
        }
    }

    public final boolean f() {
        if (!this.f4279B && !this.f4299z && !this.f4282E) {
            return false;
        }
        return true;
    }

    public final void g() {
        synchronized (this) {
            try {
                this.f4285l.a();
                if (this.f4282E) {
                    i();
                    return;
                }
                if (!this.f4284k.f4276k.isEmpty()) {
                    if (!this.f4279B) {
                        this.f4279B = true;
                        r rVar = this.f4294u;
                        p pVar = this.f4284k;
                        pVar.getClass();
                        ArrayList arrayList = new ArrayList(pVar.f4276k);
                        e(arrayList.size() + 1);
                        this.f4289p.d(this, rVar, null);
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            o oVar = (o) obj;
                            oVar.f4275b.execute(new n(this, oVar.f4274a, 0));
                        }
                        d();
                        return;
                    }
                    throw new IllegalStateException("Already failed once");
                }
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (this) {
            try {
                this.f4285l.a();
                if (this.f4282E) {
                    this.f4297x.e();
                    i();
                    return;
                }
                if (!this.f4284k.f4276k.isEmpty()) {
                    if (!this.f4299z) {
                        P2.e eVar = this.f4288o;
                        z zVar = this.f4297x;
                        boolean z5 = this.f4295v;
                        r rVar = this.f4294u;
                        m mVar = this.f4286m;
                        eVar.getClass();
                        this.f4280C = new s(zVar, z5, true, rVar, mVar);
                        this.f4299z = true;
                        p pVar = this.f4284k;
                        pVar.getClass();
                        ArrayList arrayList = new ArrayList(pVar.f4276k);
                        e(arrayList.size() + 1);
                        this.f4289p.d(this, this.f4294u, this.f4280C);
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            o oVar = (o) obj;
                            oVar.f4275b.execute(new n(this, oVar.f4274a, 1));
                        }
                        d();
                        return;
                    }
                    throw new IllegalStateException("Already have resource");
                }
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void i() {
        if (this.f4294u != null) {
            this.f4284k.f4276k.clear();
            this.f4294u = null;
            this.f4280C = null;
            this.f4297x = null;
            this.f4279B = false;
            this.f4282E = false;
            this.f4299z = false;
            this.f4283F = false;
            this.f4281D.l();
            this.f4281D = null;
            this.f4278A = null;
            this.f4298y = 0;
            this.f4287n.c(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void j(o1.f fVar) {
        try {
            this.f4285l.a();
            p pVar = this.f4284k;
            pVar.f4276k.remove(new o(fVar, s1.f.f23985b));
            if (this.f4284k.f4276k.isEmpty()) {
                c();
                if (!this.f4299z) {
                    if (this.f4279B) {
                    }
                }
                if (this.f4293t.get() == 0) {
                    i();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(i iVar) {
        c1.e eVar;
        this.f4281D = iVar;
        int h6 = iVar.h(1);
        if (h6 != 2 && h6 != 3) {
            if (this.f4296w) {
                eVar = this.f4292s;
            } else {
                eVar = this.f4291r;
            }
            eVar.execute(iVar);
        }
        eVar = this.f4290q;
        eVar.execute(iVar);
    }
}

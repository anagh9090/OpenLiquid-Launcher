package Z0;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import k0.AbstractC1854a;
import t1.C2123b;
import t1.C2126e;
import t1.InterfaceC2124c;

/* loaded from: classes.dex */
public final class i implements e, Runnable, Comparable, InterfaceC2124c {

    /* renamed from: A, reason: collision with root package name */
    public int f4224A;

    /* renamed from: B, reason: collision with root package name */
    public Object f4225B;

    /* renamed from: C, reason: collision with root package name */
    public Thread f4226C;

    /* renamed from: D, reason: collision with root package name */
    public X0.f f4227D;

    /* renamed from: E, reason: collision with root package name */
    public X0.f f4228E;

    /* renamed from: F, reason: collision with root package name */
    public Object f4229F;

    /* renamed from: G, reason: collision with root package name */
    public com.bumptech.glide.load.data.e f4230G;

    /* renamed from: H, reason: collision with root package name */
    public volatile f f4231H;

    /* renamed from: I, reason: collision with root package name */
    public volatile boolean f4232I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f4233J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f4234K;

    /* renamed from: L, reason: collision with root package name */
    public int f4235L;

    /* renamed from: M, reason: collision with root package name */
    public int f4236M;

    /* renamed from: N, reason: collision with root package name */
    public int f4237N;

    /* renamed from: n, reason: collision with root package name */
    public final l f4241n;

    /* renamed from: o, reason: collision with root package name */
    public final C2123b f4242o;

    /* renamed from: r, reason: collision with root package name */
    public com.bumptech.glide.g f4245r;

    /* renamed from: s, reason: collision with root package name */
    public X0.f f4246s;

    /* renamed from: t, reason: collision with root package name */
    public com.bumptech.glide.h f4247t;

    /* renamed from: u, reason: collision with root package name */
    public r f4248u;

    /* renamed from: v, reason: collision with root package name */
    public int f4249v;

    /* renamed from: w, reason: collision with root package name */
    public int f4250w;

    /* renamed from: x, reason: collision with root package name */
    public k f4251x;

    /* renamed from: y, reason: collision with root package name */
    public X0.i f4252y;

    /* renamed from: z, reason: collision with root package name */
    public q f4253z;

    /* renamed from: k, reason: collision with root package name */
    public final g f4238k = new g();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f4239l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final C2126e f4240m = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final g2.e f4243p = new g2.e(12, false);

    /* renamed from: q, reason: collision with root package name */
    public final h f4244q = new Object();

    /* JADX WARN: Type inference failed for: r0v2, types: [t1.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [Z0.h, java.lang.Object] */
    public i(l lVar, C2123b c2123b) {
        this.f4241n = lVar;
        this.f4242o = c2123b;
    }

    @Override // Z0.e
    public final void a(X0.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i6, X0.f fVar2) {
        this.f4227D = fVar;
        this.f4229F = obj;
        this.f4230G = eVar;
        this.f4237N = i6;
        this.f4228E = fVar2;
        boolean z5 = false;
        if (fVar != this.f4238k.a().get(0)) {
            z5 = true;
        }
        this.f4234K = z5;
        if (Thread.currentThread() != this.f4226C) {
            n(3);
        } else {
            f();
        }
    }

    @Override // t1.InterfaceC2124c
    public final C2126e b() {
        return this.f4240m;
    }

    @Override // Z0.e
    public final void c(X0.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i6) {
        eVar.b();
        u uVar = new u("Fetching data failed", Collections.singletonList(exc));
        Class a6 = eVar.a();
        uVar.f4318l = fVar;
        uVar.f4319m = i6;
        uVar.f4320n = a6;
        this.f4239l.add(uVar);
        if (Thread.currentThread() != this.f4226C) {
            n(2);
        } else {
            o();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        int ordinal = this.f4247t.ordinal() - iVar.f4247t.ordinal();
        if (ordinal == 0) {
            return this.f4224A - iVar.f4224A;
        }
        return ordinal;
    }

    public final z d(com.bumptech.glide.load.data.e eVar, Object obj, int i6) {
        if (obj == null) {
            eVar.b();
            return null;
        }
        try {
            int i7 = s1.h.f23986a;
            SystemClock.elapsedRealtimeNanos();
            z e = e(i6, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                e.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.f4248u);
                Thread.currentThread().getName();
            }
            return e;
        } finally {
            eVar.b();
        }
    }

    public final z e(int i6, Object obj) {
        boolean z5;
        Class<?> cls = obj.getClass();
        g gVar = this.f4238k;
        x c6 = gVar.c(cls);
        X0.i iVar = this.f4252y;
        if (Build.VERSION.SDK_INT >= 26) {
            if (i6 != 4 && !gVar.f4220r) {
                z5 = false;
            } else {
                z5 = true;
            }
            X0.h hVar = g1.p.f21464i;
            Boolean bool = (Boolean) iVar.c(hVar);
            if (bool == null || (bool.booleanValue() && !z5)) {
                iVar = new X0.i();
                X0.i iVar2 = this.f4252y;
                s1.c cVar = iVar.f4043b;
                cVar.g(iVar2.f4043b);
                cVar.put(hVar, Boolean.valueOf(z5));
            }
        }
        X0.i iVar3 = iVar;
        com.bumptech.glide.load.data.g h6 = this.f4245r.b().h(obj);
        try {
            return c6.a(this.f4249v, this.f4250w, new E1.h(i6, this), iVar3, h6);
        } finally {
            h6.b();
        }
    }

    public final void f() {
        z zVar;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f4229F + ", cache key: " + this.f4227D + ", fetcher: " + this.f4230G;
            int i6 = s1.h.f23986a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.f4248u);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        y yVar = null;
        try {
            zVar = d(this.f4230G, this.f4229F, this.f4237N);
        } catch (u e) {
            X0.f fVar = this.f4228E;
            int i7 = this.f4237N;
            e.f4318l = fVar;
            e.f4319m = i7;
            e.f4320n = null;
            this.f4239l.add(e);
            zVar = null;
        }
        if (zVar != null) {
            int i8 = this.f4237N;
            boolean z5 = this.f4234K;
            if (zVar instanceof v) {
                ((v) zVar).a();
            }
            boolean z6 = true;
            if (((y) this.f4243p.f21499n) != null) {
                yVar = (y) y.f4326o.a();
                yVar.f4330n = false;
                yVar.f4329m = true;
                yVar.f4328l = zVar;
                zVar = yVar;
            }
            q();
            q qVar = this.f4253z;
            synchronized (qVar) {
                qVar.f4297x = zVar;
                qVar.f4298y = i8;
                qVar.f4283F = z5;
            }
            qVar.h();
            this.f4235L = 5;
            try {
                g2.e eVar = this.f4243p;
                if (((y) eVar.f21499n) == null) {
                    z6 = false;
                }
                if (z6) {
                    l lVar = this.f4241n;
                    X0.i iVar = this.f4252y;
                    eVar.getClass();
                    try {
                        lVar.a().e((X0.f) eVar.f21497l, new g2.e((X0.l) eVar.f21498m, (y) eVar.f21499n, iVar, 11));
                        ((y) eVar.f21499n).a();
                    } catch (Throwable th) {
                        ((y) eVar.f21499n).a();
                        throw th;
                    }
                }
                j();
                return;
            } finally {
                if (yVar != null) {
                    yVar.a();
                }
            }
        }
        o();
    }

    public final f g() {
        int a6 = u.f.a(this.f4235L);
        g gVar = this.f4238k;
        if (a6 != 1) {
            if (a6 != 2) {
                if (a6 != 3) {
                    if (a6 == 5) {
                        return null;
                    }
                    throw new IllegalStateException("Unrecognized stage: ".concat(AbstractC1854a.x(this.f4235L)));
                }
                return new C(gVar, this);
            }
            return new C0147c(gVar.a(), gVar, this);
        }
        return new A(gVar, this);
    }

    public final int h(int i6) {
        boolean z5;
        boolean z6;
        int a6 = u.f.a(i6);
        if (a6 != 0) {
            if (a6 != 1) {
                if (a6 != 2) {
                    if (a6 != 3 && a6 != 5) {
                        throw new IllegalArgumentException("Unrecognized stage: ".concat(AbstractC1854a.x(i6)));
                    }
                    return 6;
                }
                return 4;
            }
            switch (this.f4251x.f4262a) {
                case 0:
                case 2:
                default:
                    z6 = true;
                    break;
                case 1:
                case 3:
                    z6 = false;
                    break;
            }
            if (z6) {
                return 3;
            }
            return h(3);
        }
        switch (this.f4251x.f4262a) {
            case 0:
            case 3:
            default:
                z5 = true;
                break;
            case 1:
            case 2:
                z5 = false;
                break;
        }
        if (z5) {
            return 2;
        }
        return h(2);
    }

    public final void i() {
        q();
        u uVar = new u("Failed to load resource", new ArrayList(this.f4239l));
        q qVar = this.f4253z;
        synchronized (qVar) {
            qVar.f4278A = uVar;
        }
        qVar.g();
        k();
    }

    public final void j() {
        boolean a6;
        h hVar = this.f4244q;
        synchronized (hVar) {
            hVar.f4222b = true;
            a6 = hVar.a();
        }
        if (a6) {
            m();
        }
    }

    public final void k() {
        boolean a6;
        h hVar = this.f4244q;
        synchronized (hVar) {
            hVar.f4223c = true;
            a6 = hVar.a();
        }
        if (a6) {
            m();
        }
    }

    public final void l() {
        boolean a6;
        h hVar = this.f4244q;
        synchronized (hVar) {
            hVar.f4221a = true;
            a6 = hVar.a();
        }
        if (a6) {
            m();
        }
    }

    public final void m() {
        h hVar = this.f4244q;
        synchronized (hVar) {
            hVar.f4222b = false;
            hVar.f4221a = false;
            hVar.f4223c = false;
        }
        g2.e eVar = this.f4243p;
        eVar.f21497l = null;
        eVar.f21498m = null;
        eVar.f21499n = null;
        g gVar = this.f4238k;
        gVar.f4207c = null;
        gVar.f4208d = null;
        gVar.f4216n = null;
        gVar.g = null;
        gVar.f4213k = null;
        gVar.f4211i = null;
        gVar.f4217o = null;
        gVar.f4212j = null;
        gVar.f4218p = null;
        gVar.f4205a.clear();
        gVar.f4214l = false;
        gVar.f4206b.clear();
        gVar.f4215m = false;
        this.f4232I = false;
        this.f4245r = null;
        this.f4246s = null;
        this.f4252y = null;
        this.f4247t = null;
        this.f4248u = null;
        this.f4253z = null;
        this.f4235L = 0;
        this.f4231H = null;
        this.f4226C = null;
        this.f4227D = null;
        this.f4229F = null;
        this.f4237N = 0;
        this.f4230G = null;
        this.f4233J = false;
        this.f4225B = null;
        this.f4239l.clear();
        this.f4242o.c(this);
    }

    public final void n(int i6) {
        c1.e eVar;
        this.f4236M = i6;
        q qVar = this.f4253z;
        if (qVar.f4296w) {
            eVar = qVar.f4292s;
        } else {
            eVar = qVar.f4291r;
        }
        eVar.execute(this);
    }

    public final void o() {
        this.f4226C = Thread.currentThread();
        int i6 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        boolean z5 = false;
        while (!this.f4233J && this.f4231H != null && !(z5 = this.f4231H.b())) {
            this.f4235L = h(this.f4235L);
            this.f4231H = g();
            if (this.f4235L == 4) {
                n(2);
                return;
            }
        }
        if ((this.f4235L == 6 || this.f4233J) && !z5) {
            i();
        }
    }

    public final void p() {
        String str;
        int a6 = u.f.a(this.f4236M);
        if (a6 != 0) {
            if (a6 != 1) {
                if (a6 == 2) {
                    f();
                    return;
                }
                int i6 = this.f4236M;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            str = "null";
                        } else {
                            str = "DECODE_DATA";
                        }
                    } else {
                        str = "SWITCH_TO_SOURCE_SERVICE";
                    }
                } else {
                    str = "INITIALIZE";
                }
                throw new IllegalStateException("Unrecognized run reason: ".concat(str));
            }
            o();
            return;
        }
        this.f4235L = h(1);
        this.f4231H = g();
        o();
    }

    public final void q() {
        Throwable th;
        this.f4240m.a();
        if (this.f4232I) {
            if (this.f4239l.isEmpty()) {
                th = null;
            } else {
                ArrayList arrayList = this.f4239l;
                th = (Throwable) arrayList.get(arrayList.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f4232I = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f4230G;
        try {
            try {
                try {
                    if (this.f4233J) {
                        i();
                        if (eVar != null) {
                            eVar.b();
                            return;
                        }
                        return;
                    }
                    p();
                    if (eVar != null) {
                        eVar.b();
                    }
                } catch (C0146b e) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.isLoggable("DecodeJob", 3);
                if (this.f4235L != 5) {
                    this.f4239l.add(th);
                    i();
                }
                if (!this.f4233J) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (eVar != null) {
                eVar.b();
            }
            throw th2;
        }
    }
}

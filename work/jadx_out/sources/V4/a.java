package V4;

import T4.A;
import T4.B;
import T4.C0123d;
import T4.C0131l;
import T4.E;
import T4.F;
import T4.G;
import T4.H;
import T4.J;
import T4.o;
import T4.p;
import T4.s;
import T4.x;
import T4.y;
import U4.b;
import W4.c;
import W4.d;
import W4.k;
import X4.e;
import androidx.work.impl.constraints.trackers.h;
import d5.n;
import d5.q;
import g2.g;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class a implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3773a;

    public /* synthetic */ a(int i6) {
        this.f3773a = i6;
    }

    public static boolean b(String str) {
        if (!"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    public static G c(G g) {
        if (g != null && g.f3343q != null) {
            F g5 = g.g();
            g5.g = null;
            return g5.a();
        }
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.work.impl.constraints.trackers.h, java.lang.Object] */
    @Override // T4.s
    public final G a(e eVar) {
        boolean z5;
        E e;
        F p5;
        Throwable th = null;
        F f6 = null;
        switch (this.f3773a) {
            case 0:
                System.currentTimeMillis();
                B b2 = eVar.e;
                g gVar = new g(10, b2, (Object) null);
                if (b2 != null) {
                    C0123d c0123d = b2.f3320f;
                    if (c0123d == null) {
                        c0123d = C0123d.a(b2.f3318c);
                        b2.f3320f = c0123d;
                    }
                    if (c0123d.f3389j) {
                        gVar = new g(10, (Object) null, (Object) null);
                    }
                }
                B b6 = (B) gVar.f21504l;
                G g = (G) gVar.f21505m;
                if (b6 == null && g == null) {
                    F f7 = new F();
                    f7.f3326a = eVar.e;
                    f7.f3327b = y.f3522m;
                    f7.f3328c = 504;
                    f7.f3329d = "Unsatisfiable Request (only-if-cached)";
                    f7.g = b.f3589d;
                    f7.f3334k = -1L;
                    f7.f3335l = System.currentTimeMillis();
                    return f7.a();
                }
                if (b6 == null) {
                    F g5 = g.g();
                    G c6 = c(g);
                    if (c6 != null) {
                        F.b("cacheResponse", c6);
                    }
                    g5.f3332i = c6;
                    return g5.a();
                }
                G a6 = eVar.a(b6);
                if (g != null) {
                    if (a6.f3339m == 304) {
                        F g6 = g.g();
                        ArrayList arrayList = new ArrayList(20);
                        p pVar = g.f3342p;
                        int g7 = pVar.g();
                        int i6 = 0;
                        while (true) {
                            p pVar2 = a6.f3342p;
                            Throwable th2 = th;
                            if (i6 < g7) {
                                String d6 = pVar.d(i6);
                                String h6 = pVar.h(i6);
                                if ((!"Warning".equalsIgnoreCase(d6) || !h6.startsWith("1")) && ("Content-Length".equalsIgnoreCase(d6) || "Content-Encoding".equalsIgnoreCase(d6) || "Content-Type".equalsIgnoreCase(d6) || !b(d6) || pVar2.c(d6) == null)) {
                                    C0131l.f3435c.getClass();
                                    arrayList.add(d6);
                                    arrayList.add(h6.trim());
                                }
                                i6++;
                                th = th2;
                            } else {
                                int g8 = pVar2.g();
                                for (int i7 = 0; i7 < g8; i7++) {
                                    String d7 = pVar2.d(i7);
                                    if (!"Content-Length".equalsIgnoreCase(d7) && !"Content-Encoding".equalsIgnoreCase(d7) && !"Content-Type".equalsIgnoreCase(d7) && b(d7)) {
                                        C0131l c0131l = C0131l.f3435c;
                                        String h7 = pVar2.h(i7);
                                        c0131l.getClass();
                                        arrayList.add(d7);
                                        arrayList.add(h7.trim());
                                    }
                                }
                                String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                                o oVar = new o(0);
                                Collections.addAll(oVar.f3443a, strArr);
                                g6.f3330f = oVar;
                                g6.f3334k = a6.f3347u;
                                g6.f3335l = a6.f3348v;
                                G c7 = c(g);
                                if (c7 != null) {
                                    F.b("cacheResponse", c7);
                                }
                                g6.f3332i = c7;
                                G c8 = c(a6);
                                if (c8 != null) {
                                    F.b("networkResponse", c8);
                                }
                                g6.f3331h = c8;
                                g6.a();
                                a6.f3343q.close();
                                throw th2;
                            }
                        }
                    } else {
                        b.c(g.f3343q);
                    }
                }
                F g9 = a6.g();
                G c9 = c(g);
                if (c9 != null) {
                    F.b("cacheResponse", c9);
                }
                g9.f3332i = c9;
                G c10 = c(a6);
                if (c10 != null) {
                    F.b("networkResponse", c10);
                }
                g9.f3331h = c10;
                return g9.a();
            case 1:
                B b7 = eVar.e;
                k kVar = eVar.f4088b;
                boolean z6 = !b7.f3317b.equals("GET");
                synchronized (kVar.f3989b) {
                    if (!kVar.f3999n) {
                        if (kVar.f3995j != null) {
                            throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                        }
                    } else {
                        throw new IllegalStateException("released");
                    }
                }
                d dVar = kVar.f3993h;
                x xVar = kVar.f3988a;
                dVar.getClass();
                int i8 = eVar.g;
                int i9 = eVar.f4092h;
                int i10 = eVar.f4093i;
                xVar.getClass();
                try {
                    X4.b h8 = dVar.c(i8, i9, i10, xVar.f3500D, z6).h(xVar, eVar);
                    A a7 = kVar.f3990c;
                    C0131l c0131l2 = kVar.f3991d;
                    d dVar2 = kVar.f3993h;
                    ?? obj = new Object();
                    obj.f6658k = kVar;
                    obj.f6659l = c0131l2;
                    obj.f6660m = dVar2;
                    obj.f6661n = h8;
                    synchronized (kVar.f3989b) {
                        kVar.f3995j = obj;
                        kVar.f3996k = false;
                        kVar.f3997l = false;
                    }
                    return eVar.b(b7, kVar, obj);
                } catch (W4.g e4) {
                    dVar.f();
                    throw e4;
                } catch (IOException e6) {
                    dVar.f();
                    throw new W4.g(e6);
                }
            default:
                h hVar = eVar.f4089c;
                if (hVar != null) {
                    C0131l c0131l3 = (C0131l) hVar.f6659l;
                    X4.b bVar = (X4.b) hVar.f6661n;
                    B b8 = eVar.e;
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        c0131l3.getClass();
                        bVar.d(b8);
                        boolean T5 = c2.a.T(b8.f3317b);
                        k kVar2 = (k) hVar.f6658k;
                        if (T5 && (e = b8.f3319d) != null) {
                            if ("100-continue".equalsIgnoreCase(b8.f3318c.c("Expect"))) {
                                try {
                                    bVar.b();
                                    c0131l3.getClass();
                                    p5 = hVar.p(true);
                                    z5 = true;
                                } catch (IOException e7) {
                                    c0131l3.getClass();
                                    hVar.q(e7);
                                    throw e7;
                                }
                            } else {
                                p5 = null;
                                z5 = false;
                            }
                            if (p5 == null) {
                                long a8 = e.a();
                                c0131l3.getClass();
                                W4.b bVar2 = new W4.b(hVar, bVar.f(b8, a8), a8);
                                Logger logger = n.f21236a;
                                d5.p pVar3 = new d5.p(bVar2);
                                e.c(pVar3);
                                pVar3.close();
                            } else {
                                kVar2.c(hVar, true, false, null);
                                if (bVar.h().f3963h == null) {
                                    bVar.h().i();
                                }
                            }
                            f6 = p5;
                        } else {
                            kVar2.c(hVar, true, false, null);
                            z5 = false;
                        }
                        try {
                            bVar.a();
                            if (!z5) {
                                c0131l3.getClass();
                            }
                            if (f6 == null) {
                                f6 = hVar.p(false);
                            }
                            f6.f3326a = b8;
                            f6.e = bVar.h().f3962f;
                            f6.f3334k = currentTimeMillis;
                            f6.f3335l = System.currentTimeMillis();
                            G a9 = f6.a();
                            int i11 = a9.f3339m;
                            if (i11 == 100) {
                                F p6 = hVar.p(false);
                                p6.f3326a = b8;
                                p6.e = bVar.h().f3962f;
                                p6.f3334k = currentTimeMillis;
                                p6.f3335l = System.currentTimeMillis();
                                a9 = p6.a();
                                i11 = a9.f3339m;
                            }
                            F g10 = a9.g();
                            try {
                                String a10 = a9.a("Content-Type");
                                long c11 = bVar.c(a9);
                                c cVar = new c(hVar, bVar.e(a9), c11);
                                Logger logger2 = n.f21236a;
                                g10.g = new H(a10, c11, new q(cVar), 1);
                                G a11 = g10.a();
                                if ("close".equalsIgnoreCase(a11.f3337k.f3318c.c("Connection")) || "close".equalsIgnoreCase(a11.a("Connection"))) {
                                    bVar.h().i();
                                }
                                if (i11 == 204 || i11 == 205) {
                                    J j6 = a11.f3343q;
                                    if (j6.a() > 0) {
                                        throw new ProtocolException("HTTP " + i11 + " had non-zero Content-Length: " + j6.a());
                                    }
                                }
                                return a11;
                            } catch (IOException e8) {
                                hVar.q(e8);
                                throw e8;
                            }
                        } catch (IOException e9) {
                            hVar.q(e9);
                            throw e9;
                        }
                    } catch (IOException e10) {
                        c0131l3.getClass();
                        hVar.q(e10);
                        throw e10;
                    }
                }
                throw new IllegalStateException();
        }
    }
}

package Z4;

import T4.B;
import T4.C0131l;
import T4.F;
import T4.G;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class q implements X4.b {
    public static final List g = U4.b.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    public static final List f4465h = U4.b.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    public final X4.e f4466a;

    /* renamed from: b, reason: collision with root package name */
    public final W4.e f4467b;

    /* renamed from: c, reason: collision with root package name */
    public final p f4468c;

    /* renamed from: d, reason: collision with root package name */
    public volatile v f4469d;
    public final T4.y e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f4470f;

    public q(T4.x xVar, W4.e eVar, X4.e eVar2, p pVar) {
        this.f4467b = eVar;
        this.f4466a = eVar2;
        this.f4468c = pVar;
        List list = xVar.f3506l;
        T4.y yVar = T4.y.f3525p;
        this.e = list.contains(yVar) ? yVar : T4.y.f3524o;
    }

    @Override // X4.b
    public final void a() {
        this.f4469d.f().close();
    }

    @Override // X4.b
    public final void b() {
        this.f4468c.flush();
    }

    @Override // X4.b
    public final long c(G g5) {
        return X4.d.a(g5);
    }

    @Override // X4.b
    public final void cancel() {
        this.f4470f = true;
        if (this.f4469d != null) {
            this.f4469d.e(6);
        }
    }

    @Override // X4.b
    public final void d(B b2) {
        boolean z5;
        int i6;
        v vVar;
        if (this.f4469d != null) {
            return;
        }
        boolean z6 = true;
        if (b2.f3319d != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        T4.p pVar = b2.f3318c;
        ArrayList arrayList = new ArrayList(pVar.g() + 4);
        arrayList.add(new b(b.f4395f, b2.f3317b));
        d5.i iVar = b.g;
        T4.r rVar = b2.f3316a;
        int length = rVar.f3453a.length() + 3;
        String str = rVar.f3459i;
        int indexOf = str.indexOf(47, length);
        String substring = str.substring(indexOf, U4.b.g(indexOf, str.length(), str, "?#"));
        String e = rVar.e();
        if (e != null) {
            substring = substring + '?' + e;
        }
        arrayList.add(new b(iVar, substring));
        String c6 = b2.f3318c.c("Host");
        if (c6 != null) {
            arrayList.add(new b(b.f4397i, c6));
        }
        arrayList.add(new b(b.f4396h, rVar.f3453a));
        int g5 = pVar.g();
        for (int i7 = 0; i7 < g5; i7++) {
            String lowerCase = pVar.d(i7).toLowerCase(Locale.US);
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && pVar.h(i7).equals("trailers"))) {
                arrayList.add(new b(lowerCase, pVar.h(i7)));
            }
        }
        p pVar2 = this.f4468c;
        boolean z7 = !z5;
        synchronized (pVar2.f4446D) {
            synchronized (pVar2) {
                try {
                    if (pVar2.f4454p > 1073741823) {
                        pVar2.p(5);
                    }
                    if (!pVar2.f4455q) {
                        i6 = pVar2.f4454p;
                        pVar2.f4454p = i6 + 2;
                        vVar = new v(i6, pVar2, z7, false, null);
                        if (z5 && pVar2.f4464z != 0 && vVar.f4493b != 0) {
                            z6 = false;
                        }
                        if (vVar.h()) {
                            pVar2.f4451m.put(Integer.valueOf(i6), vVar);
                        }
                    } else {
                        throw new IOException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            pVar2.f4446D.l(i6, arrayList, z7);
        }
        if (z6) {
            pVar2.f4446D.flush();
        }
        this.f4469d = vVar;
        if (!this.f4470f) {
            W4.i iVar2 = this.f4469d.f4498i;
            long j6 = this.f4466a.f4092h;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            iVar2.g(j6);
            this.f4469d.f4499j.g(this.f4466a.f4093i);
            return;
        }
        this.f4469d.e(6);
        throw new IOException("Canceled");
    }

    @Override // X4.b
    public final d5.v e(G g5) {
        return this.f4469d.g;
    }

    @Override // X4.b
    public final d5.u f(B b2, long j6) {
        return this.f4469d.f();
    }

    @Override // X4.b
    public final F g(boolean z5) {
        T4.p pVar;
        v vVar = this.f4469d;
        synchronized (vVar) {
            vVar.f4498i.i();
            while (vVar.e.isEmpty() && vVar.f4500k == 0) {
                try {
                    vVar.k();
                } catch (Throwable th) {
                    vVar.f4498i.n();
                    throw th;
                }
            }
            vVar.f4498i.n();
            if (!vVar.e.isEmpty()) {
                pVar = (T4.p) vVar.e.removeFirst();
            } else {
                IOException iOException = vVar.f4501l;
                if (iOException != null) {
                    throw iOException;
                }
                throw new A(vVar.f4500k);
            }
        }
        T4.y yVar = this.e;
        ArrayList arrayList = new ArrayList(20);
        int g5 = pVar.g();
        G.d dVar = null;
        for (int i6 = 0; i6 < g5; i6++) {
            String d6 = pVar.d(i6);
            String h6 = pVar.h(i6);
            if (d6.equals(":status")) {
                dVar = G.d.c("HTTP/1.1 " + h6);
            } else if (!f4465h.contains(d6)) {
                C0131l.f3435c.getClass();
                arrayList.add(d6);
                arrayList.add(h6.trim());
            }
        }
        if (dVar != null) {
            F f6 = new F();
            f6.f3327b = yVar;
            f6.f3328c = dVar.f1218b;
            f6.f3329d = (String) dVar.f1220d;
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            T4.o oVar = new T4.o(0);
            Collections.addAll(oVar.f3443a, strArr);
            f6.f3330f = oVar;
            if (z5) {
                C0131l.f3435c.getClass();
                if (f6.f3328c == 100) {
                    return null;
                }
            }
            return f6;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // X4.b
    public final W4.e h() {
        return this.f4467b;
    }
}

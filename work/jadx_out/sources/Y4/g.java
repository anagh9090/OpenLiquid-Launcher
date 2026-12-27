package Y4;

import T4.B;
import T4.C0131l;
import T4.E;
import T4.F;
import T4.G;
import T4.o;
import T4.r;
import T4.x;
import T4.y;
import d5.p;
import d5.q;
import d5.u;
import d5.v;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class g implements X4.b {

    /* renamed from: a, reason: collision with root package name */
    public final x f4144a;

    /* renamed from: b, reason: collision with root package name */
    public final W4.e f4145b;

    /* renamed from: c, reason: collision with root package name */
    public final q f4146c;

    /* renamed from: d, reason: collision with root package name */
    public final p f4147d;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f4148f = 262144;

    public g(x xVar, W4.e eVar, q qVar, p pVar) {
        this.f4144a = xVar;
        this.f4145b = eVar;
        this.f4146c = qVar;
        this.f4147d = pVar;
    }

    @Override // X4.b
    public final void a() {
        this.f4147d.flush();
    }

    @Override // X4.b
    public final void b() {
        this.f4147d.flush();
    }

    @Override // X4.b
    public final long c(G g) {
        if (!X4.d.b(g)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(g.a("Transfer-Encoding"))) {
            return -1L;
        }
        return X4.d.a(g);
    }

    @Override // X4.b
    public final void cancel() {
        W4.e eVar = this.f4145b;
        if (eVar != null) {
            U4.b.d(eVar.f3961d);
        }
    }

    @Override // X4.b
    public final void d(B b2) {
        Proxy.Type type = this.f4145b.f3960c.f3360b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(b2.f3317b);
        sb.append(' ');
        r rVar = b2.f3316a;
        if (!rVar.f3453a.equals("https") && type == Proxy.Type.HTTP) {
            sb.append(rVar);
        } else {
            int length = rVar.f3453a.length() + 3;
            String str = rVar.f3459i;
            int indexOf = str.indexOf(47, length);
            String substring = str.substring(indexOf, U4.b.g(indexOf, str.length(), str, "?#"));
            String e = rVar.e();
            if (e != null) {
                substring = substring + '?' + e;
            }
            sb.append(substring);
        }
        sb.append(" HTTP/1.1");
        l(b2.f3318c, sb.toString());
    }

    @Override // X4.b
    public final v e(G g) {
        if (!X4.d.b(g)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(g.a("Transfer-Encoding"))) {
            r rVar = g.f3337k.f3316a;
            if (this.e == 4) {
                this.e = 5;
                return new c(this, rVar);
            }
            throw new IllegalStateException("state: " + this.e);
        }
        long a6 = X4.d.a(g);
        if (a6 != -1) {
            return i(a6);
        }
        if (this.e == 4) {
            this.e = 5;
            this.f4145b.i();
            return new a(this);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // X4.b
    public final u f(B b2, long j6) {
        E e = b2.f3319d;
        if ("chunked".equalsIgnoreCase(b2.f3318c.c("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new b(this);
            }
            throw new IllegalStateException("state: " + this.e);
        }
        if (j6 != -1) {
            if (this.e == 1) {
                this.e = 2;
                return new e(this);
            }
            throw new IllegalStateException("state: " + this.e);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // X4.b
    public final F g(boolean z5) {
        String str;
        int i6 = this.e;
        if (i6 != 1 && i6 != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        try {
            G.d c6 = G.d.c(j());
            int i7 = c6.f1218b;
            F f6 = new F();
            f6.f3327b = (y) c6.f1219c;
            f6.f3328c = i7;
            f6.f3329d = (String) c6.f1220d;
            f6.f3330f = k().e();
            if (z5 && i7 == 100) {
                return null;
            }
            if (i7 == 100) {
                this.e = 3;
                return f6;
            }
            this.e = 4;
            return f6;
        } catch (EOFException e) {
            W4.e eVar = this.f4145b;
            if (eVar != null) {
                str = eVar.f3960c.f3359a.f3369a.k();
            } else {
                str = "unknown";
            }
            throw new IOException("unexpected end of stream on " + str, e);
        }
    }

    @Override // X4.b
    public final W4.e h() {
        return this.f4145b;
    }

    public final d i(long j6) {
        if (this.e == 4) {
            this.e = 5;
            return new d(this, j6);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final String j() {
        String z5 = this.f4146c.z(this.f4148f);
        this.f4148f -= z5.length();
        return z5;
    }

    public final T4.p k() {
        o oVar = new o(0);
        while (true) {
            String j6 = j();
            if (j6.length() != 0) {
                C0131l.f3435c.getClass();
                int indexOf = j6.indexOf(":", 1);
                if (indexOf != -1) {
                    oVar.a(j6.substring(0, indexOf), j6.substring(indexOf + 1));
                } else if (j6.startsWith(":")) {
                    oVar.a("", j6.substring(1));
                } else {
                    oVar.a("", j6);
                }
            } else {
                return new T4.p(oVar);
            }
        }
    }

    public final void l(T4.p pVar, String str) {
        if (this.e == 0) {
            p pVar2 = this.f4147d;
            pVar2.s(str);
            pVar2.s("\r\n");
            int g = pVar.g();
            for (int i6 = 0; i6 < g; i6++) {
                pVar2.s(pVar.d(i6));
                pVar2.s(": ");
                pVar2.s(pVar.h(i6));
                pVar2.s("\r\n");
            }
            pVar2.s("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.e);
    }
}

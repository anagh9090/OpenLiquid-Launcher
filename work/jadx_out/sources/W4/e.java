package W4;

import B1.C0031n;
import T4.B;
import T4.C0120a;
import T4.C0125f;
import T4.C0129j;
import T4.C0131l;
import T4.F;
import T4.G;
import T4.K;
import T4.n;
import T4.o;
import T4.r;
import T4.y;
import Z4.m;
import Z4.p;
import Z4.v;
import Z4.w;
import com.google.android.gms.internal.ads.Up;
import d5.q;
import d5.x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class e extends m {

    /* renamed from: b, reason: collision with root package name */
    public final f f3959b;

    /* renamed from: c, reason: collision with root package name */
    public final K f3960c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f3961d;
    public Socket e;

    /* renamed from: f, reason: collision with root package name */
    public n f3962f;
    public y g;

    /* renamed from: h, reason: collision with root package name */
    public p f3963h;

    /* renamed from: i, reason: collision with root package name */
    public q f3964i;

    /* renamed from: j, reason: collision with root package name */
    public d5.p f3965j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3966k;

    /* renamed from: l, reason: collision with root package name */
    public int f3967l;

    /* renamed from: m, reason: collision with root package name */
    public int f3968m;

    /* renamed from: n, reason: collision with root package name */
    public int f3969n;

    /* renamed from: o, reason: collision with root package name */
    public int f3970o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f3971p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public long f3972q = Long.MAX_VALUE;

    public e(f fVar, K k5) {
        this.f3959b = fVar;
        this.f3960c = k5;
    }

    @Override // Z4.m
    public final void a(p pVar) {
        synchronized (this.f3959b) {
            this.f3970o = pVar.g();
        }
    }

    @Override // Z4.m
    public final void b(v vVar) {
        vVar.c(5, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i6, int i7, int i8, boolean z5, C0131l c0131l) {
        boolean z6;
        boolean z7;
        K k5;
        if (this.g == null) {
            C0120a c0120a = this.f3960c.f3359a;
            List list = c0120a.f3373f;
            a aVar = new a(list);
            if (c0120a.f3374h == null) {
                if (list.contains(C0129j.g)) {
                    String str = this.f3960c.f3359a.f3369a.f3456d;
                    if (!a5.j.f4708a.l(str)) {
                        throw new g(new UnknownServiceException(AbstractC1854a.o("CLEARTEXT communication to ", str, " not permitted by network security policy")));
                    }
                } else {
                    throw new g(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
            } else if (c0120a.e.contains(y.f3525p)) {
                throw new g(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            g gVar = null;
            do {
                try {
                    K k6 = this.f3960c;
                    if (k6.f3359a.f3374h != null && k6.f3360b.type() == Proxy.Type.HTTP) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        e(i6, i7, i8, c0131l);
                        if (this.f3961d == null) {
                            k5 = this.f3960c;
                            if (k5.f3359a.f3374h == null && k5.f3360b.type() == Proxy.Type.HTTP && this.f3961d == null) {
                                throw new g(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            if (this.f3963h == null) {
                                synchronized (this.f3959b) {
                                    this.f3970o = this.f3963h.g();
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        d(i6, i7, c0131l);
                    }
                    f(aVar, c0131l);
                    InetSocketAddress inetSocketAddress = this.f3960c.f3361c;
                    c0131l.getClass();
                    k5 = this.f3960c;
                    if (k5.f3359a.f3374h == null) {
                    }
                    if (this.f3963h == null) {
                    }
                } catch (IOException e) {
                    U4.b.d(this.e);
                    U4.b.d(this.f3961d);
                    this.e = null;
                    this.f3961d = null;
                    this.f3964i = null;
                    this.f3965j = null;
                    this.f3962f = null;
                    this.g = null;
                    this.f3963h = null;
                    InetSocketAddress inetSocketAddress2 = this.f3960c.f3361c;
                    c0131l.getClass();
                    if (gVar == null) {
                        gVar = new g(e);
                    } else {
                        IOException iOException = gVar.f3978k;
                        Method method = U4.b.f3593j;
                        if (method != null) {
                            try {
                                method.invoke(iOException, e);
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                            }
                        }
                        gVar.f3979l = e;
                    }
                    if (z5) {
                        aVar.f3937c = true;
                        if (!aVar.f3935a || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException))) {
                            z6 = false;
                        } else {
                            z6 = e instanceof SSLException;
                        }
                    } else {
                        throw gVar;
                    }
                }
            } while (z6);
            throw gVar;
        }
        throw new IllegalStateException("already connected");
    }

    public final void d(int i6, int i7, C0131l c0131l) {
        Socket createSocket;
        K k5 = this.f3960c;
        Proxy proxy = k5.f3360b;
        InetSocketAddress inetSocketAddress = k5.f3361c;
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.HTTP) {
            createSocket = new Socket(proxy);
        } else {
            createSocket = k5.f3359a.f3371c.createSocket();
        }
        this.f3961d = createSocket;
        c0131l.getClass();
        this.f3961d.setSoTimeout(i7);
        try {
            a5.j.f4708a.h(this.f3961d, inetSocketAddress, i6);
            try {
                this.f3964i = new q(d5.n.b(this.f3961d));
                this.f3965j = new d5.p(d5.n.a(this.f3961d));
            } catch (NullPointerException e) {
                if (!"throw with null exception".equals(e.getMessage())) {
                } else {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e4) {
            ConnectException connectException = new ConnectException("Failed to connect to " + inetSocketAddress);
            connectException.initCause(e4);
            throw connectException;
        }
    }

    public final void e(int i6, int i7, int i8, C0131l c0131l) {
        C0031n c0031n = new C0031n(2);
        K k5 = this.f3960c;
        r rVar = k5.f3359a.f3369a;
        if (rVar != null) {
            c0031n.f429l = rVar;
            c0031n.k("CONNECT", null);
            C0120a c0120a = k5.f3359a;
            ((o) c0031n.f431n).f("Host", U4.b.i(c0120a.f3369a, true));
            ((o) c0031n.f431n).f("Proxy-Connection", "Keep-Alive");
            ((o) c0031n.f431n).f("User-Agent", "okhttp/3.14.9");
            B i9 = c0031n.i();
            F f6 = new F();
            f6.f3326a = i9;
            f6.f3327b = y.f3522m;
            f6.f3328c = 407;
            f6.f3329d = "Preemptive Authenticate";
            f6.g = U4.b.f3589d;
            f6.f3334k = -1L;
            f6.f3335l = -1L;
            f6.f3330f.f("Proxy-Authenticate", "OkHttp-Preemptive");
            f6.a();
            c0120a.f3372d.getClass();
            d(i6, i7, c0131l);
            String str = "CONNECT " + U4.b.i(i9.f3316a, true) + " HTTP/1.1";
            q qVar = this.f3964i;
            Y4.g gVar = new Y4.g(null, null, qVar, this.f3965j);
            x b2 = qVar.f21244l.b();
            long j6 = i7;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            b2.g(j6);
            this.f3965j.f21241l.b().g(i8);
            gVar.l(i9.f3318c, str);
            gVar.a();
            F g = gVar.g(false);
            g.f3326a = i9;
            G a6 = g.a();
            long a7 = X4.d.a(a6);
            if (a7 != -1) {
                Y4.d i10 = gVar.i(a7);
                U4.b.p(i10, Integer.MAX_VALUE);
                i10.close();
            }
            int i11 = a6.f3339m;
            if (i11 != 200) {
                if (i11 == 407) {
                    c0120a.f3372d.getClass();
                    throw new IOException("Failed to authenticate with proxy");
                }
                throw new IOException(Up.j(i11, "Unexpected response code for CONNECT: "));
            }
            if (this.f3964i.f21243k.z() && this.f3965j.f21240k.z()) {
                return;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
        throw new NullPointerException("url == null");
    }

    public final void f(a aVar, C0131l c0131l) {
        SSLSocket sSLSocket;
        K k5 = this.f3960c;
        C0120a c0120a = k5.f3359a;
        SSLSocketFactory sSLSocketFactory = c0120a.f3374h;
        y yVar = y.f3522m;
        if (sSLSocketFactory == null) {
            y yVar2 = y.f3525p;
            if (c0120a.e.contains(yVar2)) {
                this.e = this.f3961d;
                this.g = yVar2;
                j();
                return;
            } else {
                this.e = this.f3961d;
                this.g = yVar;
                return;
            }
        }
        c0131l.getClass();
        C0120a c0120a2 = k5.f3359a;
        SSLSocketFactory sSLSocketFactory2 = c0120a2.f3374h;
        r rVar = c0120a2.f3369a;
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) sSLSocketFactory2.createSocket(this.f3961d, rVar.f3456d, rVar.e, true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            C0129j e4 = aVar.e(sSLSocket);
            String str2 = rVar.f3456d;
            boolean z5 = e4.f3419b;
            if (z5) {
                a5.j.f4708a.g(sSLSocket, str2, c0120a2.e);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            n a6 = n.a(session);
            boolean verify = c0120a2.f3375i.verify(str2, session);
            List list = a6.f3441c;
            if (!verify) {
                if (!list.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) list.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + str2 + " not verified:\n    certificate: " + C0125f.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + c5.c.a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + str2 + " not verified (no certificates)");
            }
            c0120a2.f3376j.a(str2, list);
            if (z5) {
                str = a5.j.f4708a.j(sSLSocket);
            }
            this.e = sSLSocket;
            this.f3964i = new q(d5.n.b(sSLSocket));
            this.f3965j = new d5.p(d5.n.a(this.e));
            this.f3962f = a6;
            if (str != null) {
                yVar = y.a(str);
            }
            this.g = yVar;
            a5.j.f4708a.a(sSLSocket);
            if (this.g == y.f3524o) {
                j();
            }
        } catch (AssertionError e6) {
            e = e6;
            if (U4.b.m(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                a5.j.f4708a.a(sSLSocket2);
            }
            U4.b.d(sSLSocket2);
            throw th;
        }
    }

    public final boolean g(boolean z5) {
        if (!this.e.isClosed() && !this.e.isInputShutdown() && !this.e.isOutputShutdown()) {
            p pVar = this.f3963h;
            if (pVar != null) {
                long nanoTime = System.nanoTime();
                synchronized (pVar) {
                    if (pVar.f4455q) {
                        return false;
                    }
                    if (pVar.f4461w < pVar.f4460v) {
                        if (nanoTime >= pVar.f4462x) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            if (z5) {
                try {
                    int soTimeout = this.e.getSoTimeout();
                    try {
                        this.e.setSoTimeout(1);
                        if (this.f3964i.a()) {
                            return false;
                        }
                        return true;
                    } finally {
                        this.e.setSoTimeout(soTimeout);
                    }
                } catch (SocketTimeoutException unused) {
                } catch (IOException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final X4.b h(T4.x xVar, X4.e eVar) {
        if (this.f3963h != null) {
            return new Z4.q(xVar, this, eVar, this.f3963h);
        }
        Socket socket = this.e;
        int i6 = eVar.f4092h;
        socket.setSoTimeout(i6);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f3964i.f21244l.b().g(i6);
        this.f3965j.f21241l.b().g(eVar.f4093i);
        return new Y4.g(xVar, this, this.f3964i, this.f3965j);
    }

    public final void i() {
        synchronized (this.f3959b) {
            this.f3966k = true;
        }
    }

    public final void j() {
        this.e.setSoTimeout(0);
        D1.m mVar = new D1.m(3, false);
        mVar.f878q = m.f4434a;
        mVar.f873l = true;
        Socket socket = this.e;
        String str = this.f3960c.f3359a.f3369a.f3456d;
        q qVar = this.f3964i;
        d5.p pVar = this.f3965j;
        mVar.f875n = socket;
        mVar.f874m = str;
        mVar.f876o = qVar;
        mVar.f877p = pVar;
        mVar.f878q = this;
        p pVar2 = new p(mVar);
        this.f3963h = pVar2;
        w wVar = pVar2.f4446D;
        synchronized (wVar) {
            try {
                if (!wVar.f4507o) {
                    if (wVar.f4504l) {
                        Logger logger = w.f4502q;
                        if (logger.isLoggable(Level.FINE)) {
                            String e = Z4.f.f4415a.e();
                            byte[] bArr = U4.b.f3586a;
                            Locale locale = Locale.US;
                            logger.fine(">> CONNECTION " + e);
                        }
                        wVar.f4503k.k((byte[]) Z4.f.f4415a.f21223k.clone());
                        wVar.f4503k.flush();
                    }
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        pVar2.f4446D.z(pVar2.f4443A);
        if (pVar2.f4443A.h() != 65535) {
            pVar2.f4446D.A(0, r0 - 65535);
        }
        new Thread(pVar2.f4447E).start();
    }

    public final boolean k(r rVar) {
        int i6 = rVar.e;
        r rVar2 = this.f3960c.f3359a.f3369a;
        if (i6 == rVar2.e) {
            String str = rVar.f3456d;
            if (!str.equals(rVar2.f3456d)) {
                n nVar = this.f3962f;
                if (nVar != null && c5.c.c(str, (X509Certificate) nVar.f3441c.get(0))) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        K k5 = this.f3960c;
        sb.append(k5.f3359a.f3369a.f3456d);
        sb.append(":");
        sb.append(k5.f3359a.f3369a.e);
        sb.append(", proxy=");
        sb.append(k5.f3360b);
        sb.append(" hostAddress=");
        sb.append(k5.f3361c);
        sb.append(" cipherSuite=");
        n nVar = this.f3962f;
        if (nVar != null) {
            obj = nVar.f3440b;
        } else {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }
}

package X4;

import B1.C0031n;
import T4.B;
import T4.C0120a;
import T4.C0130k;
import T4.C0131l;
import T4.E;
import T4.F;
import T4.G;
import T4.H;
import T4.K;
import T4.o;
import T4.p;
import T4.q;
import T4.r;
import T4.s;
import T4.t;
import T4.x;
import W4.f;
import W4.g;
import W4.k;
import Z4.C0148a;
import androidx.work.impl.constraints.trackers.h;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.Launcher;
import d5.l;
import d5.n;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class a implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4084a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4085b;

    public /* synthetic */ a(int i6, Object obj) {
        this.f4084a = i6;
        this.f4085b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0131, code lost:
    
        if (r3 > 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0134, code lost:
    
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0176, code lost:
    
        if (r11 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x018b, code lost:
    
        if (r5.equals("HEAD") == false) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x027e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b6  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.IOException, W4.d] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r21v1, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [T4.f] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r28v0, types: [X4.a] */
    /* JADX WARN: Type inference failed for: r29v0, types: [X4.e] */
    /* JADX WARN: Type inference failed for: r6v14, types: [W4.k] */
    @Override // T4.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final G a(e eVar) {
        boolean z5;
        SSLSocketFactory sSLSocketFactory;
        ?? r22;
        ?? r21;
        Object obj;
        K k5;
        String a6;
        q qVar;
        r rVar;
        E e;
        boolean z6;
        int i6;
        Proxy proxy;
        int i7;
        boolean z7 = true;
        switch (this.f4084a) {
            case 0:
                B b2 = eVar.e;
                C0031n a7 = b2.a();
                E e4 = b2.f3319d;
                if (e4 != null) {
                    t b6 = e4.b();
                    if (b6 != null) {
                        ((o) a7.f431n).f("Content-Type", b6.f3461a);
                    }
                    long a8 = e4.a();
                    if (a8 != -1) {
                        ((o) a7.f431n).f("Content-Length", Long.toString(a8));
                        a7.m("Transfer-Encoding");
                    } else {
                        ((o) a7.f431n).f("Transfer-Encoding", "chunked");
                        a7.m("Content-Length");
                    }
                }
                p pVar = b2.f3318c;
                String c6 = pVar.c("Host");
                r rVar2 = b2.f3316a;
                if (c6 == null) {
                    ((o) a7.f431n).f("Host", U4.b.i(rVar2, false));
                }
                if (pVar.c("Connection") == null) {
                    ((o) a7.f431n).f("Connection", "Keep-Alive");
                }
                if (pVar.c("Accept-Encoding") == null && pVar.c("Range") == null) {
                    ((o) a7.f431n).f("Accept-Encoding", "gzip");
                    z5 = true;
                } else {
                    z5 = false;
                }
                C0131l c0131l = (C0131l) this.f4085b;
                c0131l.getClass();
                List list = Collections.EMPTY_LIST;
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int size = list.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        if (i8 > 0) {
                            sb.append("; ");
                        }
                        C0130k c0130k = (C0130k) list.get(i8);
                        sb.append(c0130k.f3426a);
                        sb.append('=');
                        sb.append(c0130k.f3427b);
                    }
                    ((o) a7.f431n).f("Cookie", sb.toString());
                }
                if (pVar.c("User-Agent") == null) {
                    ((o) a7.f431n).f("User-Agent", "okhttp/3.14.9");
                }
                G a9 = eVar.a(a7.i());
                p pVar2 = a9.f3342p;
                d.d(c0131l, rVar2, pVar2);
                F g = a9.g();
                g.f3326a = b2;
                if (z5 && "gzip".equalsIgnoreCase(a9.a("Content-Encoding")) && d.b(a9)) {
                    l lVar = new l(a9.f3343q.g());
                    o e6 = pVar2.e();
                    e6.e("Content-Encoding");
                    e6.e("Content-Length");
                    ArrayList arrayList = e6.f3443a;
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    o oVar = new o(0);
                    Collections.addAll(oVar.f3443a, strArr);
                    g.f3330f = oVar;
                    String a10 = a9.a("Content-Type");
                    Logger logger = n.f21236a;
                    g.g = new H(a10, -1L, new d5.q(lVar), 1);
                }
                return g.a();
            default:
                B b7 = eVar.e;
                ?? r6 = eVar.f4088b;
                ?? r11 = 0;
                B b8 = b7;
                G g5 = null;
                int i9 = 0;
                while (true) {
                    B b9 = r6.g;
                    if (b9 != null) {
                        if (!U4.b.o(b9.f3316a, b8.f3316a) || !r6.f3993h.d()) {
                            if (r6.f3995j == null) {
                                if (r6.f3993h != null) {
                                    r6.e(r11, z7);
                                    r6.f3993h = r11;
                                }
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                        if (r6.d()) {
                            try {
                                try {
                                    G b10 = eVar.b(b8, r6, null);
                                    if (g5 != null) {
                                        F g6 = b10.g();
                                        F g7 = g5.g();
                                        g7.g = null;
                                        G a11 = g7.a();
                                        if (a11.f3343q == null) {
                                            g6.f3333j = a11;
                                            b10 = g6.a();
                                        } else {
                                            throw new IllegalArgumentException("priorResponse.body != null");
                                        }
                                    }
                                    g5 = b10;
                                    C0131l.f3435c.getClass();
                                    h hVar = g5.f3349w;
                                    if (hVar != null) {
                                        k5 = ((b) hVar.f6661n).h().f3960c;
                                    } else {
                                        k5 = null;
                                    }
                                    B b11 = g5.f3337k;
                                    String str = b11.f3317b;
                                    x xVar = (x) this.f4085b;
                                    int i10 = g5.f3339m;
                                    if (i10 != 307 && i10 != 308) {
                                        if (i10 != 401) {
                                            G g8 = g5.f3346t;
                                            int i11 = Integer.MAX_VALUE;
                                            if (i10 != 503) {
                                                if (i10 != 407) {
                                                    if (i10 == 408) {
                                                        if (xVar.f3500D && (g8 == null || g8.f3339m != 408)) {
                                                            String a12 = g5.a("Retry-After");
                                                            if (a12 == null) {
                                                                i7 = 0;
                                                                break;
                                                            } else if (a12.matches("\\d+")) {
                                                                i7 = Integer.valueOf(a12).intValue();
                                                                break;
                                                            } else {
                                                                i7 = Integer.MAX_VALUE;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        switch (i10) {
                                                            case Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT /* 300 */:
                                                            case 301:
                                                            case 302:
                                                            case 303:
                                                                if (xVar.f3499C) {
                                                                    r rVar3 = b11.f3316a;
                                                                    rVar3.getClass();
                                                                    qVar = new q();
                                                                    qVar.b(rVar3, a6);
                                                                    if (qVar == null) {
                                                                    }
                                                                    if (rVar != null) {
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                } else {
                                                    if (k5 != null) {
                                                        proxy = k5.f3360b;
                                                    } else {
                                                        xVar.getClass();
                                                        proxy = null;
                                                    }
                                                    if (proxy.type() == Proxy.Type.HTTP) {
                                                        xVar.f3518x.getClass();
                                                    } else {
                                                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                                    }
                                                }
                                            } else if (g8 == null || g8.f3339m != 503) {
                                                String a13 = g5.a("Retry-After");
                                                if (a13 != null && a13.matches("\\d+")) {
                                                    i11 = Integer.valueOf(a13).intValue();
                                                    break;
                                                }
                                            }
                                            if (b8 != null) {
                                            }
                                        } else {
                                            xVar.f3519y.getClass();
                                        }
                                        b8 = null;
                                        if (b8 != null) {
                                        }
                                    } else {
                                        if (!str.equals("GET")) {
                                            break;
                                        }
                                        if (xVar.f3499C && (a6 = g5.a("Location")) != null) {
                                            r rVar32 = b11.f3316a;
                                            rVar32.getClass();
                                            try {
                                                qVar = new q();
                                                qVar.b(rVar32, a6);
                                            } catch (IllegalArgumentException unused) {
                                                qVar = null;
                                            }
                                            if (qVar == null) {
                                                rVar = qVar.a();
                                            } else {
                                                rVar = null;
                                            }
                                            if (rVar != null) {
                                                if (rVar.f3453a.equals(b11.f3316a.f3453a) || xVar.f3498B) {
                                                    C0031n a14 = b11.a();
                                                    if (c2.a.T(str)) {
                                                        boolean equals = str.equals("PROPFIND");
                                                        if (!str.equals("PROPFIND")) {
                                                            a14.k("GET", null);
                                                        } else {
                                                            if (equals) {
                                                                e = b11.f3319d;
                                                            } else {
                                                                e = null;
                                                            }
                                                            a14.k(str, e);
                                                        }
                                                        if (!equals) {
                                                            a14.m("Transfer-Encoding");
                                                            a14.m("Content-Length");
                                                            a14.m("Content-Type");
                                                        }
                                                    }
                                                    if (!U4.b.o(b11.f3316a, rVar)) {
                                                        a14.m("Authorization");
                                                    }
                                                    a14.f429l = rVar;
                                                    b8 = a14.i();
                                                    if (b8 != null) {
                                                        return g5;
                                                    }
                                                    U4.b.c(g5.f3343q);
                                                    synchronized (r6.f3989b) {
                                                        if (r6.f3995j != null) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                    }
                                                    if (z6) {
                                                        ((b) hVar.f6661n).cancel();
                                                        i6 = 1;
                                                        obj = null;
                                                        ((k) hVar.f6658k).c(hVar, true, true, null);
                                                    } else {
                                                        i6 = 1;
                                                        obj = null;
                                                    }
                                                    i9 += i6;
                                                    if (i9 > 20) {
                                                        throw new ProtocolException(Up.j(i9, "Too many follow-up requests: "));
                                                    }
                                                }
                                            }
                                        }
                                        b8 = null;
                                        if (b8 != null) {
                                        }
                                    }
                                } finally {
                                    r6.b();
                                }
                            } catch (g e7) {
                                obj = null;
                                if (b(e7.f3979l, r6, false, b8)) {
                                    r11 = obj;
                                    z7 = true;
                                } else {
                                    throw e7.f3978k;
                                }
                            } catch (IOException e8) {
                                obj = null;
                                if (!b(e8, r6, !(e8 instanceof C0148a), b8)) {
                                    throw e8;
                                }
                                r11 = obj;
                                z7 = true;
                            }
                            r11 = obj;
                            z7 = true;
                        } else {
                            throw new IOException("Canceled");
                        }
                    }
                    r6.g = b8;
                    r rVar4 = b8.f3316a;
                    boolean equals2 = rVar4.f3453a.equals("https");
                    x xVar2 = r6.f3988a;
                    if (equals2) {
                        sSLSocketFactory = xVar2.f3514t;
                        r21 = xVar2.f3516v;
                        r22 = xVar2.f3517w;
                    } else {
                        sSLSocketFactory = r11;
                        SSLSocketFactory sSLSocketFactory2 = sSLSocketFactory;
                        r22 = sSLSocketFactory2;
                        r21 = sSLSocketFactory2;
                    }
                    r6.f3993h = new W4.d(r6, r6.f3989b, new C0120a(rVar4.f3456d, rVar4.e, xVar2.f3497A, xVar2.f3513s, sSLSocketFactory, r21, r22, xVar2.f3518x, xVar2.f3506l, xVar2.f3507m, xVar2.f3511q), r6.f3990c, r6.f3991d);
                    if (r6.d()) {
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r4 == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(IOException iOException, k kVar, boolean z5, B b2) {
        boolean z6;
        if (!((x) this.f4085b).f3500D || ((z5 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (iOException instanceof SocketTimeoutException) {
            }
            return false;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        W4.d dVar = kVar.f3993h;
        synchronized (((f) dVar.f3953n)) {
            z6 = dVar.f3950k;
        }
        if (!z6 || !kVar.f3993h.d()) {
            return false;
        }
        return true;
    }
}

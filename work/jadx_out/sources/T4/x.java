package T4;

import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import q3.C2030b;

/* loaded from: classes.dex */
public final class x implements Cloneable, InterfaceC0124e {

    /* renamed from: I, reason: collision with root package name */
    public static final List f3495I = U4.b.k(y.f3524o, y.f3522m);

    /* renamed from: J, reason: collision with root package name */
    public static final List f3496J = U4.b.k(C0129j.e, C0129j.g);

    /* renamed from: A, reason: collision with root package name */
    public final C0121b f3497A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f3498B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f3499C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f3500D;

    /* renamed from: E, reason: collision with root package name */
    public final int f3501E;

    /* renamed from: F, reason: collision with root package name */
    public final int f3502F;

    /* renamed from: G, reason: collision with root package name */
    public final int f3503G;

    /* renamed from: H, reason: collision with root package name */
    public final int f3504H;

    /* renamed from: k, reason: collision with root package name */
    public final C2030b f3505k;

    /* renamed from: l, reason: collision with root package name */
    public final List f3506l;

    /* renamed from: m, reason: collision with root package name */
    public final List f3507m;

    /* renamed from: n, reason: collision with root package name */
    public final List f3508n;

    /* renamed from: o, reason: collision with root package name */
    public final List f3509o;

    /* renamed from: p, reason: collision with root package name */
    public final C0121b f3510p;

    /* renamed from: q, reason: collision with root package name */
    public final ProxySelector f3511q;

    /* renamed from: r, reason: collision with root package name */
    public final C0131l f3512r;

    /* renamed from: s, reason: collision with root package name */
    public final SocketFactory f3513s;

    /* renamed from: t, reason: collision with root package name */
    public final SSLSocketFactory f3514t;

    /* renamed from: u, reason: collision with root package name */
    public final com.bumptech.glide.e f3515u;

    /* renamed from: v, reason: collision with root package name */
    public final c5.c f3516v;

    /* renamed from: w, reason: collision with root package name */
    public final C0125f f3517w;

    /* renamed from: x, reason: collision with root package name */
    public final C0121b f3518x;

    /* renamed from: y, reason: collision with root package name */
    public final C0121b f3519y;

    /* renamed from: z, reason: collision with root package name */
    public final f5.h f3520z;

    /* JADX WARN: Type inference failed for: r0v3, types: [T4.l, java.lang.Object] */
    static {
        C0131l.f3435c = new Object();
    }

    public x(w wVar) {
        boolean z5;
        this.f3505k = wVar.f3473a;
        this.f3506l = wVar.f3474b;
        List list = wVar.f3475c;
        this.f3507m = list;
        this.f3508n = U4.b.j(wVar.f3476d);
        this.f3509o = U4.b.j(wVar.e);
        this.f3510p = wVar.f3477f;
        this.f3511q = wVar.g;
        this.f3512r = wVar.f3478h;
        this.f3513s = wVar.f3479i;
        Iterator it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z5 = z5 || ((C0129j) it.next()).f3418a;
            }
        }
        SSLSocketFactory sSLSocketFactory = wVar.f3480j;
        if (sSLSocketFactory == null && z5) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        try {
                            a5.j jVar = a5.j.f4708a;
                            SSLContext i6 = jVar.i();
                            i6.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.f3514t = i6.getSocketFactory();
                            this.f3515u = jVar.c(x509TrustManager);
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS", e);
                        }
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e4) {
                throw new AssertionError("No System TLS", e4);
            }
        }
        this.f3514t = sSLSocketFactory;
        this.f3515u = wVar.f3481k;
        SSLSocketFactory sSLSocketFactory2 = this.f3514t;
        if (sSLSocketFactory2 != null) {
            a5.j.f4708a.f(sSLSocketFactory2);
        }
        this.f3516v = wVar.f3482l;
        com.bumptech.glide.e eVar = this.f3515u;
        C0125f c0125f = wVar.f3483m;
        this.f3517w = Objects.equals(c0125f.f3395b, eVar) ? c0125f : new C0125f(c0125f.f3394a, eVar);
        this.f3518x = wVar.f3484n;
        this.f3519y = wVar.f3485o;
        this.f3520z = wVar.f3486p;
        this.f3497A = wVar.f3487q;
        this.f3498B = wVar.f3488r;
        this.f3499C = wVar.f3489s;
        this.f3500D = wVar.f3490t;
        this.f3501E = wVar.f3491u;
        this.f3502F = wVar.f3492v;
        this.f3503G = wVar.f3493w;
        this.f3504H = wVar.f3494x;
        if (!this.f3508n.contains(null)) {
            if (!this.f3509o.contains(null)) {
                return;
            }
            throw new IllegalStateException("Null network interceptor: " + this.f3509o);
        }
        throw new IllegalStateException("Null interceptor: " + this.f3508n);
    }
}

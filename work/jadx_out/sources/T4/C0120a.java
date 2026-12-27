package T4;

import com.google.android.gms.internal.ads.Up;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: T4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120a {

    /* renamed from: a, reason: collision with root package name */
    public final r f3369a;

    /* renamed from: b, reason: collision with root package name */
    public final C0121b f3370b;

    /* renamed from: c, reason: collision with root package name */
    public final SocketFactory f3371c;

    /* renamed from: d, reason: collision with root package name */
    public final C0121b f3372d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final List f3373f;
    public final ProxySelector g;

    /* renamed from: h, reason: collision with root package name */
    public final SSLSocketFactory f3374h;

    /* renamed from: i, reason: collision with root package name */
    public final HostnameVerifier f3375i;

    /* renamed from: j, reason: collision with root package name */
    public final C0125f f3376j;

    public C0120a(String str, int i6, C0121b c0121b, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0125f c0125f, C0121b c0121b2, List list, List list2, ProxySelector proxySelector) {
        String str2;
        q qVar = new q();
        if (sSLSocketFactory == null) {
            str2 = "http";
        } else {
            str2 = "https";
        }
        if (str2.equalsIgnoreCase("http")) {
            qVar.f3446b = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            qVar.f3446b = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        if (str != null) {
            String a6 = U4.b.a(r.g(0, str.length(), str, false));
            if (a6 != null) {
                qVar.f3449f = a6;
                if (i6 > 0 && i6 <= 65535) {
                    qVar.f3447c = i6;
                    this.f3369a = qVar.a();
                    if (c0121b != null) {
                        this.f3370b = c0121b;
                        if (socketFactory != null) {
                            this.f3371c = socketFactory;
                            if (c0121b2 != null) {
                                this.f3372d = c0121b2;
                                if (list != null) {
                                    this.e = U4.b.j(list);
                                    if (list2 != null) {
                                        this.f3373f = U4.b.j(list2);
                                        if (proxySelector != null) {
                                            this.g = proxySelector;
                                            this.f3374h = sSLSocketFactory;
                                            this.f3375i = hostnameVerifier;
                                            this.f3376j = c0125f;
                                            return;
                                        }
                                        throw new NullPointerException("proxySelector == null");
                                    }
                                    throw new NullPointerException("connectionSpecs == null");
                                }
                                throw new NullPointerException("protocols == null");
                            }
                            throw new NullPointerException("proxyAuthenticator == null");
                        }
                        throw new NullPointerException("socketFactory == null");
                    }
                    throw new NullPointerException("dns == null");
                }
                throw new IllegalArgumentException(Up.j(i6, "unexpected port: "));
            }
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        throw new NullPointerException("host == null");
    }

    public final boolean a(C0120a c0120a) {
        if (this.f3370b.equals(c0120a.f3370b) && this.f3372d.equals(c0120a.f3372d) && this.e.equals(c0120a.e) && this.f3373f.equals(c0120a.f3373f) && this.g.equals(c0120a.g) && Objects.equals(this.f3374h, c0120a.f3374h) && Objects.equals(this.f3375i, c0120a.f3375i) && Objects.equals(this.f3376j, c0120a.f3376j) && this.f3369a.e == c0120a.f3369a.e) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0120a) {
            C0120a c0120a = (C0120a) obj;
            if (this.f3369a.equals(c0120a.f3369a) && a(c0120a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3376j) + ((Objects.hashCode(this.f3375i) + ((Objects.hashCode(this.f3374h) + ((this.g.hashCode() + ((this.f3373f.hashCode() + ((this.e.hashCode() + ((this.f3372d.hashCode() + ((this.f3370b.hashCode() + ((this.f3369a.f3459i.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        r rVar = this.f3369a;
        sb.append(rVar.f3456d);
        sb.append(":");
        sb.append(rVar.e);
        sb.append(", proxySelector=");
        sb.append(this.g);
        sb.append("}");
        return sb.toString();
    }
}

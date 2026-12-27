package a5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class d implements c5.d {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f4694a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f4695b;

    public d(X509TrustManager x509TrustManager, Method method) {
        this.f4695b = method;
        this.f4694a = x509TrustManager;
    }

    @Override // c5.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            TrustAnchor trustAnchor = (TrustAnchor) this.f4695b.invoke(this.f4694a, x509Certificate);
            if (trustAnchor != null) {
                return trustAnchor.getTrustedCert();
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f4694a.equals(dVar.f4694a) && this.f4695b.equals(dVar.f4695b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f4695b.hashCode() * 31) + this.f4694a.hashCode();
    }
}

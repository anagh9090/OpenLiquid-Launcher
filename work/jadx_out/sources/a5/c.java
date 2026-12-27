package a5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class c extends com.bumptech.glide.e {
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f4693f;

    public c(Object obj, Method method) {
        this.e = obj;
        this.f4693f = method;
    }

    public final boolean equals(Object obj) {
        return obj instanceof c;
    }

    @Override // com.bumptech.glide.e
    public final List f(String str, List list) {
        try {
            return (List) this.f4693f.invoke(this.e, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e4) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e4.getMessage());
            sSLPeerUnverifiedException.initCause(e4);
            throw sSLPeerUnverifiedException;
        }
    }

    public final int hashCode() {
        return 0;
    }
}

package T4;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final C0120a f3359a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f3360b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f3361c;

    public K(C0120a c0120a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c0120a != null) {
            if (inetSocketAddress != null) {
                this.f3359a = c0120a;
                this.f3360b = proxy;
                this.f3361c = inetSocketAddress;
                return;
            }
            throw new NullPointerException("inetSocketAddress == null");
        }
        throw new NullPointerException("address == null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof K) {
            K k5 = (K) obj;
            if (k5.f3359a.equals(this.f3359a) && k5.f3360b.equals(this.f3360b) && k5.f3361c.equals(this.f3361c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3361c.hashCode() + ((this.f3360b.hashCode() + ((this.f3359a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f3361c + "}";
    }
}

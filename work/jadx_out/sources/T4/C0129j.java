package T4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* renamed from: T4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0129j {
    public static final C0129j e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0129j f3417f;
    public static final C0129j g;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3418a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3419b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f3420c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f3421d;

    static {
        C0127h c0127h = C0127h.f3409q;
        C0127h c0127h2 = C0127h.f3410r;
        C0127h c0127h3 = C0127h.f3411s;
        C0127h c0127h4 = C0127h.f3403k;
        C0127h c0127h5 = C0127h.f3405m;
        C0127h c0127h6 = C0127h.f3404l;
        C0127h c0127h7 = C0127h.f3406n;
        C0127h c0127h8 = C0127h.f3408p;
        C0127h c0127h9 = C0127h.f3407o;
        C0127h[] c0127hArr = {c0127h, c0127h2, c0127h3, c0127h4, c0127h5, c0127h6, c0127h7, c0127h8, c0127h9};
        C0127h[] c0127hArr2 = {c0127h, c0127h2, c0127h3, c0127h4, c0127h5, c0127h6, c0127h7, c0127h8, c0127h9, C0127h.f3401i, C0127h.f3402j, C0127h.g, C0127h.f3400h, C0127h.e, C0127h.f3399f, C0127h.f3398d};
        C0128i c0128i = new C0128i(true);
        c0128i.a(c0127hArr);
        L l2 = L.f3362l;
        L l5 = L.f3363m;
        c0128i.c(l2, l5);
        if (c0128i.f3413a) {
            c0128i.f3414b = true;
            new C0129j(c0128i);
            C0128i c0128i2 = new C0128i(true);
            c0128i2.a(c0127hArr2);
            c0128i2.c(l2, l5);
            if (c0128i2.f3413a) {
                c0128i2.f3414b = true;
                e = new C0129j(c0128i2);
                C0128i c0128i3 = new C0128i(true);
                c0128i3.a(c0127hArr2);
                c0128i3.c(l2, l5, L.f3364n, L.f3365o);
                if (c0128i3.f3413a) {
                    c0128i3.f3414b = true;
                    f3417f = new C0129j(c0128i3);
                    g = new C0129j(new C0128i(false));
                    return;
                }
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public C0129j(C0128i c0128i) {
        this.f3418a = c0128i.f3413a;
        this.f3420c = (String[]) c0128i.f3415c;
        this.f3421d = (String[]) c0128i.f3416d;
        this.f3419b = c0128i.f3414b;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (this.f3418a) {
            String[] strArr = this.f3421d;
            if (strArr == null || U4.b.n(U4.b.f3592i, strArr, sSLSocket.getEnabledProtocols())) {
                String[] strArr2 = this.f3420c;
                if (strArr2 != null && !U4.b.n(C0127h.f3396b, strArr2, sSLSocket.getEnabledCipherSuites())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0129j) {
            if (obj != this) {
                C0129j c0129j = (C0129j) obj;
                boolean z5 = c0129j.f3418a;
                boolean z6 = this.f3418a;
                if (z6 == z5) {
                    if (z6) {
                        if (!Arrays.equals(this.f3420c, c0129j.f3420c) || !Arrays.equals(this.f3421d, c0129j.f3421d) || this.f3419b != c0129j.f3419b) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f3418a) {
            return ((((527 + Arrays.hashCode(this.f3420c)) * 31) + Arrays.hashCode(this.f3421d)) * 31) + (!this.f3419b ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List list;
        if (!this.f3418a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        List list2 = null;
        String[] strArr = this.f3420c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(C0127h.a(str));
            }
            list = Collections.unmodifiableList(arrayList);
        } else {
            list = null;
        }
        sb.append(Objects.toString(list, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.f3421d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(L.a(str2));
            }
            list2 = Collections.unmodifiableList(arrayList2);
        }
        sb.append(Objects.toString(list2, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        sb.append(this.f3419b);
        sb.append(")");
        return sb.toString();
    }
}

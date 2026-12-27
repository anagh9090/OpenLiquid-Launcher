package T4;

import java.io.IOException;

/* loaded from: classes.dex */
public enum y {
    f3521l("http/1.0"),
    f3522m("http/1.1"),
    f3523n("spdy/3.1"),
    f3524o("h2"),
    f3525p("h2_prior_knowledge"),
    f3526q("quic");


    /* renamed from: k, reason: collision with root package name */
    public final String f3528k;

    y(String str) {
        this.f3528k = str;
    }

    public static y a(String str) {
        if (str.equals("http/1.0")) {
            return f3521l;
        }
        if (str.equals("http/1.1")) {
            return f3522m;
        }
        if (str.equals("h2_prior_knowledge")) {
            return f3525p;
        }
        if (str.equals("h2")) {
            return f3524o;
        }
        if (str.equals("spdy/3.1")) {
            return f3523n;
        }
        if (str.equals("quic")) {
            return f3526q;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3528k;
    }
}

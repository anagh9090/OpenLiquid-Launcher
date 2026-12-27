package d1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* renamed from: d1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1715i implements X0.f {

    /* renamed from: b, reason: collision with root package name */
    public final C1719m f21066b;

    /* renamed from: c, reason: collision with root package name */
    public final URL f21067c;

    /* renamed from: d, reason: collision with root package name */
    public final String f21068d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public URL f21069f;
    public volatile byte[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f21070h;

    public C1715i(URL url) {
        C1719m c1719m = InterfaceC1716j.f21071a;
        s1.f.c(url, "Argument must not be null");
        this.f21067c = url;
        this.f21068d = null;
        s1.f.c(c1719m, "Argument must not be null");
        this.f21066b = c1719m;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(X0.f.f4038a);
        }
        messageDigest.update(this.g);
    }

    public final String c() {
        String str = this.f21068d;
        if (str != null) {
            return str;
        }
        URL url = this.f21067c;
        s1.f.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f21069f == null) {
            if (TextUtils.isEmpty(this.e)) {
                String str = this.f21068d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f21067c;
                    s1.f.c(url, "Argument must not be null");
                    str = url.toString();
                }
                this.e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f21069f = new URL(this.e);
        }
        return this.f21069f;
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof C1715i) {
            C1715i c1715i = (C1715i) obj;
            if (c().equals(c1715i.c()) && this.f21066b.equals(c1715i.f21066b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        if (this.f21070h == 0) {
            int hashCode = c().hashCode();
            this.f21070h = hashCode;
            this.f21070h = this.f21066b.f21074b.hashCode() + (hashCode * 31);
        }
        return this.f21070h;
    }

    public final String toString() {
        return c();
    }

    public C1715i(String str) {
        C1719m c1719m = InterfaceC1716j.f21071a;
        this.f21067c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f21068d = str;
            s1.f.c(c1719m, "Argument must not be null");
            this.f21066b = c1719m;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}

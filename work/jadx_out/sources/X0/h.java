package X0;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class h {
    public static final T1.j e = new T1.j(12);

    /* renamed from: a, reason: collision with root package name */
    public final Object f4039a;

    /* renamed from: b, reason: collision with root package name */
    public final g f4040b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4041c;

    /* renamed from: d, reason: collision with root package name */
    public volatile byte[] f4042d;

    public h(String str, Object obj, g gVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f4041c = str;
            this.f4039a = obj;
            this.f4040b = gVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    public static h a(Object obj, String str) {
        return new h(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f4041c.equals(((h) obj).f4041c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4041c.hashCode();
    }

    public final String toString() {
        return Up.q(new StringBuilder("Option{key='"), this.f4041c, "'}");
    }
}

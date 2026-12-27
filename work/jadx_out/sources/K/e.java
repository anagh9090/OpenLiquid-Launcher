package K;

import D.v;
import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1804b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final g f1805a;

    static {
        Locale[] localeArr = new Locale[0];
        if (Build.VERSION.SDK_INT >= 24) {
            B2.a.f(v.b(localeArr));
        } else {
            new f(localeArr);
        }
    }

    public e(g gVar) {
        this.f1805a = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (this.f1805a.equals(((e) obj).f1805a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1805a.hashCode();
    }

    public final String toString() {
        return this.f1805a.toString();
    }
}

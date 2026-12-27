package u0;

import O4.g;
import com.google.android.gms.internal.ads.Up;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f24239a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24240b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24241c;

    /* renamed from: d, reason: collision with root package name */
    public final int f24242d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final int f24243f;
    public final int g;

    public a(int i6, int i7, String str, String str2, String str3, boolean z5) {
        int i8;
        this.f24239a = str;
        this.f24240b = str2;
        this.f24241c = z5;
        this.f24242d = i6;
        this.e = str3;
        this.f24243f = i7;
        Locale locale = Locale.US;
        I4.d.d(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        I4.d.d(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (g.q0(upperCase, "INT")) {
            i8 = 3;
        } else if (!g.q0(upperCase, "CHAR") && !g.q0(upperCase, "CLOB") && !g.q0(upperCase, "TEXT")) {
            if (g.q0(upperCase, "BLOB")) {
                i8 = 5;
            } else if (!g.q0(upperCase, "REAL") && !g.q0(upperCase, "FLOA") && !g.q0(upperCase, "DOUB")) {
                i8 = 1;
            } else {
                i8 = 4;
            }
        } else {
            i8 = 2;
        }
        this.g = i8;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f24242d == aVar.f24242d) {
                    if (this.f24239a.equals(aVar.f24239a) && this.f24241c == aVar.f24241c) {
                        int i6 = aVar.f24243f;
                        String str = aVar.e;
                        String str2 = this.e;
                        int i7 = this.f24243f;
                        if (i7 != 1 || i6 != 2 || str2 == null || e5.b.q(str2, str)) {
                            if (i7 != 2 || i6 != 1 || str == null || e5.b.q(str, str2)) {
                                if (i7 != 0 && i7 == i6) {
                                    if (str2 != null) {
                                        if (!e5.b.q(str2, str)) {
                                            return false;
                                        }
                                    } else if (str != null) {
                                        return false;
                                    }
                                }
                                if (this.g != aVar.g) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = ((this.f24239a.hashCode() * 31) + this.g) * 31;
        if (this.f24241c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((hashCode + i6) * 31) + this.f24242d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f24239a);
        sb.append("', type='");
        sb.append(this.f24240b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.f24241c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f24242d);
        sb.append(", defaultValue='");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        return Up.q(sb, str, "'}");
    }
}

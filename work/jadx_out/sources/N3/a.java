package N3;

import android.net.Uri;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f2184a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2185b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2186c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f2187d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2188f;
    public final String g;

    public a(long j6, String str, String str2, Uri uri, long j7) {
        this.f2184a = j6;
        str = str == null ? "" : str;
        this.f2185b = str;
        this.f2186c = str2;
        this.f2187d = uri;
        this.e = j7;
        Locale locale = Locale.ROOT;
        this.f2188f = str.toLowerCase(locale);
        String str3 = "?";
        if (!str.isEmpty()) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                str3 = new String(Character.toChars(trim.codePointAt(0))).toUpperCase(locale);
            }
        }
        this.g = str3;
    }
}

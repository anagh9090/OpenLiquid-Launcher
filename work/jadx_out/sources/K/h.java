package K;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final LocaleList f1808a;

    public h(Object obj) {
        this.f1808a = B2.a.f(obj);
    }

    @Override // K.g
    public final Object a() {
        return this.f1808a;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        equals = this.f1808a.equals(((g) obj).a());
        return equals;
    }

    @Override // K.g
    public final Locale get() {
        Locale locale;
        locale = this.f1808a.get(0);
        return locale;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f1808a.hashCode();
        return hashCode;
    }

    public final String toString() {
        String localeList;
        localeList = this.f1808a.toString();
        return localeList;
    }
}

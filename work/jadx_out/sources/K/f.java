package K;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class f implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final Locale[] f1806b = new Locale[0];

    /* renamed from: a, reason: collision with root package name */
    public final Locale[] f1807a;

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        int i6 = e.f1804b;
        String[] split = "en-Latn".split("-", -1);
        if (split.length > 2) {
            new Locale(split[0], split[1], split[2]);
        } else if (split.length > 1) {
            new Locale(split[0], split[1]);
        } else {
            if (split.length == 1) {
                new Locale(split[0]);
                return;
            }
            throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
        }
    }

    public f(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f1807a = f1806b;
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < localeArr.length; i6++) {
            Locale locale = localeArr[i6];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    locale2.getLanguage();
                    String country = locale2.getCountry();
                    if (country != null && !country.isEmpty()) {
                        locale2.getCountry();
                    }
                    hashSet.add(locale2);
                }
            } else {
                throw new NullPointerException(AbstractC1854a.n(i6, "list[", "] is null"));
            }
        }
        this.f1807a = (Locale[]) arrayList.toArray(new Locale[0]);
    }

    @Override // K.g
    public final Object a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        Locale[] localeArr = ((f) obj).f1807a;
        Locale[] localeArr2 = this.f1807a;
        if (localeArr2.length != localeArr.length) {
            return false;
        }
        for (int i6 = 0; i6 < localeArr2.length; i6++) {
            if (!localeArr2[i6].equals(localeArr[i6])) {
                return false;
            }
        }
        return true;
    }

    @Override // K.g
    public final Locale get() {
        Locale[] localeArr = this.f1807a;
        if (localeArr.length > 0) {
            return localeArr[0];
        }
        return null;
    }

    public final int hashCode() {
        int i6 = 1;
        for (Locale locale : this.f1807a) {
            i6 = (i6 * 31) + locale.hashCode();
        }
        return i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i6 = 0;
        while (true) {
            Locale[] localeArr = this.f1807a;
            if (i6 < localeArr.length) {
                sb.append(localeArr[i6]);
                if (i6 < localeArr.length - 1) {
                    sb.append(',');
                }
                i6++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}

package T4;

import java.text.DateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: T4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0130k {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f3422j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f3423k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f3424l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f3425m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    public final String f3426a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3427b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3428c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3429d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3430f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3431h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3432i;

    public C0130k(String str, String str2, long j6, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f3426a = str;
        this.f3427b = str2;
        this.f3428c = j6;
        this.f3429d = str3;
        this.e = str4;
        this.f3430f = z5;
        this.g = z6;
        this.f3432i = z7;
        this.f3431h = z8;
    }

    public static int a(int i6, int i7, String str, boolean z5) {
        boolean z6;
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != ':')))) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6 == (!z5)) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static long b(int i6, String str) {
        int a6 = a(0, i6, str, false);
        Pattern pattern = f3425m;
        Matcher matcher = pattern.matcher(str);
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        while (a6 < i6) {
            int a7 = a(a6 + 1, i6, str, true);
            matcher.region(a6, a7);
            if (i8 == -1 && matcher.usePattern(pattern).matches()) {
                i8 = Integer.parseInt(matcher.group(1));
                i11 = Integer.parseInt(matcher.group(2));
                i12 = Integer.parseInt(matcher.group(3));
            } else if (i9 == -1 && matcher.usePattern(f3424l).matches()) {
                i9 = Integer.parseInt(matcher.group(1));
            } else {
                if (i10 == -1) {
                    Pattern pattern2 = f3423k;
                    if (matcher.usePattern(pattern2).matches()) {
                        i10 = pattern2.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i7 == -1 && matcher.usePattern(f3422j).matches()) {
                    i7 = Integer.parseInt(matcher.group(1));
                }
            }
            a6 = a(a7 + 1, i6, str, false);
        }
        if (i7 >= 70 && i7 <= 99) {
            i7 += 1900;
        }
        if (i7 >= 0 && i7 <= 69) {
            i7 += 2000;
        }
        if (i7 >= 1601) {
            if (i10 != -1) {
                if (i9 >= 1 && i9 <= 31) {
                    if (i8 >= 0 && i8 <= 23) {
                        if (i11 >= 0 && i11 <= 59) {
                            if (i12 >= 0 && i12 <= 59) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(U4.b.f3591h);
                                gregorianCalendar.setLenient(false);
                                gregorianCalendar.set(1, i7);
                                gregorianCalendar.set(2, i10 - 1);
                                gregorianCalendar.set(5, i9);
                                gregorianCalendar.set(11, i8);
                                gregorianCalendar.set(12, i11);
                                gregorianCalendar.set(13, i12);
                                gregorianCalendar.set(14, 0);
                                return gregorianCalendar.getTimeInMillis();
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    }
                    throw new IllegalArgumentException();
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0130k)) {
            return false;
        }
        C0130k c0130k = (C0130k) obj;
        if (!c0130k.f3426a.equals(this.f3426a) || !c0130k.f3427b.equals(this.f3427b) || !c0130k.f3429d.equals(this.f3429d) || !c0130k.e.equals(this.e) || c0130k.f3428c != this.f3428c || c0130k.f3430f != this.f3430f || c0130k.g != this.g || c0130k.f3431h != this.f3431h || c0130k.f3432i != this.f3432i) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = (this.e.hashCode() + ((this.f3429d.hashCode() + ((this.f3427b.hashCode() + ((this.f3426a.hashCode() + 527) * 31)) * 31)) * 31)) * 31;
        long j6 = this.f3428c;
        return ((((((((hashCode + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (!this.f3430f ? 1 : 0)) * 31) + (!this.g ? 1 : 0)) * 31) + (!this.f3431h ? 1 : 0)) * 31) + (!this.f3432i ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3426a);
        sb.append('=');
        sb.append(this.f3427b);
        if (this.f3431h) {
            long j6 = this.f3428c;
            if (j6 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(((DateFormat) X4.c.f4086a.get()).format(new Date(j6)));
            }
        }
        if (!this.f3432i) {
            sb.append("; domain=");
            sb.append(this.f3429d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f3430f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}

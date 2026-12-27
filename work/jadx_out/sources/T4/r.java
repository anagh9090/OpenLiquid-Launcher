package T4;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f3452j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f3453a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3454b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3455c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3456d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final List f3457f;
    public final List g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3458h;

    /* renamed from: i, reason: collision with root package name */
    public final String f3459i;

    public r(q qVar) {
        List list;
        this.f3453a = qVar.f3446b;
        String str = (String) qVar.f3448d;
        this.f3454b = g(0, str.length(), str, false);
        String str2 = (String) qVar.e;
        this.f3455c = g(0, str2.length(), str2, false);
        this.f3456d = (String) qVar.f3449f;
        int i6 = qVar.f3447c;
        this.e = i6 == -1 ? b(qVar.f3446b) : i6;
        this.f3457f = h((ArrayList) qVar.f3450h, false);
        ArrayList arrayList = (ArrayList) qVar.f3451i;
        if (arrayList != null) {
            list = h(arrayList, true);
        } else {
            list = null;
        }
        this.g = list;
        String str3 = (String) qVar.g;
        this.f3458h = str3 != null ? g(0, str3.length(), str3, false) : null;
        this.f3459i = qVar.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [d5.f] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r4v1, types: [d5.f, java.lang.Object] */
    public static String a(String str, int i6, int i7, String str2, boolean z5, boolean z6, boolean z7, boolean z8) {
        String str3;
        int i8 = i6;
        while (i8 < i7) {
            int codePointAt = str.codePointAt(i8);
            if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z8) && str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z5 && (!z6 || i(str, i8, i7)))) && (codePointAt != 43 || !z7)))) {
                i8 += Character.charCount(codePointAt);
            } else {
                ?? obj = new Object();
                obj.S(str, i6, i8);
                ?? r11 = 0;
                while (i8 < i7) {
                    int codePointAt2 = str.codePointAt(i8);
                    if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z7) {
                            if (z5) {
                                str3 = "+";
                            } else {
                                str3 = "%2B";
                            }
                            obj.S(str3, 0, str3.length());
                        } else if (codePointAt2 >= 32 && codePointAt2 != 127 && ((codePointAt2 < 128 || !z8) && str2.indexOf(codePointAt2) == -1 && (codePointAt2 != 37 || (z5 && (!z6 || i(str, i8, i7)))))) {
                            obj.T(codePointAt2);
                        } else {
                            if (r11 == 0) {
                                r11 = new Object();
                            }
                            r11.T(codePointAt2);
                            while (!r11.z()) {
                                byte C2 = r11.C();
                                obj.O(37);
                                char[] cArr = f3452j;
                                obj.O(cArr[((C2 & 255) >> 4) & 15]);
                                obj.O(cArr[C2 & 15]);
                            }
                        }
                    }
                    i8 += Character.charCount(codePointAt2);
                    r11 = r11;
                }
                return obj.I();
            }
        }
        return str.substring(i6, i7);
    }

    public static int b(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [d5.f, java.lang.Object] */
    public static String g(int i6, int i7, String str, boolean z5) {
        int i8;
        int i9 = i6;
        while (i9 < i7) {
            char charAt = str.charAt(i9);
            if (charAt != '%' && (charAt != '+' || !z5)) {
                i9++;
            } else {
                ?? obj = new Object();
                obj.S(str, i6, i9);
                while (i9 < i7) {
                    int codePointAt = str.codePointAt(i9);
                    if (codePointAt == 37 && (i8 = i9 + 2) < i7) {
                        int e = U4.b.e(str.charAt(i9 + 1));
                        int e4 = U4.b.e(str.charAt(i8));
                        if (e != -1 && e4 != -1) {
                            obj.O((e << 4) + e4);
                            i9 = i8;
                        }
                        obj.T(codePointAt);
                    } else {
                        if (codePointAt == 43 && z5) {
                            obj.O(32);
                        }
                        obj.T(codePointAt);
                    }
                    i9 += Character.charCount(codePointAt);
                }
                return obj.I();
            }
        }
        return str.substring(i6, i7);
    }

    public static List h(ArrayList arrayList, boolean z5) {
        String str;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            String str2 = (String) arrayList.get(i6);
            if (str2 != null) {
                str = g(0, str2.length(), str2, z5);
            } else {
                str = null;
            }
            arrayList2.add(str);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public static boolean i(String str, int i6, int i7) {
        int i8 = i6 + 2;
        if (i8 < i7 && str.charAt(i6) == '%' && U4.b.e(str.charAt(i6 + 1)) != -1 && U4.b.e(str.charAt(i8)) != -1) {
            return true;
        }
        return false;
    }

    public static ArrayList j(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 <= str.length()) {
            int indexOf = str.indexOf(38, i6);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i6);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i6, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i6, indexOf));
                arrayList.add(null);
            }
            i6 = indexOf + 1;
        }
        return arrayList;
    }

    public final String c() {
        if (this.f3455c.isEmpty()) {
            return "";
        }
        int length = this.f3453a.length() + 3;
        String str = this.f3459i;
        return str.substring(str.indexOf(58, length) + 1, str.indexOf(64));
    }

    public final ArrayList d() {
        int length = this.f3453a.length() + 3;
        String str = this.f3459i;
        int indexOf = str.indexOf(47, length);
        int g = U4.b.g(indexOf, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < g) {
            int i6 = indexOf + 1;
            int h6 = U4.b.h(str, i6, g, '/');
            arrayList.add(str.substring(i6, h6));
            indexOf = h6;
        }
        return arrayList;
    }

    public final String e() {
        if (this.g == null) {
            return null;
        }
        String str = this.f3459i;
        int indexOf = str.indexOf(63) + 1;
        return str.substring(indexOf, U4.b.h(str, indexOf, str.length(), '#'));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof r) && ((r) obj).f3459i.equals(this.f3459i)) {
            return true;
        }
        return false;
    }

    public final String f() {
        if (this.f3454b.isEmpty()) {
            return "";
        }
        int length = this.f3453a.length() + 3;
        String str = this.f3459i;
        return str.substring(length, U4.b.g(length, str.length(), str, ":@"));
    }

    public final int hashCode() {
        return this.f3459i.hashCode();
    }

    public final String k() {
        q qVar;
        try {
            qVar = new q();
            qVar.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            qVar = null;
        }
        qVar.getClass();
        qVar.f3448d = a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        qVar.e = a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return qVar.a().f3459i;
    }

    public final URI l() {
        ArrayList arrayList;
        q qVar = new q();
        String str = this.f3453a;
        qVar.f3446b = str;
        qVar.f3448d = f();
        qVar.e = c();
        qVar.f3449f = this.f3456d;
        int b2 = b(str);
        int i6 = this.e;
        if (i6 == b2) {
            i6 = -1;
        }
        qVar.f3447c = i6;
        ArrayList arrayList2 = (ArrayList) qVar.f3450h;
        arrayList2.clear();
        arrayList2.addAll(d());
        String e = e();
        String str2 = null;
        if (e != null) {
            arrayList = j(a(e, 0, e.length(), " \"'<>#", true, false, true, true));
        } else {
            arrayList = null;
        }
        qVar.f3451i = arrayList;
        if (this.f3458h != null) {
            String str3 = this.f3459i;
            str2 = str3.substring(str3.indexOf(35) + 1);
        }
        qVar.g = str2;
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            String str4 = (String) arrayList2.get(i7);
            arrayList2.set(i7, a(str4, 0, str4.length(), "[]", true, true, false, true));
        }
        ArrayList arrayList3 = (ArrayList) qVar.f3451i;
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i8 = 0; i8 < size2; i8++) {
                String str5 = (String) ((ArrayList) qVar.f3451i).get(i8);
                if (str5 != null) {
                    ((ArrayList) qVar.f3451i).set(i8, a(str5, 0, str5.length(), "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str6 = (String) qVar.g;
        if (str6 != null) {
            qVar.g = a(str6, 0, str6.length(), " \"#<>\\^`{|}", true, true, false, false);
        }
        String qVar2 = qVar.toString();
        try {
            return new URI(qVar2);
        } catch (URISyntaxException e4) {
            try {
                return URI.create(qVar2.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e4);
            }
        }
    }

    public final String toString() {
        return this.f3459i;
    }
}

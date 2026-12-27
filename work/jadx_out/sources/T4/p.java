package T4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f3444a;

    public p(o oVar) {
        ArrayList arrayList = oVar.f3443a;
        this.f3444a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static void a(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                int length = str.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char charAt = str.charAt(i6);
                    if (charAt <= ' ' || charAt >= 127) {
                        Object[] objArr = {Integer.valueOf(charAt), Integer.valueOf(i6), str};
                        byte[] bArr = U4.b.f3586a;
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", objArr));
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty");
        }
        throw new NullPointerException("name == null");
    }

    public static void b(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    Object[] objArr = {Integer.valueOf(charAt), Integer.valueOf(i6), str2, str};
                    byte[] bArr = U4.b.f3586a;
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in %s value: %s", objArr));
                }
            }
            return;
        }
        throw new NullPointerException(AbstractC1854a.o("value for name ", str2, " == null"));
    }

    public static p f(String... strArr) {
        if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            for (int i6 = 0; i6 < strArr2.length; i6++) {
                String str = strArr2[i6];
                if (str != null) {
                    strArr2[i6] = str.trim();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            for (int i7 = 0; i7 < strArr2.length; i7 += 2) {
                String str2 = strArr2[i7];
                String str3 = strArr2[i7 + 1];
                a(str2);
                b(str3, str2);
            }
            return new p(strArr2);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    public final String c(String str) {
        String[] strArr = this.f3444a;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String d(int i6) {
        return this.f3444a[i6 * 2];
    }

    public final o e() {
        o oVar = new o(0);
        Collections.addAll(oVar.f3443a, this.f3444a);
        return oVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof p) && Arrays.equals(((p) obj).f3444a, this.f3444a)) {
            return true;
        }
        return false;
    }

    public final int g() {
        return this.f3444a.length / 2;
    }

    public final String h(int i6) {
        return this.f3444a[(i6 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3444a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int g = g();
        for (int i6 = 0; i6 < g; i6++) {
            sb.append(d(i6));
            sb.append(": ");
            sb.append(h(i6));
            sb.append("\n");
        }
        return sb.toString();
    }

    public p(String[] strArr) {
        this.f3444a = strArr;
    }
}

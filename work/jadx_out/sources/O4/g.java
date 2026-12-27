package O4;

/* loaded from: classes.dex */
public abstract class g extends f {
    public static boolean q0(String str, String str2) {
        if (str.indexOf(str2, 0) < 0) {
            return false;
        }
        return true;
    }

    public static boolean r0(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean s0(String str, String str2) {
        I4.d.e(str, "<this>");
        return str.startsWith(str2);
    }

    public static CharSequence t0(String str) {
        int i6;
        boolean z5;
        I4.d.e(str, "<this>");
        int length = str.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length) {
            if (!z6) {
                i6 = i7;
            } else {
                i6 = length;
            }
            char charAt = str.charAt(i6);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z6) {
                if (!z5) {
                    z6 = true;
                } else {
                    i7++;
                }
            } else {
                if (!z5) {
                    break;
                }
                length--;
            }
        }
        return str.subSequence(i7, length + 1);
    }
}

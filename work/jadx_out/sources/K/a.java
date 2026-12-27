package K;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class a {
    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            I.a.b(30);
        }
        if (i6 >= 30) {
            I.a.b(31);
        }
        if (i6 >= 30) {
            I.a.b(33);
        }
        if (i6 >= 30) {
            I.a.b(1000000);
        }
    }

    public static final boolean a() {
        Integer num;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 31) {
            if (i6 >= 30) {
                String str = Build.VERSION.CODENAME;
                I4.d.d(str, "CODENAME");
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    String upperCase = str.toUpperCase(locale);
                    I4.d.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    Integer num2 = null;
                    if (upperCase.equals("BAKLAVA")) {
                        num = 0;
                    } else {
                        num = null;
                    }
                    String upperCase2 = "S".toUpperCase(locale);
                    I4.d.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (upperCase2.equals("BAKLAVA")) {
                        num2 = 0;
                    }
                    if (num != null && num2 != null) {
                        if (num.intValue() >= num2.intValue()) {
                            return true;
                        }
                    } else if (num == null && num2 == null) {
                        String upperCase3 = str.toUpperCase(locale);
                        I4.d.d(upperCase3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        String upperCase4 = "S".toUpperCase(locale);
                        I4.d.d(upperCase4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                        if (upperCase3.compareTo(upperCase4) >= 0) {
                            return true;
                        }
                    } else if (num != null) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

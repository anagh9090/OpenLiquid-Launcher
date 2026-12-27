package b4;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.C0898l7;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.weather.model.openweathermodel.Weather;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public abstract class d {
    public static double a(double d6, double d7) {
        if (!g(Double.valueOf(d6))) {
            return 0.0d;
        }
        return Math.max(0.0d, Math.min(d7, d6));
    }

    public static double b(double d6, boolean z5) {
        if (z5) {
            return d6;
        }
        return ((d6 * 9.0d) / 5.0d) + 32.0d;
    }

    public static double c(double d6, boolean z5) {
        double d7;
        if (!g(Double.valueOf(d6)) || d6 <= 0.0d) {
            return 0.0d;
        }
        if (z5) {
            d7 = 3.6d;
        } else {
            d7 = 1.609344d;
        }
        return d6 / d7;
    }

    public static double d(Double d6, double d7) {
        if (g(d6)) {
            return d6.doubleValue();
        }
        return d7;
    }

    public static double e(Double d6, Double d7, Double d8, double d9) {
        if (g(d6)) {
            return d6.doubleValue();
        }
        if (g(d7)) {
            return d7.doubleValue();
        }
        if (g(d8)) {
            return d8.doubleValue();
        }
        return d9;
    }

    public static long f(Long l2, Long l5) {
        if (l2 != null && l2.longValue() > 0) {
            return l2.longValue();
        }
        if (l5 == null || l5.longValue() <= 0) {
            return 0L;
        }
        return l5.longValue();
    }

    public static boolean g(Double d6) {
        if (d6 != null && !d6.isNaN() && !d6.isInfinite()) {
            return true;
        }
        return false;
    }

    public static boolean h(long j6, long j7, long j8) {
        long currentTimeMillis;
        if (j6 > 0 && j7 > 0 && j8 > j7) {
            if (j6 < j7 || j6 > j8) {
                return true;
            }
            return false;
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        if (j6 > 0) {
            currentTimeMillis = j6 * 1000;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(11);
        if (i6 <= 6 || i6 >= 18) {
            return true;
        }
        return false;
    }

    public static boolean i(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return false;
        }
        int length = trim.length();
        boolean z5 = false;
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = trim.charAt(i6);
            if (charAt >= '0' && charAt <= '9') {
                z5 = true;
            } else if (charAt != '.' && charAt != ',' && charAt != '-' && charAt != '+' && charAt != ' ') {
                return false;
            }
        }
        return z5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Weather j(String str, String str2, double d6, double d7, boolean z5) {
        String str3;
        int i6;
        Weather weather = new Weather();
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str.trim().toLowerCase(Locale.US);
        }
        if (!TextUtils.isEmpty(str2)) {
            str4 = str2.trim();
        }
        str3.getClass();
        String str5 = "50d";
        String str6 = "04d";
        String str7 = "11n";
        char c6 = 65535;
        switch (str3.hashCode()) {
            case -1939685667:
                if (str3.equals("thunder-rain")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1877327396:
                if (str3.equals("partly-cloudy-night")) {
                    c6 = 1;
                    break;
                }
                break;
            case -1357518620:
                if (str3.equals("cloudy")) {
                    c6 = 2;
                    break;
                }
                break;
            case -1334895388:
                if (str3.equals("thunder")) {
                    c6 = 3;
                    break;
                }
                break;
            case -1272070116:
                if (str3.equals("clear-day")) {
                    c6 = 4;
                    break;
                }
                break;
            case -1220199061:
                if (str3.equals("thunder-showers-night")) {
                    c6 = 5;
                    break;
                }
                break;
            case -744561636:
                if (str3.equals("rain-snow")) {
                    c6 = 6;
                    break;
                }
                break;
            case -727037721:
                if (str3.equals("rain-snow-showers-day")) {
                    c6 = 7;
                    break;
                }
                break;
            case -113011281:
                if (str3.equals("thunder-showers-day")) {
                    c6 = '\b';
                    break;
                }
                break;
            case 101566:
                if (str3.equals("fog")) {
                    c6 = '\t';
                    break;
                }
                break;
            case 3194844:
                if (str3.equals("hail")) {
                    c6 = '\n';
                    break;
                }
                break;
            case 3492756:
                if (str3.equals("rain")) {
                    c6 = 11;
                    break;
                }
                break;
            case 3535235:
                if (str3.equals("snow")) {
                    c6 = '\f';
                    break;
                }
                break;
            case 3649544:
                if (str3.equals("wind")) {
                    c6 = '\r';
                    break;
                }
                break;
            case 109522651:
                if (str3.equals("sleet")) {
                    c6 = 14;
                    break;
                }
                break;
            case 974130836:
                if (str3.equals("showers-night")) {
                    c6 = 15;
                    break;
                }
                break;
            case 1405878947:
                if (str3.equals("rain-snow-showers-night")) {
                    c6 = 16;
                    break;
                }
                break;
            case 1538432280:
                if (str3.equals("showers-day")) {
                    c6 = 17;
                    break;
                }
                break;
            case 1615757464:
                if (str3.equals("clear-night")) {
                    c6 = 18;
                    break;
                }
                break;
            case 1959621582:
                if (str3.equals("snow-showers-day")) {
                    c6 = 19;
                    break;
                }
                break;
            case 2010124234:
                if (str3.equals("snow-showers-night")) {
                    c6 = 20;
                    break;
                }
                break;
            case 2076246624:
                if (str3.equals("partly-cloudy-day")) {
                    c6 = 21;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                if (!z5) {
                    str7 = "11d";
                }
                i6 = 201;
                break;
            case 1:
                str7 = "02n";
                i6 = 801;
                break;
            case 2:
                if (d7 < 85.0d) {
                    i6 = 803;
                } else {
                    i6 = 804;
                }
                if (z5) {
                    str6 = "04n";
                }
                str7 = str6;
                break;
            case 3:
                if (!z5) {
                    str7 = "11d";
                }
                i6 = 211;
                break;
            case 4:
                str7 = "01d";
                i6 = 800;
                break;
            case 5:
                i6 = 200;
                break;
            case 6:
                if (!z5) {
                    str7 = "13d";
                } else {
                    str7 = "13n";
                }
                i6 = 615;
                break;
            case 7:
                str7 = "13d";
                i6 = 616;
                break;
            case '\b':
                str7 = "11d";
                i6 = 200;
                break;
            case '\t':
                if (z5) {
                    str5 = "50n";
                }
                i6 = 741;
                str7 = str5;
                break;
            case '\n':
                if (z5) {
                    str7 = "09n";
                } else {
                    str7 = "09d";
                }
                i6 = 521;
                break;
            case 11:
                if (!str4.toLowerCase(Locale.US).contains("drizzle") && (d6 <= 0.0d || d6 >= 0.5d)) {
                    if (d6 >= 7.5d) {
                        if (!z5) {
                            str7 = "10d";
                        } else {
                            str7 = "10n";
                        }
                        i6 = 502;
                        break;
                    } else if (d6 < 2.5d) {
                        if (!z5) {
                            str7 = "10d";
                        } else {
                            str7 = "10n";
                        }
                        i6 = 500;
                        break;
                    } else {
                        if (!z5) {
                            str7 = "10d";
                        } else {
                            str7 = "10n";
                        }
                        i6 = 501;
                        break;
                    }
                } else {
                    if (z5) {
                        str7 = "09n";
                    } else {
                        str7 = "09d";
                    }
                    i6 = Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
                    break;
                }
                break;
            case '\f':
                if (!z5) {
                    str7 = "13d";
                } else {
                    str7 = "13n";
                }
                i6 = 601;
                break;
            case '\r':
                if (z5) {
                    str5 = "50n";
                }
                i6 = 751;
                str7 = str5;
                break;
            case 14:
                if (!z5) {
                    str7 = "13d";
                } else {
                    str7 = "13n";
                }
                i6 = 611;
                break;
            case 15:
                str7 = "09n";
                i6 = 500;
                break;
            case 16:
                str7 = "13n";
                i6 = 616;
                break;
            case 17:
                str7 = "09d";
                i6 = 500;
                break;
            case 18:
                str7 = "01n";
                i6 = 800;
                break;
            case 19:
                str7 = "13d";
                i6 = 621;
                break;
            case 20:
                str7 = "13n";
                i6 = 621;
                break;
            case C0898l7.zzm /* 21 */:
                str7 = "02d";
                i6 = 801;
                break;
            default:
                if (z5) {
                    str6 = "04n";
                }
                str7 = str6;
                i6 = 803;
                break;
        }
        weather.setId(i6);
        weather.setIcon(str7);
        if (!TextUtils.isEmpty(str4)) {
            str3 = str4;
        }
        weather.setMain(str3);
        weather.setDescription(str4);
        return weather;
    }

    public static int k(double d6) {
        if (!g(Double.valueOf(d6))) {
            return 0;
        }
        return ((((int) Math.round(d6)) % 360) + 360) % 360;
    }

    public static long l(long j6, Long l2) {
        if (l2 != null && l2.longValue() > 0) {
            return l2.longValue();
        }
        return j6;
    }
}

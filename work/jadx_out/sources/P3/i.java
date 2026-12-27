package P3;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import java.util.Calendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import w3.j0;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f2527a = Pattern.compile("^(\\d{4})[-_]?(\\d{2})[-_]?(\\d{2})[_\\-\\s]+(.*)$");

    public static l a(String str, String str2, long j6) {
        long j7;
        h c6 = c(str2);
        String str3 = (String) c6.f2525c;
        if (str3 == null) {
            str3 = "liquid";
        }
        String str4 = str3;
        long j8 = c6.f2523a;
        if (j8 > 0) {
            j7 = j8;
        } else {
            j7 = j6;
        }
        int hashCode = str.hashCode();
        int HSVToColor = Color.HSVToColor(new float[]{Math.abs(hashCode % 360), 0.58f, 0.72f});
        return new l(str, 0, (String) c6.f2524b, str4, 0, str2, 3, 0, 68, 0, 50, 62, 45, 45, HSVToColor, H.a.c(HSVToColor, 0.35f, -1), 14, c6.f2526d, 0, 0, 0, "dark".equals(str4), HSVToColor, Color.HSVToColor(new float[]{Math.abs((hashCode + 45) % 360), 0.65f, 0.28f}), j7);
    }

    public static l b(String str, String str2, Bitmap bitmap, long j6) {
        long j7;
        float f6;
        float f7;
        float f8;
        int i6;
        boolean z5;
        int i7;
        int round;
        int i8;
        int i9;
        h c6 = c(str2);
        long j8 = c6.f2523a;
        if (j8 > 0) {
            j7 = j8;
        } else {
            j7 = j6;
        }
        int max = Math.max(1, bitmap.getWidth());
        int max2 = Math.max(1, bitmap.getHeight());
        int max3 = Math.max(1, max / 24);
        int max4 = Math.max(1, max2 / 40);
        float[] fArr = new float[3];
        int i10 = 0;
        double d6 = 0.0d;
        double d7 = 0.0d;
        double d8 = 0.0d;
        for (int i11 = max4 / 2; i11 < max2; i11 += max4) {
            int i12 = max3 / 2;
            while (i12 < max) {
                int pixel = bitmap.getPixel(i12, i11);
                int red = Color.red(pixel);
                int green = Color.green(pixel);
                int blue = Color.blue(pixel);
                int i13 = max2;
                int i14 = max3;
                double d9 = ((blue * 0.0722d) + ((green * 0.7152d) + (red * 0.2126d))) / 255.0d;
                Color.RGBToHSV(red, green, blue, fArr);
                d6 += d9;
                d8 = (d9 * d9) + d8;
                d7 += fArr[1];
                i10++;
                i12 += i14;
                max2 = i13;
                max3 = i14;
            }
        }
        if (i10 > 0) {
            f6 = (float) (d6 / i10);
        } else {
            f6 = 0.45f;
        }
        if (i10 > 0) {
            f7 = (float) Math.sqrt(Math.max(0.0d, (d8 / i10) - (f6 * f6)));
        } else {
            f7 = 0.2f;
        }
        if (i10 > 0) {
            f8 = (float) (d7 / i10);
        } else {
            f8 = 0.35f;
        }
        androidx.emoji2.text.m mVar = new androidx.emoji2.text.m(bitmap);
        mVar.f5976a = 12;
        h0.e b2 = mVar.b();
        h0.d dVar = b2.f21611d;
        if (dVar != null) {
            i6 = dVar.f21604d;
        } else {
            i6 = -11898971;
        }
        int a6 = b2.a(h0.f.e, i6);
        int a7 = b2.a(h0.f.f21612d, a6);
        int a8 = b2.a(h0.f.f21613f, b2.a(h0.f.f21615i, -15195594));
        float f9 = 0.42f;
        if (f6 < 0.42f) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i15 = c6.f2526d;
        String str3 = (String) c6.f2525c;
        if (str3 == null) {
            if (i15 == 1) {
                str3 = "christmas";
            } else if (f6 < 0.3f) {
                str3 = "dark";
            } else {
                str3 = "liquid";
            }
        }
        if (f6 < 0.26f && f8 < 0.42f) {
            i7 = 0;
        } else if (f8 >= 0.56f && f6 >= 0.28f && f6 <= 0.65f) {
            i7 = 2;
        } else {
            i7 = 3;
        }
        int c7 = H.a.c(a7, 0.35f, a6) | (-16777216);
        if (z5) {
            f9 = 0.28f;
        }
        int c8 = H.a.c(a6, f9, -1) | (-16777216);
        if (i7 == 0) {
            round = 0;
        } else if (i7 == 2) {
            round = 18;
        } else {
            round = Math.round((Math.min(1.0f, f8) * 4.0f) + 12.0f);
        }
        int f10 = j0.f(bitmap);
        int max5 = Math.max(62, Math.min(76, Math.round((f7 * 36.0f) + 64.0f)));
        if (i15 == 0) {
            if (f6 < 0.28f) {
                i8 = a6;
                i9 = 7;
            } else if ("nature".equals(str3)) {
                i8 = a6;
                i9 = 6;
            } else if (f8 >= 0.32f) {
                i8 = a6;
                i9 = 2;
            }
            return new l(str, 0, (String) c6.f2524b, str3, 0, str2, i7, 0, max5, 0, 50, 62, f10, 45, c7, c8, round, i9, 0, 0, 0, z5, i8 | (-16777216), a8 | (-16777216), j7);
        }
        i8 = a6;
        i9 = i15;
        return new l(str, 0, (String) c6.f2524b, str3, 0, str2, i7, 0, max5, 0, 50, 62, f10, 45, c7, c8, round, i9, 0, 0, 0, z5, i8 | (-16777216), a8 | (-16777216), j7);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h c(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return new h("New Theme", (String) null, 0L, 0);
        }
        String trim = str.trim();
        int lastIndexOf = trim.lastIndexOf(46);
        int i6 = 0;
        if (lastIndexOf > 0) {
            trim = trim.substring(0, lastIndexOf);
        }
        String lowerCase = trim.toLowerCase(Locale.US);
        if (lowerCase.startsWith("bg_theme_")) {
            trim = trim.substring(9);
        } else if (lowerCase.startsWith("theme_")) {
            trim = trim.substring(6);
        }
        Matcher matcher = f2527a.matcher(trim);
        long j6 = 0;
        if (matcher.matches()) {
            try {
                int parseInt = Integer.parseInt(matcher.group(1));
                int parseInt2 = Integer.parseInt(matcher.group(2));
                int parseInt3 = Integer.parseInt(matcher.group(3));
                if (parseInt >= 2020 && parseInt <= 2100 && parseInt2 >= 1 && parseInt2 <= 12 && parseInt3 >= 1 && parseInt3 <= 31) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.clear();
                    calendar.set(parseInt, parseInt2 - 1, parseInt3, 12, 0, 0);
                    j6 = calendar.getTimeInMillis();
                    String group = matcher.group(4);
                    if (!TextUtils.isEmpty(group)) {
                        trim = group.trim();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        long j7 = j6;
        String lowerCase2 = trim.toLowerCase(Locale.US);
        int i7 = 5;
        if (lowerCase2.startsWith("christmas_")) {
            str3 = trim.substring(10);
        } else if (lowerCase2.startsWith("xmas_")) {
            str3 = trim.substring(5);
        } else if (lowerCase2.startsWith("noel_")) {
            str3 = trim.substring(5);
        } else {
            str2 = "lunar_new_year";
            if (lowerCase2.startsWith("tet_")) {
                str3 = trim.substring(4);
            } else if (lowerCase2.startsWith("lunar_")) {
                str3 = trim.substring(6);
            } else if (lowerCase2.startsWith("nature_")) {
                str3 = trim.substring(7);
                str2 = "nature";
            } else {
                str2 = "seasons";
                if (lowerCase2.startsWith("seasons_")) {
                    str3 = trim.substring(8);
                } else if (lowerCase2.startsWith("season_")) {
                    str3 = trim.substring(7);
                } else {
                    if (!lowerCase2.startsWith("spring_") && !lowerCase2.startsWith("summer_") && !lowerCase2.startsWith("autumn_") && !lowerCase2.startsWith("fall_") && !lowerCase2.startsWith("winter_")) {
                        if (lowerCase2.startsWith("liquid_")) {
                            str3 = trim.substring(7);
                            str2 = "liquid";
                        } else if (lowerCase2.startsWith("dark_")) {
                            str3 = trim.substring(5);
                            str2 = "dark";
                        } else {
                            str2 = null;
                        }
                    }
                    str3 = trim;
                }
            }
            if (!TextUtils.isEmpty(str3.trim())) {
                trim = str3;
            }
            String str4 = "New Theme";
            if (!TextUtils.isEmpty(trim)) {
                String trim2 = trim.replace('_', ' ').replace('-', ' ').replaceAll("\\s+", " ").trim();
                if (!trim2.isEmpty()) {
                    String[] split = trim2.split(" ");
                    StringBuilder sb = new StringBuilder(trim2.length());
                    int length = split.length;
                    int i8 = 0;
                    while (i8 < length) {
                        String str5 = split[i8];
                        if (!str5.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append(' ');
                            }
                            sb.append(Character.toUpperCase(str5.charAt(i6)));
                            if (str5.length() > 1) {
                                sb.append(str5.substring(1));
                            }
                        }
                        i8++;
                        i6 = 0;
                    }
                    if (sb.length() > 0) {
                        str4 = sb.toString();
                    }
                }
            }
            String str6 = str4;
            if (!TextUtils.isEmpty(str)) {
                String lowerCase3 = str.toLowerCase(Locale.US);
                if (!lowerCase3.contains("halloween") && !lowerCase3.contains("spooky") && !lowerCase3.contains("pumpkin") && !lowerCase3.contains("ghost") && !lowerCase3.contains("witch")) {
                    if (!lowerCase3.contains("tet") && !lowerCase3.contains("lunar") && !lowerCase3.contains("newyear") && !lowerCase3.contains("new_year") && !lowerCase3.contains("lantern") && !lowerCase3.contains("apricot")) {
                        if (!lowerCase3.contains("autumn") && !lowerCase3.contains("fall") && !lowerCase3.contains("maple")) {
                            if (!lowerCase3.contains("santa") && !lowerCase3.contains("gift") && !lowerCase3.contains("present") && !lowerCase3.contains("ornament") && !lowerCase3.contains("bauble") && !lowerCase3.contains("hearth") && !lowerCase3.contains("cozy")) {
                                if (!lowerCase3.contains("christmas") && !lowerCase3.contains("xmas") && !lowerCase3.contains("noel") && !lowerCase3.contains("snow") && !lowerCase3.contains("winter")) {
                                    if (!lowerCase3.contains("rain") && !lowerCase3.contains("water") && !lowerCase3.contains("ocean") && !lowerCase3.contains("sea") && !lowerCase3.contains("lake") && !lowerCase3.contains("coast") && !lowerCase3.contains("drop") && !lowerCase3.contains("leaf") && !lowerCase3.contains("forest")) {
                                        if (lowerCase3.contains("neon") || lowerCase3.contains("cyber") || lowerCase3.contains("night") || lowerCase3.contains("galaxy") || lowerCase3.contains("milky") || lowerCase3.contains("space") || lowerCase3.contains("obsidian") || lowerCase3.contains("dark")) {
                                            i7 = 7;
                                        }
                                    } else {
                                        i7 = 6;
                                    }
                                } else {
                                    i7 = 1;
                                }
                            } else {
                                i7 = 3;
                            }
                        }
                    } else {
                        i7 = 4;
                    }
                } else {
                    i7 = 8;
                }
                return new h(str6, str2, j7, i7);
            }
            i7 = 0;
            return new h(str6, str2, j7, i7);
        }
        str2 = "christmas";
        if (!TextUtils.isEmpty(str3.trim())) {
        }
        String str42 = "New Theme";
        if (!TextUtils.isEmpty(trim)) {
        }
        String str62 = str42;
        if (!TextUtils.isEmpty(str)) {
        }
        i7 = 0;
        return new h(str62, str2, j7, i7);
    }
}

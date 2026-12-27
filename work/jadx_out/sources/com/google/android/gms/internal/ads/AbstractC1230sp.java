package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.media.AudioFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.sp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1230sp {

    /* renamed from: a, reason: collision with root package name */
    public static final int f14158a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f14159b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f14160c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f14161d;
    public static final String e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f14162f;
    public static final Pattern g;

    /* renamed from: h, reason: collision with root package name */
    public static HashMap f14163h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f14164i;

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f14165j;

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f14166k;

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f14167l;

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f14168m;

    static {
        int i6 = Build.VERSION.SDK_INT;
        f14158a = i6;
        String str = Build.DEVICE;
        f14159b = str;
        String str2 = Build.MANUFACTURER;
        f14160c = str2;
        String str3 = Build.MODEL;
        f14161d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i6;
        f14162f = new byte[0];
        g = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f14164i = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f14165j = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f14166k = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f14167l = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f14168m = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String j6 = L.j(str);
        int i6 = 0;
        String str2 = j6.split("-", 2)[0];
        if (f14163h == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f14164i;
            int length2 = strArr.length;
            HashMap hashMap = new HashMap(length + 88);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i7 = 0; i7 < 88; i7 += 2) {
                hashMap.put(strArr[i7], strArr[i7 + 1]);
            }
            f14163h = hashMap;
        }
        String str4 = (String) f14163h.get(str2);
        if (str4 != null) {
            j6 = str4.concat(String.valueOf(j6.substring(str2.length())));
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return j6;
        }
        while (true) {
            String[] strArr2 = f14165j;
            int length3 = strArr2.length;
            if (i6 < 18) {
                if (j6.startsWith(strArr2[i6])) {
                    return String.valueOf(strArr2[i6 + 1]).concat(String.valueOf(j6.substring(strArr2[i6].length())));
                }
                i6 += 2;
            } else {
                return j6;
            }
        }
    }

    public static void b(long[] jArr, long j6) {
        long j7;
        int i6 = 0;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        if (j6 >= 1000000 && j6 % 1000000 == 0) {
            long t5 = At.t(j6, 1000000L, RoundingMode.UNNECESSARY);
            while (i6 < jArr.length) {
                jArr[i6] = At.t(jArr[i6], t5, roundingMode);
                i6++;
            }
            return;
        }
        if (j6 < 1000000 && 1000000 % j6 == 0) {
            long t6 = At.t(1000000L, j6, RoundingMode.UNNECESSARY);
            while (i6 < jArr.length) {
                jArr[i6] = At.D(jArr[i6], t6);
                i6++;
            }
            return;
        }
        while (i6 < jArr.length) {
            long j8 = jArr[i6];
            if (j8 != 0) {
                if (j6 >= j8 && j6 % j8 == 0) {
                    jArr[i6] = At.t(1000000L, At.t(j6, j8, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j6 < j8 && j8 % j6 == 0) {
                    jArr[i6] = At.D(1000000L, At.t(j8, j6, RoundingMode.UNNECESSARY));
                } else {
                    j7 = j6;
                    jArr[i6] = i(j8, 1000000L, j7, roundingMode);
                    i6++;
                    j6 = j7;
                }
            }
            j7 = j6;
            i6++;
            j6 = j7;
        }
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 != null) {
                return false;
            }
            return true;
        }
        return obj.equals(obj2);
    }

    public static boolean d(int i6) {
        return i6 == 3 || i6 == 2 || i6 == 268435456 || i6 == 21 || i6 == 1342177280 || i6 == 22 || i6 == 1610612736 || i6 == 4;
    }

    public static boolean e(Context context) {
        int i6 = f14158a;
        if (i6 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i6 == 30) {
                String str = f14161d;
                if (!L.Q(str, "moto g(20)") && !L.Q(str, "rmx3231")) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean f(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return true;
        }
        return false;
    }

    public static void g(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return;
        }
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static Object[] h(int i6, Object[] objArr) {
        boolean z5;
        if (i6 <= objArr.length) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        return Arrays.copyOf(objArr, i6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (java.lang.Math.abs(r11 - r2) == 0.5d) goto L58;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0080. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long i(long j6, long j7, long j8, RoundingMode roundingMode) {
        double d6;
        long j9;
        long j10;
        int i6;
        boolean z5;
        long D5 = At.D(j6, j7);
        if (D5 != Long.MAX_VALUE && D5 != Long.MIN_VALUE) {
            return At.t(D5, j8, roundingMode);
        }
        long z6 = At.z(Math.abs(j7), Math.abs(j8));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long t5 = At.t(j7, z6, roundingMode2);
        long t6 = At.t(j8, z6, roundingMode2);
        long z7 = At.z(Math.abs(j6), Math.abs(t6));
        long t7 = At.t(j6, z7, roundingMode2);
        long t8 = At.t(t6, z7, roundingMode2);
        long D6 = At.D(t7, t5);
        if (D6 != Long.MAX_VALUE && D6 != Long.MIN_VALUE) {
            return At.t(D6, t8, roundingMode);
        }
        double d7 = (t5 / t8) * t7;
        if (d7 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d7 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        int i7 = AbstractC0536cv.f11672a;
        if (Math.getExponent(d7) <= 1023) {
            boolean z8 = true;
            switch (AbstractC0493bv.f11530a[roundingMode.ordinal()]) {
                case 1:
                    if (!AbstractC0536cv.a(d7)) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    d6 = d7;
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (d6 >= 9.223372036854776E18d) {
                        z8 = false;
                    }
                    if (!(z5 & z8)) {
                        return (long) d6;
                    }
                    throw new ArithmeticException("rounded value is out of range for input " + d7 + " and rounding mode " + String.valueOf(roundingMode));
                case 2:
                    if (d7 < 0.0d && !AbstractC0536cv.a(d7)) {
                        j9 = (long) d7;
                        j10 = -1;
                        d6 = j9 + j10;
                        if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                        }
                        if (d6 >= 9.223372036854776E18d) {
                        }
                        if (!(z5 & z8)) {
                        }
                    }
                    d6 = d7;
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 3:
                    if (d7 > 0.0d && !AbstractC0536cv.a(d7)) {
                        j9 = (long) d7;
                        j10 = 1;
                        d6 = j9 + j10;
                        if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                        }
                        if (d6 >= 9.223372036854776E18d) {
                        }
                        if (!(z5 & z8)) {
                        }
                    }
                    d6 = d7;
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 4:
                    d6 = d7;
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 5:
                    if (!AbstractC0536cv.a(d7)) {
                        long j11 = (long) d7;
                        if (d7 > 0.0d) {
                            i6 = 1;
                        } else {
                            i6 = -1;
                        }
                        d6 = j11 + i6;
                        if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                        }
                        if (d6 >= 9.223372036854776E18d) {
                        }
                        if (!(z5 & z8)) {
                        }
                    }
                    d6 = d7;
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 6:
                    d6 = Math.rint(d7);
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 7:
                    d6 = Math.rint(d7);
                    if (Math.abs(d7 - d6) == 0.5d) {
                        d6 = Math.copySign(0.5d, d7) + d7;
                    }
                    if ((-9.223372036854776E18d) - d6 >= 1.0d) {
                    }
                    if (d6 >= 9.223372036854776E18d) {
                    }
                    if (!(z5 & z8)) {
                    }
                    break;
                case 8:
                    d6 = Math.rint(d7);
                    break;
                default:
                    throw new AssertionError();
            }
        } else {
            throw new ArithmeticException("input is infinite or NaN");
        }
    }

    public static String j(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e4) {
            AbstractC0821jb.s("Failed to read system property ".concat(str), e4);
            return null;
        }
    }

    public static int k(int[] iArr, int i6, boolean z5, boolean z6) {
        int i7;
        int i8;
        int binarySearch = Arrays.binarySearch(iArr, i6);
        if (binarySearch < 0) {
            i8 = -(binarySearch + 2);
        } else {
            while (true) {
                i7 = binarySearch - 1;
                if (i7 < 0 || iArr[i7] != i6) {
                    break;
                }
                binarySearch = i7;
            }
            if (z5) {
                i8 = binarySearch;
            } else {
                i8 = i7;
            }
        }
        if (z6) {
            return Math.max(0, i8);
        }
        return i8;
    }

    public static int l(long[] jArr, long j6, boolean z5) {
        int i6;
        int binarySearch = Arrays.binarySearch(jArr, j6);
        if (binarySearch < 0) {
            i6 = -(binarySearch + 2);
        } else {
            while (true) {
                int i7 = binarySearch - 1;
                if (i7 < 0 || jArr[i7] != j6) {
                    break;
                }
                binarySearch = i7;
            }
            i6 = binarySearch;
        }
        if (z5) {
            return Math.max(0, i6);
        }
        return i6;
    }

    public static int m(int i6, int i7, int i8, byte[] bArr) {
        while (i6 < i7) {
            i8 = f14166k[(i8 >>> 24) ^ (bArr[i6] & 255)] ^ (i8 << 8);
            i6++;
        }
        return i8;
    }

    public static int n(int i6) {
        if (i6 == 20) {
            return 30;
        }
        if (i6 == 22) {
            return 31;
        }
        if (i6 == 30) {
            return 34;
        }
        switch (i6) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i6) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int o(int i6) {
        switch (i6) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            case 9:
            case 11:
            default:
                return 0;
            case 10:
                if (f14158a >= 32) {
                    return 737532;
                }
                break;
            case 12:
                return 743676;
        }
    }

    public static int p(int i6) {
        if (i6 == 2 || i6 == 4) {
            return 6005;
        }
        if (i6 == 10) {
            return 6004;
        }
        if (i6 == 7) {
            return 6005;
        }
        if (i6 == 8) {
            return 6003;
        }
        switch (i6) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case C0898l7.zzm /* 21 */:
            case 22:
                return 6004;
            default:
                switch (i6) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int q(String str) {
        String[] split;
        int length;
        boolean z5;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        if (length >= 3 && "neg".equals(split[length - 2])) {
            z5 = true;
        } else {
            z5 = false;
        }
        try {
            if (str2 != null) {
                int parseInt = Integer.parseInt(str2);
                if (z5) {
                    return -parseInt;
                }
                return parseInt;
            }
            throw null;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static int r(int i6) {
        if (i6 == 8) {
            return 3;
        }
        if (i6 == 16) {
            return 2;
        }
        if (i6 != 24) {
            return i6 != 32 ? 0 : 22;
        }
        return 21;
    }

    public static int s(int i6, int i7) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 21) {
                        if (i6 != 22) {
                            if (i6 != 268435456) {
                                if (i6 != 1342177280) {
                                    if (i6 != 1610612736) {
                                        throw new IllegalArgumentException();
                                    }
                                }
                            }
                        }
                    }
                    return i7 * 3;
                }
                return i7 * 4;
            }
            return i7;
        }
        return i7 + i7;
    }

    public static long t(long j6, float f6) {
        if (f6 == 1.0f) {
            return j6;
        }
        return Math.round(j6 * f6);
    }

    public static long u(long j6) {
        return (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? j6 : j6 * 1000;
    }

    public static long v(int i6, long j6) {
        return w(j6, 1000000L, i6, RoundingMode.FLOOR);
    }

    public static long w(long j6, long j7, long j8, RoundingMode roundingMode) {
        if (j6 == 0 || j7 == 0) {
            return 0L;
        }
        if (j8 >= j7 && j8 % j7 == 0) {
            return At.t(j6, At.t(j8, j7, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j8 < j7 && j7 % j8 == 0) {
            return At.D(j6, At.t(j7, j8, RoundingMode.UNNECESSARY));
        }
        if (j8 >= j6 && j8 % j6 == 0) {
            return At.t(j7, At.t(j8, j6, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j8 < j6 && j6 % j8 == 0) {
            return At.D(j7, At.t(j6, j8, RoundingMode.UNNECESSARY));
        }
        return i(j6, j7, j8, roundingMode);
    }

    public static long x(long j6) {
        return (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? j6 : j6 / 1000;
    }

    public static AudioFormat y(int i6, int i7, int i8) {
        return new AudioFormat.Builder().setSampleRate(i6).setChannelMask(i7).setEncoding(i8).build();
    }
}

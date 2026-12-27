package v;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: v.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2162e {

    /* renamed from: b, reason: collision with root package name */
    public static final C2162e f24312b = new C2162e();

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f24313c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a, reason: collision with root package name */
    public String f24314a = "identity";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015d, code lost:
    
        if (r21.equals("linear") == false) goto L30;
     */
    /* JADX WARN: Type inference failed for: r1v21, types: [v.j, v.e] */
    /* JADX WARN: Type inference failed for: r6v4, types: [v.l, v.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2162e c(String str) {
        char c6 = 3;
        char c7 = 0;
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new C2161d(str);
        }
        if (str.startsWith("spline")) {
            ?? c2162e = new C2162e();
            c2162e.f24314a = str;
            double[] dArr = new double[str.length() / 2];
            int indexOf = str.indexOf(40) + 1;
            int indexOf2 = str.indexOf(44, indexOf);
            int i6 = 0;
            while (indexOf2 != -1) {
                dArr[i6] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
                indexOf = indexOf2 + 1;
                indexOf2 = str.indexOf(44, indexOf);
                i6++;
            }
            dArr[i6] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
            double[] copyOf = Arrays.copyOf(dArr, i6 + 1);
            int length = (copyOf.length * 3) - 2;
            int length2 = copyOf.length - 1;
            double d6 = 1.0d / length2;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr3 = new double[length];
            int i7 = 0;
            while (i7 < copyOf.length) {
                double d7 = copyOf[i7];
                int i8 = i7 + length2;
                dArr2[i8][c7] = d7;
                double d8 = i7 * d6;
                dArr3[i8] = d8;
                if (i7 > 0) {
                    int i9 = (length2 * 2) + i7;
                    dArr2[i9][0] = d7 + 1.0d;
                    dArr3[i9] = d8 + 1.0d;
                    int i10 = i7 - 1;
                    dArr2[i10][0] = (d7 - 1.0d) - d6;
                    dArr3[i10] = (d8 - 1.0d) - d6;
                }
                i7++;
                c7 = 0;
            }
            i iVar = new i(dArr3, dArr2);
            System.out.println(" 0 " + iVar.w(0.0d));
            System.out.println(" 1 " + iVar.w(1.0d));
            c2162e.f24335d = iVar;
            return c2162e;
        }
        if (str.startsWith("Schlick")) {
            ?? c2162e2 = new C2162e();
            c2162e2.f24314a = str;
            int indexOf3 = str.indexOf(40);
            int indexOf4 = str.indexOf(44, indexOf3);
            c2162e2.f24327d = Double.parseDouble(str.substring(indexOf3 + 1, indexOf4).trim());
            int i11 = indexOf4 + 1;
            c2162e2.e = Double.parseDouble(str.substring(i11, str.indexOf(44, i11)).trim());
            return c2162e2;
        }
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals("accelerate")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1263948740:
                if (str.equals("decelerate")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1197605014:
                if (str.equals("anticipate")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -1102672091:
                break;
            case -749065269:
                if (str.equals("overshoot")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                return new C2161d("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new C2161d("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new C2161d("cubic(0.36, 0, 0.66, -0.56)");
            case 3:
                return new C2161d("cubic(1, 1, 0, 0)");
            case 4:
                return new C2161d("cubic(0.34, 1.56, 0.64, 1)");
            case 5:
                return new C2161d("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f24313c));
                return f24312b;
        }
    }

    public double b(double d6) {
        return 1.0d;
    }

    public final String toString() {
        return this.f24314a;
    }

    public double a(double d6) {
        return d6;
    }
}

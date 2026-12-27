package y;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public Q0.j f25081a;

    /* renamed from: b, reason: collision with root package name */
    public String f25082b;

    /* renamed from: c, reason: collision with root package name */
    public int f25083c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f25084d = null;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f25085f = new ArrayList();

    /* JADX WARN: Type inference failed for: r12v30, types: [y.f, y.c] */
    /* JADX WARN: Type inference failed for: r12v6, types: [y.f, y.e] */
    public static f c(String str) {
        if (str.startsWith("CUSTOM")) {
            ?? fVar = new f();
            fVar.g = new float[1];
            return fVar;
        }
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c6 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c6 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c6 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c6 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c6 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c6 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c6 = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c6 = '\b';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c6 = '\t';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c6 = '\n';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c6 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c6 = '\f';
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c6 = '\r';
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                return new C2247b(3);
            case 1:
                return new C2247b(4);
            case 2:
                return new C2247b(7);
            case 3:
                return new C2247b(8);
            case 4:
                return new C2247b(9);
            case 5:
                ?? fVar2 = new f();
                fVar2.g = false;
                return fVar2;
            case 6:
                return new C2247b(5);
            case 7:
                return new C2247b(6);
            case '\b':
                return new C2247b(0);
            case '\t':
                return new C2247b(2);
            case '\n':
                return new C2247b(1);
            case 11:
                return new f();
            case '\f':
                return new C2247b(0);
            case '\r':
                return new C2247b(0);
            default:
                return null;
        }
    }

    public final float a(float f6) {
        Q0.j jVar = this.f25081a;
        c2.a aVar = (c2.a) jVar.g;
        if (aVar != null) {
            aVar.x(f6, (double[]) jVar.f2697h);
        } else {
            double[] dArr = (double[]) jVar.f2697h;
            dArr[0] = ((float[]) jVar.e)[0];
            dArr[1] = ((float[]) jVar.f2696f)[0];
            dArr[2] = ((float[]) jVar.f2693b)[0];
        }
        double[] dArr2 = (double[]) jVar.f2697h;
        return (float) ((((com.google.android.gms.ads.internal.util.p) jVar.f2692a).l(f6, dArr2[1]) * ((double[]) jVar.f2697h)[2]) + dArr2[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d1 A[PHI: r3 r8
      0x00d1: PHI (r3v24 double) = (r3v21 double), (r3v23 double), (r3v25 double) binds: [B:9:0x009e, B:19:0x00d4, B:17:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r8v1 double) = (r8v0 double), (r8v0 double), (r8v3 double) binds: [B:9:0x009e, B:19:0x00d4, B:17:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float b(float f6) {
        char c6;
        char c7;
        double d6;
        double d7;
        double d8;
        double signum;
        Q0.j jVar = this.f25081a;
        c2.a aVar = (c2.a) jVar.g;
        if (aVar != null) {
            double d9 = f6;
            aVar.A(d9, (double[]) jVar.f2698i);
            ((c2.a) jVar.g).x(d9, (double[]) jVar.f2697h);
        } else {
            double[] dArr = (double[]) jVar.f2698i;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d10 = f6;
        double d11 = ((double[]) jVar.f2697h)[1];
        com.google.android.gms.ads.internal.util.p pVar = (com.google.android.gms.ads.internal.util.p) jVar.f2692a;
        double l2 = pVar.l(d10, d11);
        double d12 = ((double[]) jVar.f2697h)[1];
        double d13 = ((double[]) jVar.f2698i)[1];
        double i6 = pVar.i(d10) + d12;
        if (d10 <= 0.0d) {
            d6 = 0.0d;
        } else if (d10 >= 1.0d) {
            d6 = 1.0d;
        } else {
            int binarySearch = Arrays.binarySearch((double[]) pVar.f7058d, d10);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 1;
            }
            float[] fArr = (float[]) pVar.f7057c;
            float f7 = fArr[binarySearch];
            int i7 = binarySearch - 1;
            float f8 = fArr[i7];
            c6 = 2;
            float f9 = f7 - f8;
            c7 = 0;
            double d14 = f9;
            double[] dArr2 = (double[]) pVar.f7058d;
            double d15 = dArr2[binarySearch];
            double d16 = dArr2[i7];
            double d17 = d14 / (d15 - d16);
            d6 = (f8 - (d17 * d16)) + (d10 * d17);
            double d18 = d6 + d13;
            double d19 = 2.0d;
            switch (pVar.f7056b) {
                case 1:
                    d7 = 0.0d;
                    break;
                case 2:
                    d8 = d18 * 4.0d;
                    signum = Math.signum((((i6 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                    d7 = signum * d8;
                    break;
                case 3:
                    d7 = d18 * d19;
                    break;
                case 4:
                    d18 = -d18;
                    d7 = d18 * d19;
                    break;
                case 5:
                    d19 = (-6.283185307179586d) * d18;
                    d18 = Math.sin(6.283185307179586d * i6);
                    d7 = d18 * d19;
                    break;
                case 6:
                    d7 = ((((i6 * 4.0d) + 2.0d) % 4.0d) - 2.0d) * d18 * 4.0d;
                    break;
                case 7:
                    d7 = ((v.i) pVar.f7059f).z(i6 % 1.0d);
                    break;
                default:
                    d8 = d18 * 6.283185307179586d;
                    signum = Math.cos(6.283185307179586d * i6);
                    d7 = signum * d8;
                    break;
            }
            double[] dArr3 = (double[]) jVar.f2698i;
            return (float) ((d7 * ((double[]) jVar.f2697h)[c6]) + (l2 * dArr3[c6]) + dArr3[c7]);
        }
        c7 = 0;
        c6 = 2;
        double d182 = d6 + d13;
        double d192 = 2.0d;
        switch (pVar.f7056b) {
        }
        double[] dArr32 = (double[]) jVar.f2698i;
        return (float) ((d7 * ((double[]) jVar.f2697h)[c6]) + (l2 * dArr32[c6]) + dArr32[c7]);
    }

    public abstract void e(View view, float f6);

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, Q0.j] */
    public final void f() {
        int i6;
        char c6;
        char c7;
        char c8;
        double d6;
        int i7;
        ArrayList arrayList = this.f25085f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new B.j(11));
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i8 = this.f25083c;
        String str = this.f25084d;
        ?? obj = new Object();
        com.google.android.gms.ads.internal.util.p pVar = new com.google.android.gms.ads.internal.util.p();
        pVar.f7057c = new float[0];
        pVar.f7058d = new double[0];
        obj.f2692a = pVar;
        pVar.f7056b = i8;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            i6 = 3;
            int indexOf = str.indexOf(40) + 1;
            c6 = 0;
            int indexOf2 = str.indexOf(44, indexOf);
            c7 = 1;
            int i9 = 0;
            d6 = 1.0d;
            while (indexOf2 != -1) {
                dArr3[i9] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
                indexOf = indexOf2 + 1;
                indexOf2 = str.indexOf(44, indexOf);
                i9++;
            }
            dArr3[i9] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
            double[] copyOf = Arrays.copyOf(dArr3, i9 + 1);
            int length = (copyOf.length * 3) - 2;
            int length2 = copyOf.length - 1;
            double d7 = 1.0d / length2;
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, 1);
            double[] dArr5 = new double[length];
            int i10 = 0;
            c8 = 2;
            while (i10 < copyOf.length) {
                double d8 = copyOf[i10];
                int i11 = i10 + length2;
                dArr4[i11][0] = d8;
                double d9 = d7;
                double d10 = i10 * d9;
                dArr5[i11] = d10;
                if (i10 > 0) {
                    int i12 = (length2 * 2) + i10;
                    dArr4[i12][0] = d8 + 1.0d;
                    dArr5[i12] = d10 + 1.0d;
                    int i13 = i10 - 1;
                    dArr4[i13][0] = (d8 - 1.0d) - d9;
                    dArr5[i13] = (d10 - 1.0d) - d9;
                }
                i10++;
                d7 = d9;
            }
            pVar.f7059f = new v.i(dArr5, dArr4);
        } else {
            i6 = 3;
            c6 = 0;
            c7 = 1;
            c8 = 2;
            d6 = 1.0d;
        }
        obj.f2693b = new float[size];
        obj.f2694c = new double[size];
        obj.f2695d = new float[size];
        obj.e = new float[size];
        obj.f2696f = new float[size];
        float[] fArr = new float[size];
        this.f25081a = obj;
        int size2 = arrayList.size();
        int i14 = 0;
        int i15 = 0;
        while (i15 < size2) {
            Object obj2 = arrayList.get(i15);
            i15++;
            v.g gVar = (v.g) obj2;
            float f6 = gVar.f24319d;
            dArr[i14] = f6 * 0.01d;
            double[] dArr6 = dArr2[i14];
            float f7 = gVar.f24317b;
            dArr6[c6] = f7;
            float f8 = gVar.f24318c;
            dArr6[c7] = f8;
            float f9 = gVar.e;
            dArr6[c8] = f9;
            Q0.j jVar = this.f25081a;
            ((double[]) jVar.f2694c)[i14] = gVar.f24316a / 100.0d;
            ((float[]) jVar.f2695d)[i14] = f6;
            ((float[]) jVar.e)[i14] = f8;
            ((float[]) jVar.f2696f)[i14] = f9;
            ((float[]) jVar.f2693b)[i14] = f7;
            i14++;
        }
        Q0.j jVar2 = this.f25081a;
        double[] dArr7 = (double[]) jVar2.f2694c;
        int length3 = dArr7.length;
        int[] iArr = new int[2];
        iArr[c7] = i6;
        iArr[c6] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr2 = (float[]) jVar2.f2693b;
        jVar2.f2697h = new double[fArr2.length + 2];
        jVar2.f2698i = new double[fArr2.length + 2];
        double d11 = dArr7[c6];
        float[] fArr3 = (float[]) jVar2.f2695d;
        com.google.android.gms.ads.internal.util.p pVar2 = (com.google.android.gms.ads.internal.util.p) jVar2.f2692a;
        double d12 = 0.0d;
        if (d11 > 0.0d) {
            pVar2.a(0.0d, fArr3[c6]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d6) {
            pVar2.a(d6, fArr3[length4]);
        }
        for (int i16 = 0; i16 < dArr8.length; i16++) {
            double[] dArr9 = dArr8[i16];
            dArr9[c6] = ((float[]) jVar2.e)[i16];
            dArr9[c7] = ((float[]) jVar2.f2696f)[i16];
            dArr9[2] = fArr2[i16];
            pVar2.a(dArr7[i16], fArr3[i16]);
        }
        double d13 = 0.0d;
        int i17 = 0;
        while (true) {
            if (i17 >= ((float[]) pVar2.f7057c).length) {
                break;
            }
            d13 += r9[i17];
            i17++;
        }
        double d14 = 0.0d;
        int i18 = 1;
        while (true) {
            float[] fArr4 = (float[]) pVar2.f7057c;
            if (i18 >= fArr4.length) {
                break;
            }
            int i19 = i18 - 1;
            float f10 = (fArr4[i19] + fArr4[i18]) / 2.0f;
            double d15 = d12;
            double[] dArr10 = (double[]) pVar2.f7058d;
            d14 = ((dArr10[i18] - dArr10[i19]) * f10) + d14;
            i18++;
            d12 = d15;
        }
        double d16 = d12;
        int i20 = 0;
        while (true) {
            float[] fArr5 = (float[]) pVar2.f7057c;
            if (i20 >= fArr5.length) {
                break;
            }
            double d17 = d13;
            int i21 = i20;
            fArr5[i21] = fArr5[i20] * ((float) (d17 / d14));
            i20 = i21 + 1;
            d13 = d17;
        }
        ((double[]) pVar2.e)[c6] = d16;
        int i22 = 1;
        while (true) {
            float[] fArr6 = (float[]) pVar2.f7057c;
            if (i22 >= fArr6.length) {
                break;
            }
            int i23 = i22 - 1;
            float f11 = (fArr6[i23] + fArr6[i22]) / 2.0f;
            double[] dArr11 = (double[]) pVar2.f7058d;
            double d18 = dArr11[i22] - dArr11[i23];
            double[] dArr12 = (double[]) pVar2.e;
            dArr12[i22] = (d18 * f11) + dArr12[i23];
            i22++;
        }
        if (dArr7.length > 1) {
            i7 = 0;
            jVar2.g = c2.a.o(0, dArr7, dArr8);
        } else {
            i7 = 0;
            jVar2.g = null;
        }
        c2.a.o(i7, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f25082b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.f25085f;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            str = str + "[" + ((v.g) obj).f24316a + " , " + decimalFormat.format(r5.f24317b) + "] ";
        }
        return str;
    }

    public void d(androidx.constraintlayout.widget.a aVar) {
    }
}

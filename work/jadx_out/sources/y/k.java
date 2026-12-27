package y;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public c2.a f25089a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f25090b = new int[10];

    /* renamed from: c, reason: collision with root package name */
    public float[] f25091c = new float[10];

    /* renamed from: d, reason: collision with root package name */
    public int f25092d;
    public String e;

    public final float a(float f6) {
        return (float) this.f25089a.w(f6);
    }

    public void b(int i6, float f6) {
        int[] iArr = this.f25090b;
        if (iArr.length < this.f25092d + 1) {
            this.f25090b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f25091c;
            this.f25091c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f25090b;
        int i7 = this.f25092d;
        iArr2[i7] = i6;
        this.f25091c[i7] = f6;
        this.f25092d = i7 + 1;
    }

    public abstract void c(View view, float f6);

    public void d(int i6) {
        int i7 = this.f25092d;
        if (i7 == 0) {
            return;
        }
        int[] iArr = this.f25090b;
        float[] fArr = this.f25091c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i7 - 1;
        iArr2[1] = 0;
        int i8 = 2;
        while (i8 > 0) {
            int i9 = i8 - 1;
            int i10 = iArr2[i9];
            int i11 = i8 - 2;
            int i12 = iArr2[i11];
            if (i10 < i12) {
                int i13 = iArr[i12];
                int i14 = i10;
                int i15 = i14;
                while (i14 < i12) {
                    int i16 = iArr[i14];
                    if (i16 <= i13) {
                        int i17 = iArr[i15];
                        iArr[i15] = i16;
                        iArr[i14] = i17;
                        float f6 = fArr[i15];
                        fArr[i15] = fArr[i14];
                        fArr[i14] = f6;
                        i15++;
                    }
                    i14++;
                }
                int i18 = iArr[i15];
                iArr[i15] = iArr[i12];
                iArr[i12] = i18;
                float f7 = fArr[i15];
                fArr[i15] = fArr[i12];
                fArr[i12] = f7;
                iArr2[i11] = i15 - 1;
                iArr2[i9] = i10;
                int i19 = i8 + 1;
                iArr2[i8] = i12;
                i8 += 2;
                iArr2[i19] = i15 + 1;
            } else {
                i8 = i11;
            }
        }
        int i20 = 1;
        for (int i21 = 1; i21 < this.f25092d; i21++) {
            int[] iArr3 = this.f25090b;
            if (iArr3[i21 - 1] != iArr3[i21]) {
                i20++;
            }
        }
        double[] dArr = new double[i20];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i20, 1);
        int i22 = 0;
        for (int i23 = 0; i23 < this.f25092d; i23++) {
            if (i23 > 0) {
                int[] iArr4 = this.f25090b;
                if (iArr4[i23] == iArr4[i23 - 1]) {
                }
            }
            dArr[i22] = this.f25090b[i23] * 0.01d;
            dArr2[i22][0] = this.f25091c[i23];
            i22++;
        }
        this.f25089a = c2.a.o(i6, dArr, dArr2);
    }

    public final String toString() {
        String str = this.e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.f25092d; i6++) {
            str = str + "[" + this.f25090b[i6] + " , " + decimalFormat.format(this.f25091c[i6]) + "] ";
        }
        return str;
    }
}

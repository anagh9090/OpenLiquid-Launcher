package y;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public c2.a f25103a;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public String f25107f;

    /* renamed from: i, reason: collision with root package name */
    public long f25109i;

    /* renamed from: b, reason: collision with root package name */
    public int f25104b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int[] f25105c = new int[10];

    /* renamed from: d, reason: collision with root package name */
    public float[][] f25106d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    public float[] g = new float[3];

    /* renamed from: h, reason: collision with root package name */
    public boolean f25108h = false;

    /* renamed from: j, reason: collision with root package name */
    public float f25110j = Float.NaN;

    public final float a(float f6) {
        float abs;
        switch (this.f25104b) {
            case 1:
                return Math.signum(f6 * 6.2831855f);
            case 2:
                abs = Math.abs(f6);
                break;
            case 3:
                return (((f6 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f6 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f6 * 6.2831855f);
            case 6:
                float abs2 = 1.0f - Math.abs(((f6 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f6 * 6.2831855f);
        }
        return 1.0f - abs;
    }

    public final float b(float f6, long j6, View view, v.f fVar) {
        this.f25103a.y(f6, this.g);
        float[] fArr = this.g;
        boolean z5 = true;
        float f7 = fArr[1];
        if (f7 == 0.0f) {
            this.f25108h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f25110j)) {
            float a6 = fVar.a(view, this.f25107f);
            this.f25110j = a6;
            if (Float.isNaN(a6)) {
                this.f25110j = 0.0f;
            }
        }
        float f8 = (float) (((((j6 - this.f25109i) * 1.0E-9d) * f7) + this.f25110j) % 1.0d);
        this.f25110j = f8;
        String str = this.f25107f;
        HashMap hashMap = fVar.f24315a;
        if (!hashMap.containsKey(view)) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(str, new float[]{f8});
            hashMap.put(view, hashMap2);
        } else {
            HashMap hashMap3 = (HashMap) hashMap.get(view);
            if (hashMap3 == null) {
                hashMap3 = new HashMap();
            }
            if (!hashMap3.containsKey(str)) {
                hashMap3.put(str, new float[]{f8});
                hashMap.put(view, hashMap3);
            } else {
                float[] fArr2 = (float[]) hashMap3.get(str);
                if (fArr2 == null) {
                    fArr2 = new float[0];
                }
                if (fArr2.length <= 0) {
                    fArr2 = Arrays.copyOf(fArr2, 1);
                }
                fArr2[0] = f8;
                hashMap3.put(str, fArr2);
            }
        }
        this.f25109i = j6;
        float f9 = this.g[0];
        float a7 = (a(this.f25110j) * f9) + this.g[2];
        if (f9 == 0.0f && f7 == 0.0f) {
            z5 = false;
        }
        this.f25108h = z5;
        return a7;
    }

    public void c(int i6, float f6, float f7, int i7, float f8) {
        int i8 = this.e;
        this.f25105c[i8] = i6;
        float[] fArr = this.f25106d[i8];
        fArr[0] = f6;
        fArr[1] = f7;
        fArr[2] = f8;
        this.f25104b = Math.max(this.f25104b, i7);
        this.e++;
    }

    public abstract boolean d(float f6, long j6, View view, v.f fVar);

    public void e(int i6) {
        float[][] fArr;
        int i7 = this.e;
        if (i7 == 0) {
            System.err.println("Error no points added to " + this.f25107f);
            return;
        }
        int[] iArr = this.f25105c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i7 - 1;
        iArr2[1] = 0;
        int i8 = 2;
        while (true) {
            fArr = this.f25106d;
            if (i8 <= 0) {
                break;
            }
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
                        float[] fArr2 = fArr[i15];
                        fArr[i15] = fArr[i14];
                        fArr[i14] = fArr2;
                        i15++;
                    }
                    i14++;
                }
                int i18 = iArr[i15];
                iArr[i15] = iArr[i12];
                iArr[i12] = i18;
                float[] fArr3 = fArr[i15];
                fArr[i15] = fArr[i12];
                fArr[i12] = fArr3;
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
        int i20 = 0;
        for (int i21 = 1; i21 < iArr.length; i21++) {
            if (iArr[i21] != iArr[i21 - 1]) {
                i20++;
            }
        }
        if (i20 == 0) {
            i20 = 1;
        }
        double[] dArr = new double[i20];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i20, 3);
        int i22 = 0;
        for (int i23 = 0; i23 < this.e; i23++) {
            if (i23 <= 0 || iArr[i23] != iArr[i23 - 1]) {
                dArr[i22] = iArr[i23] * 0.01d;
                double[] dArr3 = dArr2[i22];
                float[] fArr4 = fArr[i23];
                dArr3[0] = fArr4[0];
                dArr3[1] = fArr4[1];
                dArr3[2] = fArr4[2];
                i22++;
            }
        }
        this.f25103a = c2.a.o(i6, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f25107f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.e; i6++) {
            str = str + "[" + this.f25105c[i6] + " , " + decimalFormat.format(this.f25106d[i6]) + "] ";
        }
        return str;
    }
}

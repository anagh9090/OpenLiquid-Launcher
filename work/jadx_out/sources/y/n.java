package y;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class n extends q {

    /* renamed from: k, reason: collision with root package name */
    public String f25098k;

    /* renamed from: l, reason: collision with root package name */
    public SparseArray f25099l;

    /* renamed from: m, reason: collision with root package name */
    public SparseArray f25100m;

    /* renamed from: n, reason: collision with root package name */
    public float[] f25101n;

    @Override // y.q
    public final void c(int i6, float f6, float f7, int i7, float f8) {
        throw new RuntimeException("Wrong call for custom attribute");
    }

    @Override // y.q
    public final boolean d(float f6, long j6, View view, v.f fVar) {
        boolean z5;
        this.f25103a.y(f6, this.f25101n);
        float[] fArr = this.f25101n;
        float f7 = fArr[fArr.length - 2];
        float f8 = fArr[fArr.length - 1];
        long j7 = j6 - this.f25109i;
        if (Float.isNaN(this.f25110j)) {
            float a6 = fVar.a(view, this.f25098k);
            this.f25110j = a6;
            if (Float.isNaN(a6)) {
                this.f25110j = 0.0f;
            }
        }
        float f9 = (float) ((((j7 * 1.0E-9d) * f7) + this.f25110j) % 1.0d);
        this.f25110j = f9;
        this.f25109i = j6;
        float a7 = a(f9);
        this.f25108h = false;
        int i6 = 0;
        while (true) {
            float[] fArr2 = this.g;
            if (i6 >= fArr2.length) {
                break;
            }
            boolean z6 = this.f25108h;
            float f10 = this.f25101n[i6];
            if (f10 != 0.0d) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f25108h = z6 | z5;
            fArr2[i6] = (f10 * a7) + f8;
            i6++;
        }
        e5.b.N((androidx.constraintlayout.widget.a) this.f25099l.valueAt(0), view, this.g);
        if (f7 != 0.0f) {
            this.f25108h = true;
        }
        return this.f25108h;
    }

    @Override // y.q
    public final void e(int i6) {
        SparseArray sparseArray = this.f25099l;
        int size = sparseArray.size();
        int c6 = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        int i7 = c6 + 2;
        this.f25101n = new float[i7];
        this.g = new float[c6];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i7);
        for (int i8 = 0; i8 < size; i8++) {
            int keyAt = sparseArray.keyAt(i8);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i8);
            float[] fArr = (float[]) this.f25100m.valueAt(i8);
            dArr[i8] = keyAt * 0.01d;
            aVar.b(this.f25101n);
            int i9 = 0;
            while (true) {
                if (i9 < this.f25101n.length) {
                    dArr2[i8][i9] = r10[i9];
                    i9++;
                }
            }
            double[] dArr3 = dArr2[i8];
            dArr3[c6] = fArr[0];
            dArr3[c6 + 1] = fArr[1];
        }
        this.f25103a = c2.a.o(i6, dArr, dArr2);
    }
}

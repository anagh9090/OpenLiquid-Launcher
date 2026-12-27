package y;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class h extends k {

    /* renamed from: f, reason: collision with root package name */
    public SparseArray f25087f;
    public float[] g;

    @Override // y.k
    public final void b(int i6, float f6) {
        throw new RuntimeException("call of custom attribute setPoint");
    }

    @Override // y.k
    public final void c(View view, float f6) {
        this.f25089a.y(f6, this.g);
        e5.b.N((androidx.constraintlayout.widget.a) this.f25087f.valueAt(0), view, this.g);
    }

    @Override // y.k
    public final void d(int i6) {
        SparseArray sparseArray = this.f25087f;
        int size = sparseArray.size();
        int c6 = ((androidx.constraintlayout.widget.a) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        this.g = new float[c6];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, c6);
        for (int i7 = 0; i7 < size; i7++) {
            int keyAt = sparseArray.keyAt(i7);
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) sparseArray.valueAt(i7);
            dArr[i7] = keyAt * 0.01d;
            aVar.b(this.g);
            int i8 = 0;
            while (true) {
                if (i8 < this.g.length) {
                    dArr2[i7][i8] = r7[i8];
                    i8++;
                }
            }
        }
        this.f25089a = c2.a.o(i6, dArr, dArr2);
    }
}

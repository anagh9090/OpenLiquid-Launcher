package P2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n extends t {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2475b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f2476c;

    public n(ArrayList arrayList, Matrix matrix) {
        this.f2475b = arrayList;
        this.f2476c = matrix;
    }

    @Override // P2.t
    public final void a(Matrix matrix, O2.a aVar, int i6, Canvas canvas) {
        ArrayList arrayList = this.f2475b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((t) obj).a(this.f2476c, aVar, i6, canvas);
        }
    }
}

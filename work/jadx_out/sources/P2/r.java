package P2;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class r extends s {

    /* renamed from: b, reason: collision with root package name */
    public float f2486b;

    /* renamed from: c, reason: collision with root package name */
    public float f2487c;

    @Override // P2.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f2488a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f2486b, this.f2487c);
        path.transform(matrix);
    }
}

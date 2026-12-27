package P2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes.dex */
public final class q extends s {

    /* renamed from: h, reason: collision with root package name */
    public static final RectF f2481h = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final float f2482b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2483c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2484d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public float f2485f;
    public float g;

    public q(float f6, float f7, float f8, float f9) {
        this.f2482b = f6;
        this.f2483c = f7;
        this.f2484d = f8;
        this.e = f9;
    }

    @Override // P2.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f2488a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f2481h;
        rectF.set(this.f2482b, this.f2483c, this.f2484d, this.e);
        path.arcTo(rectF, this.f2485f, this.g, false);
        path.transform(matrix);
    }
}

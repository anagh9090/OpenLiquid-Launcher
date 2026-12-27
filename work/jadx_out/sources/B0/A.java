package B0;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public final class A extends z {
    @Override // B0.y, com.bumptech.glide.e
    public final void S(View view, int i6, int i7, int i8, int i9) {
        view.setLeftTopRightBottom(i6, i7, i8, i9);
    }

    @Override // B0.z, com.bumptech.glide.e
    public final void T(int i6, View view) {
        view.setTransitionVisibility(i6);
    }

    @Override // B0.x
    public final float a0(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // B0.x
    public final void b0(View view, float f6) {
        view.setTransitionAlpha(f6);
    }

    @Override // B0.x
    public final void c0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // B0.x
    public final void d0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
